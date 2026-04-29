# hospital-manage-ui 对接 hospital-manage-xxl 使用说明（手动启动版）

## 1. 链路说明

`hospital-manage-ui` -> `hospital-manage-xxl-client (8091)` -> `xxl-rpc` -> `hospital-manage-xxl-server (8090 + 7080)`

已在 `xxl-client` 增加 `/admin-api` 兼容层，前端可直接走 `8091`。

## 2. 前置条件

- JDK 17+（本机 JDK 21/25 也可）
- Maven 3.9+
- MySQL 8+
- Node.js 18+、pnpm 8+

## 3. 数据库初始化

在 MySQL 执行：

1. `hospital-manage-xxl/sql/step1_patient_drug_init.sql`
2. `hospital-manage-xxl/sql/step2_remaining_tables_init.sql`

并确认 `hospital-manage-xxl-server/src/main/resources/application.properties` 中数据源可连通本机库。

## 4. UI 本地环境配置

文件：`hospital-manage/hospital-ui-admin-vue3/.env.local`

```env
VITE_BASE_URL='http://127.0.0.1:8091'
VITE_API_URL=/admin-api
VITE_PORT=5173
VITE_APP_CAPTCHA_ENABLE=false
VITE_APP_TENANT_ENABLE=false
```

## 5. 手动启动（不使用脚本）

### 5.1 构建后端

```powershell
cd hospital-manage-xxl
mvn -q -s settings-local.xml -DskipTests package
```

### 5.2 启动 server（终端 A）

```powershell
cd hospital-manage-xxl/hospital-manage-xxl-server
java -jar target/hospital-manage-xxl-server-2026.01-SNAPSHOT.jar
```

### 5.3 启动 client（终端 B）

```powershell
cd hospital-manage-xxl/hospital-manage-xxl-client
java -jar target/hospital-manage-xxl-client-2026.01-SNAPSHOT.jar
```

### 5.4 启动前端（终端 C）

优先使用开发模式：

```powershell
cd hospital-manage/hospital-ui-admin-vue3
pnpm.cmd dev
```

如果当前环境出现 `Error: spawn EPERM`（Node 子进程被系统策略拦截），使用静态包方式：

```powershell
cd hospital-manage/hospital-ui-admin-vue3/dist
python -m http.server 3000 --bind 127.0.0.1
```

然后访问：

- Dev 模式：`http://127.0.0.1:5173`
- 静态模式：`http://127.0.0.1:3000`

## 6. 联调验证

### 6.1 API 快速验证

```powershell
# 登录
Invoke-RestMethod -Method Post -Uri "http://127.0.0.1:8091/admin-api/system/auth/login" `
  -ContentType "application/json" `
  -Body (@{username='admin'; password='admin123'} | ConvertTo-Json)

# 菜单与权限
Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/admin-api/system/auth/get-permission-info"

# patient / drug
Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/admin-api/hospital/patient/page?pageNo=1&pageSize=10"
Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/admin-api/hospital/drug/page?pageNo=1&pageSize=10"
```

预期：返回 `code=200`。

### 6.2 前端验证

1. 打开 UI（5173 或 3000）。
2. 使用 `admin / admin123` 登录。
3. 进入“医院管理”菜单，打开 `患者信息`、`药品信息` 页面。
4. 浏览器 Network 中查看请求状态应为 `200`。

## 7. 本次实测结果（2026-04-28）

- `POST /admin-api/system/auth/login` -> `200`
- `GET /admin-api/hospital/patient/page` -> `200`
- `GET /admin-api/hospital/drug/page` -> `200`
- CORS 预检（Origin `http://127.0.0.1:3000`）-> `200`
- 静态前端首页 `http://127.0.0.1:3000` -> `200`

## 8. 常见问题

### 8.1 `pnpm dev` 报 `spawn EPERM`

这是系统/沙箱权限限制导致 `esbuild` 子进程无法拉起，不是业务代码错误。可选处理：

1. 先按上面的静态包方式启动前端进行联调；
2. 在本机管理员终端重试；
3. 检查杀软或系统策略对白名单（`node.exe`、`esbuild.exe`）的限制。

### 8.2 冷启动后首个业务请求偶发失败

可能是 client 与 server 的 RPC 连接尚在建立，等待 1-3 秒重试即可。
