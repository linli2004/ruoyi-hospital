# 修复所有DO类中的重复字段问题
$basePath = "c:\Users\30532\Desktop\ruoyi-vue-pro-master-jdk17\ruoyi-vue-pro-master-jdk17\yudao-module-hospital\src\main\java\cn\iocoder\yudao\module\hospital\dal\dataobject"

# 查找所有DO.java文件
$doFiles = Get-ChildItem -Path $basePath -Recurse -Name "*.java" | Where-Object { $_ -match "DO\.java$" }

Write-Host "找到 $($doFiles.Count) 个DO类文件"

foreach ($file in $doFiles) {
    $filePath = Join-Path $basePath $file
    Write-Host "处理文件: $file"
    
    # 读取文件内容
    $content = Get-Content -Path $filePath -Raw
    
    # 检查是否包含重复的字段定义
    $hasDuplicateFields = $false
    
    # 检查并移除重复的creator字段
    if ($content -match '\s*/\*\*\s*\*\s*创建者\s*\*/\s*private\s+String\s+createBy;') {
        $content = $content -replace '\s*/\*\*\s*\*\s*创建者\s*\*/\s*private\s+String\s+createBy;\s*',''
        $hasDuplicateFields = $true
    }
    
    if ($content -match '\s*/\*\*\s*\*\s*创建者\s*\*/\s*private\s+String\s+creator;') {
        $content = $content -replace '\s*/\*\*\s*\*\s*创建者\s*\*/\s*private\s+String\s+creator;\s*',''
        $hasDuplicateFields = $true
    }
    
    # 检查并移除重复的updater字段
    if ($content -match '\s*/\*\*\s*\*\s*更新者\s*\*/\s*private\s+String\s+updateBy;') {
        $content = $content -replace '\s*/\*\*\s*\*\s*更新者\s*\*/\s*private\s+String\s+updateBy;\s*',''
        $hasDuplicateFields = $true
    }
    
    if ($content -match '\s*/\*\*\s*\*\s*更新者\s*\*/\s*private\s+String\s+updater;') {
        $content = $content -replace '\s*/\*\*\s*\*\s*更新者\s*\*/\s*private\s+String\s+updater;\s*',''
        $hasDuplicateFields = $true
    }
    
    # 检查并移除重复的deleted字段
    if ($content -match '\s*/\*\*\s*\*\s*重写deleted字段，标记为不存在于数据库表中\s*\*/\s*@TableField\(exist\s*=\s*false\)\s*private\s+Boolean\s+deleted;') {
        $content = $content -replace '\s*/\*\*\s*\*\s*重写deleted字段，标记为不存在于数据库表中\s*\*/\s*@TableField\(exist\s*=\s*false\)\s*private\s+Boolean\s+deleted;\s*',''
        $hasDuplicateFields = $true
    }
    
    if ($content -match '\s*/\*\*\s*\*\s*是否删除\s*\*/\s*private\s+Boolean\s+deleted;') {
        $content = $content -replace '\s*/\*\*\s*\*\s*是否删除\s*\*/\s*private\s+Boolean\s+deleted;\s*',''
        $hasDuplicateFields = $true
    }
    
    # 如果有修改，保存文件
    if ($hasDuplicateFields) {
        Set-Content -Path $filePath -Value $content -Encoding UTF8
        Write-Host "  ✅ 已修复重复字段"
    } else {
        Write-Host "  ✅ 无重复字段"
    }
}

Write-Host "\n所有DO类修复完成！"
