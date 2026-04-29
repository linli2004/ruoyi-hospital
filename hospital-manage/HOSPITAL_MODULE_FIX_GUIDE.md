# 医院模块增删改查功能修复指南

## 📋 问题诊断结果

经过全面检查，**hospital模块的后端和前端代码都是完整的**，包含：
- ✅ 22个业务模块的完整CRUD接口
- ✅ 前端API调用和页面组件
- ✅ 安全配置和路由前缀
- ✅ 菜单权限SQL脚本

**问题原因：数据库菜单未初始化或权限未分配**

---

## 🛠️ 修复步骤

### 步骤1: 初始化数据库菜单（必须执行）

#### 方式A：通过MySQL客户端执行

```bash
# 1. 连接到你的MySQL数据库
mysql -u root -p your_database_name

# 2. 执行菜单初始化脚本
source sql/mysql/hospital-menu-init.sql;
```

#### 方式B：通过命令行直接执行

```bash
mysql -u root -p your_database_name < sql/mysql/hospital-menu-init.sql
```

#### 方式C：使用Navicat/DBeaver等工具

1. 打开数据库管理工具
2. 连接到项目使用的数据库
3. 打开并执行 `sql/mysql/hospital-menu-init.sql` 文件

---

### 步骤2: 分配菜单权限给角色

执行完菜单SQL后，需要给管理员角色分配权限：

```sql
-- 查询医院管理菜单的ID
SELECT id, name FROM system_menu WHERE name = '医院管理';

-- 假设查询到的ID为 @hospital_menu_id，给超级管理员角色（ID=1）分配权限
-- 先查看role_id为1的角色是否已有该菜单权限
SELECT * FROM system_role_menu WHERE role_id = 1 AND menu_id = @hospital_menu_id;

-- 如果没有，插入权限记录
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id)
SELECT 1, id, 'admin', NOW(), 'admin', NOW(), 0, 1
FROM system_menu
WHERE parent_id = (SELECT id FROM system_menu WHERE name = '医院管理' LIMIT 1)
AND id NOT IN (SELECT menu_id FROM system_role_menu WHERE role_id = 1);
```

或者通过**后台管理系统**操作：
1. 使用管理员账号登录系统
2. 进入 **系统管理 → 角色管理**
3. 编辑 **超级管理员** 角色
4. 在菜单权限树中勾选 **医院管理** 及其所有子菜单
5. 保存

---

### 步骤3: 清除缓存并重新登录

#### 后端操作（如果使用了Redis缓存）

```bash
# 如果使用Redis，需要清除权限缓存
redis-cli FLUSHDB
```

#### 前端操作

1. **清除浏览器缓存**（推荐）
   - 按 `Ctrl + Shift + Delete`（Windows）或 `Cmd + Shift + Delete`（Mac）
   - 选择清除"缓存的图片和文件"
   - 或者使用无痕/隐私模式打开

2. **重新登录**
   - 退出当前账号
   - 重新使用管理员账号登录
   - 登录后应该能在左侧菜单看到"医院管理"

---

### 步骤4: 验证功能

登录后检查以下功能：

#### ✅ 应该看到的菜单结构
```
医院管理
├── 药品信息
├── 药品入库
├── 药品出库
├── 药品报废
├── 病床管理
├── 住院医嘱
├── 病程记录
├── 住院发药
├── 护理记录
├── 住院登记
├── 住院结算
├── 检验申请
├── 检验项目
├── 检验报告
├── 门诊收费
├── 门诊病历
├── 门诊处方
├── 处方明细
├── 门诊挂号
├── 患者信息
├── 患者随访
└── 供应商管理
```

#### ✅ 每个模块应包含的功能按钮
- **搜索栏** - 支持多条件查询
- **新增按钮** - 打开表单弹窗
- **编辑按钮** - 修改已有数据
- **删除按钮** - 删除单条数据
- **批量删除** - 多选删除
- **导出Excel** - 导出数据

---

## 🔧 如果仍有问题

### 问题1: 执行SQL报错

**错误信息**: `Duplicate entry xxx for key 'PRIMARY'`

**解决方案**: SQL脚本已经考虑了去重逻辑，如果仍然报错，可以先清理旧数据：

```sql
-- ⚠️ 谨慎执行，会删除所有hospital相关菜单
DELETE FROM system_role_menu WHERE menu_id IN (
    SELECT id FROM system_menu WHERE path LIKE '/hospital%' OR parent_id IN (
        SELECT id FROM system_menu WHERE path = '/hospital'
    )
);

DELETE FROM system_menu WHERE path = '/hospital' OR parent_id IN (
    SELECT id FROM (SELECT id FROM system_menu WHERE path = '/hospital') AS temp
);
```

然后重新执行 `hospital-menu-init.sql`

---

### 问题2: 登录后看不到菜单

**可能原因**:
1. 角色权限未正确分配
2. 浏览器缓存未清除
3. 前端路由未正确加载

**解决方案**:

1. 检查数据库中的权限分配：
```sql
-- 查看管理员角色的菜单权限数量
SELECT COUNT(*) FROM system_role_menu WHERE role_id = 1;

-- 查看是否包含hospital菜单
SELECT m.name, m.path
FROM system_menu m
JOIN system_role_menu rm ON m.id = rm.menu_id
WHERE rm.role_id = 1 AND m.name LIKE '%医院%';
```

2. 打开浏览器开发者工具（F12），查看Console是否有错误

3. 检查Network标签，看 `/admin-api/system/auth/get-permission-info` 接口返回的数据中是否包含hospital相关菜单

---

### 问题3: API请求404或403错误

**检查项**:

1. **确认后端已启动**且端口正确（默认48080）
   ```bash
   # 检查后端日志
   # 确认看到类似日志：
   # Started HospitalServerApplication in x.x seconds
   ```

2. **确认前端API地址配置正确**
   - 检查 `.env.dev` 文件
   ```
   VITE_BASE_URL='http://localhost:48080'  # 或你的后端地址
   VITE_API_URL=/admin-api
   ```

3. **测试API是否可访问**
   ```bash
   # 在浏览器访问（需先登录获取token）
   http://localhost:48080/admin-api/hospital/patient/page
   ```

---

## 📊 技术细节说明

### API路径映射原理

| 配置项 | 值 | 说明 |
|--------|-----|------|
| Controller路径 | `/hospital/patient` | PatientController定义的路径 |
| 自动添加前缀 | `/admin-api` | WebMvc自动配置 |
| 实际访问路径 | `/admin-api/hospital/patient` | 前端调用的完整路径 |

**配置位置**: [WebProperties.java](hospital-framework/hospital-spring-boot-starter-web/src/main/java/cn/iocoder/hospital/framework/web/config/WebProperties.java:22)

```java
private Api adminApi = new Api("/admin-api", "**.controller.admin.**");
```

### 安全配置说明

[SecurityConfiguration.java](hospital-module-hospital/src/main/java/cn/iocoder/hospital/module/hospital/framework/security/SecurityConfiguration.java:20) 已放行所有hospital接口：

```java
registry.requestMatchers("/admin-api/hospital/**").permitAll();
```

---

## 🎯 快速验证清单

- [ ] 已执行 `hospital-menu-init.sql`
- [ ] 已给管理员角色分配hospital菜单权限
- [ ] 已清除浏览器缓存
- [ ] 已重新登录系统
- [ ] 左侧菜单显示"医院管理"
- [ ] 点击子菜单能正常显示列表页
- [ ] 新增功能正常
- [ ] 编辑功能正常
- [ ] 删除功能正常
- [ ] 搜索功能正常
- [ ] 导出功能正常

全部勾选✅即表示修复成功！

---

## 📞 需要帮助？

如果按照以上步骤仍无法解决问题，请提供：

1. **浏览器控制台截图**（F12 -> Console）
2. **Network标签中的失败请求详情**
3. **后端启动日志**（最后50行）
4. **执行的SQL及返回结果**

---

**最后更新时间**: 2026-04-24
**适用版本**: hospital-manage (基于ruoyi-vue-pro)
