# hospital-manage-xxl

基于 XXL-RPC 拆分的医院管理模块，包含 RPC 服务端、HTTP 客户端网关、医院业务 API、数据库脚本和持久化部署配置。

## 模块

- `hospital-manage-xxl-api`: DTO 和 RPC Service 接口。
- `hospital-manage-xxl-server`: RPC Provider，默认 HTTP `8090`，RPC `7080`。
- `hospital-manage-xxl-client`: RPC Invoker 和前端 HTTP API，默认 `8091`。
- `hospital-module-hospital`: 从原 `hospital-manage` 迁移的医院业务模块源码。
- `sql`: 22 张医院业务表初始化脚本和基础数据。
- `docker`: server/client/frontend 镜像构建与 Nginx 配置。
- `tools`: 启停、全量检查、集成测试和迁移幂等校验脚本。

## 快速启动

构建：

```powershell
mvn -s settings-local.xml -DskipTests clean package
```

Jar 方式启动：

```powershell
powershell -ExecutionPolicy Bypass -File tools\start_xxl_stack.ps1
```

停止：

```powershell
powershell -ExecutionPolicy Bypass -File tools\stop_xxl_stack.ps1
```

Docker Compose 持久化启动：

```powershell
powershell -ExecutionPolicy Bypass -File .\start.ps1 -Build
```

或：

```bash
./start.sh --build
```

## 验证

医院模块全量检查：

```powershell
powershell -ExecutionPolicy Bypass -File tools\full_hospital_module_check.ps1
```

跨模块集成测试：

```powershell
powershell -ExecutionPolicy Bypass -File tools\integration_test.ps1 -StartLocalStack
```

数据库迁移幂等校验：

```powershell
powershell -ExecutionPolicy Bypass -File tools\verify_schema_migration_idempotent.ps1
```

## 文档

- `DEPLOY.md`: 部署与运维说明。
- `MIGRATION_COMPLETE_REPORT.md`: 迁移完成报告和验证结果。
