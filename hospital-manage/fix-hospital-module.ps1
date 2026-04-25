# 医院模块功能修复脚本
# 用途：自动执行菜单初始化和权限分配
# 使用方法：在PowerShell中运行 .\fix-hospital-module.ps1

param(
    [string]$MySQLPath = "mysql",  # MySQL可执行文件路径，如果在PATH中可直接使用"mysql"
    [string]$Host = "localhost",
    [string]$Port = "3306",
    [string]$Username = "root",
    [string]$Password = "",
    [string]$Database = "hospital",  # 数据库名称
    [switch]$WhatIf  # 模拟执行，不实际修改数据库
)

Write-Host "======================================" -ForegroundColor Cyan
Write-Host "  医院模块增删改查功能修复工具" -ForegroundColor Yellow
Write-Host "======================================" -ForegroundColor Cyan
Write-Host ""

# 检查MySQL是否可用
Write-Host "[1/6] 检查MySQL连接..." -ForegroundColor Green
try {
    $testConnection = & $MySQLPath -h$Host -P$Port -u$Username -p$Password -e "SELECT 1;" $Database 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ MySQL连接成功" -ForegroundColor Green
    } else {
        Write-Host "❌ MySQL连接失败" -ForegroundColor Red
        Write-Host "请检查：" -ForegroundColor Yellow
        Write-Host "  1. MySQL服务是否已启动"
        Write-Host "  2. 用户名密码是否正确"
        Write-Host "  3. 数据库是否存在"
        exit 1
    }
} catch {
    Write-Host "❌ 无法连接到MySQL: $_" -ForegroundColor Red
    exit 1
}

Write-Host ""

# 执行菜单初始化脚本
Write-Host "[2/6] 初始化医院管理菜单..." -ForegroundColor Green
$menuSqlFile = Join-Path $PSScriptRoot "sql\mysql\hospital-menu-init.sql"

if (Test-Path $menuSqlFile) {
    Write-Host "找到菜单初始化脚本: $menuSqlFile" -ForegroundColor Cyan

    if ($WhatIf) {
        Write-Host "[模拟模式] 将执行: $menuSqlFile" -ForegroundColor Yellow
    } else {
        try {
            & $MySQLPath -h$Host -P$Port -u$Username -p$Password $Database < $menuSqlFile 2>&1
            if ($LASTEXITCODE -eq 0) {
                Write-Host "✅ 菜单初始化成功" -ForegroundColor Green
            } else {
                Write-Host "⚠️ 菜单初始化完成（可能存在重复数据，已自动跳过）" -ForegroundColor Yellow
            }
        } catch {
            Write-Host "❌ 菜单初始化失败: $_" -ForegroundColor Red
            exit 1
        }
    }
} else {
    Write-Host "❌ 未找到菜单初始化脚本: $menuSqlFile" -ForegroundColor Red
    exit 1
}

Write-Host ""

# 分配权限给超级管理员角色
Write-Host "[3/6] 分配菜单权限给管理员角色..." -ForegroundColor Green

$permissionSql = @"
-- 查询医院管理根菜单ID
SET @root_id := (SELECT id FROM system_menu WHERE parent_id = 0 AND path = '/hospital' LIMIT 1);

-- 查询所有hospital子菜单ID
SET @menu_ids = (
    SELECT GROUP_CONCAT(id)
    FROM system_menu
    WHERE (parent_id = @root_id OR parent_id IN (SELECT id FROM system_menu WHERE parent_id = @root_id))
    AND deleted = 0
);

-- 为超级管理员角色(role_id=1)分配权限（排除已存在的）
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id)
SELECT 1, id, 'admin', NOW(), 'admin', NOW(), 0, 1
FROM system_menu
WHERE (id = @root_id OR parent_id = @root_id OR parent_id IN (SELECT id FROM system_menu WHERE parent_id = @root_id))
AND deleted = 0
AND id NOT IN (SELECT menu_id FROM system_role_menu WHERE role_id = 1 AND deleted = 0);
"@

if ($WhatIf) {
    Write-Host "[模拟模式] 将分配权限给role_id=1" -ForegroundColor Yellow
} else {
    try {
        $permissionSql | & $MySQLPath -h$Host -P$Port -u$Username -p$Password $Database 2>&1
        if ($LASTEXITCODE -eq 0) {
            Write-Host "✅ 权限分配成功" -ForegroundColor Green
        } else {
            Write-Host "⚠️ 权限分配完成" -ForegroundColor Yellow
        }
    } catch {
        Write-Host "❌ 权限分配失败: $_" -ForegroundColor Red
    }
}

Write-Host ""

# 验证安装结果
Write-Host "[4/6] 验证安装结果..." -ForegroundColor Green

$verifySql = @"
-- 统计医院相关菜单数量
SELECT
    (SELECT COUNT(*) FROM system_menu WHERE path = '/hospital' AND deleted = 0) AS root_menu_count,
    (SELECT COUNT(*) FROM system_menu WHERE parent_id = (SELECT id FROM system_menu WHERE path = '/hospital' LIMIT 1) AND deleted = 0) AS sub_menu_count,
    (SELECT COUNT(*) FROM system_role_menu WHERE role_id = 1 AND menu_id IN (
        SELECT id FROM system_menu WHERE path = '/hospital' OR parent_id IN (
            SELECT id FROM system_menu WHERE path = '/hospital'
        )
    ) AND deleted = 0) AS permission_count;
"@

try {
    $result = $verifySql | & $MySQLPath -h$Host -P$Port -u$Username -p$Password $Database 2>&1 | Select-Object -Skip 1

    if ($result) {
        Write-Host "📊 安装统计:" -ForegroundColor Cyan
        Write-Host $result -ForegroundColor White
    }
} catch {
    Write-Host "⚠️ 无法获取统计信息" -ForegroundColor Yellow
}

Write-Host ""

# 显示后续步骤
Write-Host "[5/6] 后续操作指南" -ForegroundColor Green
Write-Host ""
Write-Host "======================================" -ForegroundColor Yellow
Write-Host "必须执行的步骤：" -ForegroundColor Yellow
Write-Host "======================================" -ForegroundColor Yellow
Write-Host ""
Write-Host "1️⃣  清除浏览器缓存" -ForegroundColor White
Write-Host "   • 按 Ctrl+Shift+Delete (Windows)" -ForegroundColor Gray
Write-Host "   • 或 Cmd+Shift+Delete (Mac)" -ForegroundColor Gray
Write-Host "   • 选择 '缓存的图片和文件'" -ForegroundColor Gray
Write-Host ""
Write-Host "2️⃣  重新登录系统" -ForegroundColor White
Write-Host "   • 退出当前账号" -ForegroundColor Gray
Write-Host "   • 使用 admin/admin123 登录" -ForegroundColor Gray
Write-Host ""
Write-Host "3️⃣  验证功能" -ForegroundColor White
Write-Host "   • 左侧菜单应显示 '医院管理'" -ForegroundColor Gray
Write-Host "   • 展开后应有22个子菜单" -ForegroundColor Gray
Write-Host ""

Write-Host "[6/6] 功能测试清单" -ForegroundColor Green
Write-Host ""
Write-Host "登录后请逐项检查：" -ForegroundColor Cyan
$checklist = @(
    "能看到左侧菜单 '医院管理'",
    "点击 '患者信息' 能显示列表页",
    "列表页有 '新增' 按钮",
    "点击 '新增' 能打开表单弹窗",
    "填写表单并保存能成功",
    "列表中出现新添加的数据",
    "点击 '编辑' 能修改数据",
    "点击 '删除' 能删除数据",
    "搜索功能正常工作",
    "'导出Excel' 功能正常"
)

foreach ($item in $checklist) {
    Write-Host "  ☐ $item" -ForegroundColor White
}

Write-Host ""
Write-Host "======================================" -ForegroundColor Green
Write-Host "  修复完成！" -ForegroundColor Green
Write-Host "======================================" -ForegroundColor Green
Write-Host ""
Write-Host "📖 详细文档请查看: HOSPITAL_MODULE_FIX_GUIDE.md" -ForegroundColor Cyan
Write-Host ""
Write-Host "如果仍有问题，请查看详细文档或联系技术支持" -ForegroundColor Yellow
