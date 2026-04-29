# hospital-manage-xxl 部署与运维说明

本文档覆盖数据库初始化、配置修改、构建、Jar 启动、Docker Compose 启动和验证脚本。

## 1. 环境要求

- JDK 17
- Maven 3.9+
- MySQL 8.0 或兼容版本
- Node.js 20、pnpm 10 或 npm
- Docker / Docker Compose，用于持久化部署

默认端口：

- `hospital-manage-xxl-server`: HTTP `8090`，XXL-RPC `7080`
- `hospital-manage-xxl-client`: HTTP `8091`
- Nginx 前端静态站点: `3000`
- MySQL: `3306`

## 2. 数据库初始化

全新数据库：

```powershell
mysql -uroot -p -e "CREATE DATABASE IF NOT EXISTS hospital_manage DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
mysql -uroot -p hospital_manage < sql\hospital_manage_init.sql
mysql -uroot -p hospital_manage < sql\seed_each_table_5_rows.sql
```

`sql/hospital_manage_init.sql` 当前包含迁移后的 22 张医院业务表。`sql/seed_each_table_5_rows.sql` 用于写入基础演示数据。

已有数据库的增量迁移与幂等校验：

```powershell
powershell -ExecutionPolicy Bypass -File tools\verify_schema_migration_idempotent.ps1
```

该脚本会先备份当前 `biz_*` 表到 `runtime-logs/hospital_manage_backup_*.sql`，再重复执行增量迁移，并断言第二次执行 `createdTables=0`、`addedColumns=0`。

## 3. 配置项

服务端配置文件：

- `hospital-manage-xxl-server/src/main/resources/application.properties`

常用环境变量：

```text
SERVER_PORT=8090
SPRING_DATASOURCE_URL=jdbc:mysql://127.0.0.1:3306/hospital_manage?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true&rewriteBatchedStatements=true
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=200433
XXL_CONF_ADMIN_ADDRESS=http://127.0.0.1:8080/xxl-conf-admin
XXL_CONF_ADMIN_ACCESSTOKEN=defaultaccesstoken
XXL_RPC_PROVIDER_ADDRESS=127.0.0.1:7080
XXL_RPC_PROVIDER_PORT=7080
```

客户端配置文件：

- `hospital-manage-xxl-client/src/main/resources/application.yaml`

常用环境变量：

```text
SERVER_PORT=8091
XXL_CONF_ADMIN_ADDRESS=http://127.0.0.1:8080/xxl-conf-admin
XXL_CONF_ADMIN_ACCESSTOKEN=defaultaccesstoken
XXL_RPC_DIRECT_SERVER_ADDRESS=127.0.0.1:7080
XXL_RPC_DIRECT_SERVER_APPNAME=hospital-manage-xxl-server
```

本迁移模块使用 XXL-RPC 和 XXL-Conf 注册发现。Docker 与本地测试脚本默认使用 `XXL_RPC_DIRECT_SERVER_ADDRESS` 直连服务端，因此不依赖外部注册中心。如果生产环境要接入已有 XXL-Conf/调度管理端，将 `XXL_CONF_ADMIN_ADDRESS` 改为对应管理端地址，并去掉直连地址即可。

## 4. 构建

后端：

```powershell
mvn -s settings-local.xml -DskipTests clean package
```

前端源码当前位于同级旧目录：

```powershell
cd ..\hospital-manage\hospital-ui-admin-vue3
pnpm.cmd install --force
pnpm.cmd rebuild esbuild
pnpm.cmd build:local
```

也可使用 npm 运行已有脚本：

```powershell
npm.cmd run build:local
npm.cmd run build:prod
```

注意：当前前端 `package.json` 没有名为 `build` 的脚本，实际脚本为 `build:local`、`build:dev`、`build:test`、`build:stage`、`build:prod`。

## 5. Jar 方式启动

方式一，使用本仓库脚本启动后端 server 和 client：

```powershell
powershell -ExecutionPolicy Bypass -File tools\start_xxl_stack.ps1
```

停止：

```powershell
powershell -ExecutionPolicy Bypass -File tools\stop_xxl_stack.ps1
```

方式二，手工启动：

```powershell
java -jar hospital-manage-xxl-server\target\hospital-manage-xxl-server-2026.01-SNAPSHOT.jar --server.port=8090 --xxl.rpc.provider.address=127.0.0.1:7080
java -jar hospital-manage-xxl-client\target\hospital-manage-xxl-client-2026.01-SNAPSHOT.jar --server.port=8091 --xxl.rpc.direct.server-address=127.0.0.1:7080
```

静态前端兜底启动：

```powershell
cd ..\hospital-manage\hospital-ui-admin-vue3\dist
python -m http.server 3000 --bind 127.0.0.1
```

开发热更新启动：

```powershell
cd ..\hospital-manage\hospital-ui-admin-vue3
pnpm.cmd dev -- --host 0.0.0.0 --port 3000
```

当前 Codex Windows 沙箱中 Node 无法 `spawn` `esbuild.exe`，会报 `spawn EPERM`，因此本环境只能用静态包验证。外部本机或开发机不受该沙箱限制时，应使用上面的 `pnpm.cmd dev` 命令验证 `http://localhost:3000` 热更新。

## 6. Docker Compose 持久化启动

Linux：

```bash
chmod +x start.sh
./start.sh --build
```

Windows：

```powershell
powershell -ExecutionPolicy Bypass -File .\start.ps1 -Build
```

等价命令：

```powershell
docker compose -f docker-compose.yml up -d --build
docker compose -f docker-compose.yml ps
```

Docker Compose 包含：

- `mysql:8.0`，自动加载 22 张表结构和基础数据
- `hospital-manage-xxl-server`，暴露 `8090` 和 `7080`
- `hospital-manage-xxl-client`，暴露 `8091`
- `hospital-ui`，Nginx 托管静态前端，暴露 `3000`

常用覆盖变量：

```text
MYSQL_ROOT_PASSWORD=200433
MYSQL_DATABASE=hospital_manage
MYSQL_PORT=3306
SERVER_HTTP_PORT=8090
SERVER_RPC_PORT=7080
CLIENT_HTTP_PORT=8091
UI_HTTP_PORT=3000
XXL_CONF_ADMIN_ADDRESS=
```

## 7. 验证

构建验证：

```powershell
mvn -s settings-local.xml -DskipTests clean package
```

医院模块全量检查：

```powershell
powershell -ExecutionPolicy Bypass -File tools\full_hospital_module_check.ps1
```

跨模块集成测试：

```powershell
powershell -ExecutionPolicy Bypass -File tools\integration_test.ps1 -StartLocalStack
```

Docker 配置语法检查：

```powershell
docker compose -f docker-compose.yml config
```
