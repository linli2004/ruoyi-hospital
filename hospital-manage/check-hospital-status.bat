@echo off
chcp 65001 >nul
echo ======================================
echo   医院模块功能诊断工具
echo =====================================
echo.

set /p MYSQL_PATH="请输入MySQL路径（直接回车使用默认mysql）: "
if "%MYSQL_PATH%"=="" set MYSQL_PATH=mysql

set /p DB_HOST="数据库主机（默认localhost）: "
if "%DB_HOST%"=="" set DB_HOST=localhost

set /p DB_PORT="数据库端口（默认3306）: "
if "%DB_PORT%"=="" set DB_PORT=3306

set /p DB_USER="数据库用户名（默认root）: "
if "%DB_USER%"=="" set DB_USER=root

set /p DB_PASS="数据库密码（直接回车无密码）: "

set /p DB_NAME="数据库名称（默认hospital）: "
if "%DB_NAME%"=="" set DB_NAME=hospital

echo.
echo [1/5] 测试MySQL连接...
%MYSQL_PATH% -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% -e "SELECT 1;" %DB_NAME% >nul 2>&1
if errorlevel 1 (
    echo ❌ MySQL连接失败！
    echo 请检查：
    echo   1. MySQL服务是否启动
    echo   2. 连接参数是否正确
    pause
    exit /b 1
) else (
    echo ✅ MySQL连接成功
)

echo.
echo [2/5] 检查医院管理菜单是否存在...
%MYSQL_PATH% -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% -e "SELECT id, name, path FROM system_menu WHERE path='/hospital' AND deleted=0;" %DB_NAME% 2>nul | findstr /i "医院"
if errorlevel 1 (
    echo ❌ 医院管理菜单不存在！
    echo 需要执行菜单初始化脚本
    set MENU_EXISTS=0
) else (
    echo ✅ 医院管理菜单已存在
    set MENU_EXISTS=1
)

echo.
echo [3/5] 检查子菜单数量...
for /f "tokens=*" %%a in ('%MYSQL_PATH% -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% -N -e "SELECT COUNT(*) FROM system_menu WHERE parent_id=(SELECT id FROM system_menu WHERE path='/hospital' LIMIT 1) AND deleted=0;" %DB_NAME% 2^>nul') do set SUBMENU_COUNT=%%a
echo 当前子菜单数量: %SUBMENU_COUNT%/22
if %SUBMENU_COUNT% LSS 22 (
    echo ⚠️ 子菜单数量不足，可能需要重新初始化
) else (
    echo ✅ 子菜单数量正常
)

echo.
echo [4/5] 检查管理员权限...
for /f "tokens=*" %%a in ('%MYSQL_PATH% -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% -N -e "SELECT COUNT(*) FROM system_role_menu WHERE role_id=1 AND menu_id IN (SELECT id FROM system_menu WHERE path='/hospital' OR parent_id IN (SELECT id FROM system_menu WHERE path='/hospital')) AND deleted=0;" %DB_NAME% 2^>nul') do set PERM_COUNT=%%a
echo 管理员已分配的医院菜单权限数: %PERM_COUNT%
if %PERM_COUNT% EQU 0 (
    echo ❌ 管理员角色没有医院模块权限！
    echo 需要执行权限分配
) else (
    echo ✅ 已分配管理员权限
)

echo.
echo ======================================
echo   诊断结果汇总
echo =====================================
echo.

if %MENU_EXISTS% EQU 0 (
    echo 🔴 问题：菜单未初始化
    echo 解决：运行 fix-hospital-module.ps1
) else if %SUBMENU_COUNT% LSS 22 (
    echo 🟡 问题：菜单不完整
    echo 解决：重新运行 fix-hospital-module.ps1
) else if %PERM_COUNT% EQU 0 (
    echo 🟡 问题：权限未分配
    echo 解决：运行 fix-hospital-module.ps1
) else (
    echo 🟢 状态：配置完整
    echo.
    echo 如果仍无法看到菜单，请：
    echo   1. 清除浏览器缓存（Ctrl+Shift+Delete）
    echo   2. 重新登录系统
)

echo.
echo [5/5] 详细信息...
echo.
echo 数据库信息：
echo   主机: %DB_HOST%:%DB_PORT%
echo   数据库: %DB_NAME%
echo.
echo 菜单列表：
%MYSQL_PATH% -h%DB_HOST% -P%DB_PORT% -u%DB_USER% -p%DB_PASS% -e "SELECT id, name, sort FROM system_menu WHERE parent_id=(SELECT id FROM system_menu WHERE path='/hospital' LIMIT 1) AND deleted=0 ORDER BY sort;" %DB_NAME% 2>nul

echo.
echo ======================================
pause
