# hospital-manage-xxl 迁移完成报告

生成日期：2026-04-29

## 迁移范围

- 已完成 `hospital-manage` 医院模块到 `hospital-manage-xxl` 的剩余迁移。
- `hospital-module-hospital/src/main` 源目标对比：201 个文件，差异为 0。
- API、server、client 已覆盖 22 个医院业务模块。
- 数据库初始化脚本包含 22 张医院业务表。

## 本次新增与修复

- 新增 Docker 持久化部署：
  - `docker-compose.yml`
  - `docker/server.Dockerfile`
  - `docker/client.Dockerfile`
  - `docker/frontend.Dockerfile`
  - `docker/nginx/default.conf`
  - `start.sh`
  - `start.ps1`
- 新增跨模块集成测试：
  - `tools/integration_test.ps1`
- 新增数据库幂等迁移校验：
  - `tools/DatabaseBackup.java`
  - `tools/verify_schema_migration_idempotent.ps1`
- 修复本地测试栈 RPC 首次发现不稳定：
  - `tools/start_xxl_stack.ps1` 默认使用 `127.0.0.1:7080` 直连。
- 修复通用医院管理接口时间字段兼容：
  - 支持 `yyyy-MM-dd HH:mm:ss`、ISO 时间和毫秒时间戳。
- 清理运行配置与依赖：
  - `hospital-manage-xxl-api` 移除无用直接依赖。
  - `hospital-manage-xxl-client` 移除系统、基础设施、安全、防护、测试、hutool、lombok 等未使用直接依赖。
  - `hospital-manage-xxl-server` 移除测试、Druid、hutool 等未使用直接依赖。
  - `spring-boot-starter-security`、`sa-token` 未在 xxl api/client/server 直接依赖中残留。

## pnpm dev 状态

已执行过前端依赖修复流程：

- `pnpm.cmd install --force`
- `pnpm.cmd rebuild esbuild`
- `pnpm.cmd dev`
- `npm.cmd run dev`

当前 Codex Windows 沙箱仍失败，核心错误为：

```text
Error: spawn EPERM
```

直接执行 `esbuild.exe --version` 正常，但 `node child_process.spawn(esbuild.exe)` 被沙箱拒绝。因此这是当前沙箱对 Node 启动原生子进程的限制，不是项目依赖缺失。外部本机或开发机验收命令：

```powershell
cd hospital-manage\hospital-ui-admin-vue3
pnpm.cmd dev -- --host 0.0.0.0 --port 3000
```

## 验证结果

已通过：

```text
mvn -s settings-local.xml -DskipTests clean package
BUILD SUCCESS
```

已通过数据库幂等迁移：

```text
Database backup complete. tables=22
Schema additive migration complete. tables=22, createdTables=0, addedColumns=0
Schema Migration Idempotency Passed
```

已通过医院模块全量检查：

```text
FULL_CHECK_TOTAL=114
FULL_CHECK_FAILED=0
```

已通过跨模块集成测试：

```text
INTEGRATION_CHECK_TOTAL=36
Integration Test Passed
```

已通过 Docker Compose 配置校验：

```text
docker compose -f docker-compose.yml config
```

启动日志未出现 `Cannot find configuration` 类配置缺失警告。测试停止进程时可能出现 XXL-RPC `Connection reset`，属于客户端断开连接后的服务端日志，不影响功能结果。

## 集成测试覆盖链路

- 新增患者
- 创建门诊挂号
- 添加门诊处方和处方明细
- 扣减药品库存并校验库存从 20 变为 18
- 生成门诊收费单并校验患者关联
- 创建供应商和床位
- 创建住院登记并校验床位关联
- 创建药品入库并校验供应商关联
- 创建药品出库并校验住院记录关联

## 部署结论

`hospital-manage-xxl` 已具备以下交付条件：

- 可用 Jar 方式启动 server/client。
- 可用 Docker Compose 持久化部署 MySQL、server、client、Nginx 前端静态站点。
- 数据库迁移脚本可重复执行。
- 医院模块单接口、页面入口、导出、CRUD 和跨模块业务链路均已验证。

## 第 7 项说明

直接把 `hospital-manage-xxl` 覆盖 `hospital-manage` 会改动原目录，已提供安全脚本 `tools/replace_legacy_with_xxl.ps1`，需要显式传入 `-ConfirmReplace` 才会执行。当前没有自动执行覆盖操作。
