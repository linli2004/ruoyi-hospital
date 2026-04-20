# 批量修复所有Mapper接口中的createBy和updateBy字段引用
$basePath = "c:\Users\30532\Desktop\ruoyi-vue-pro-master-jdk17\ruoyi-vue-pro-master-jdk17\yudao-module-hospital\src\main\java\cn\iocoder\yudao\module\hospital\dal\mysql"

# 查找所有Mapper.java文件
$mapperFiles = Get-ChildItem -Path $basePath -Recurse -Name "*Mapper.java"

Write-Host "找到 $($mapperFiles.Count) 个Mapper文件"

foreach ($file in $mapperFiles) {
    $filePath = Join-Path $basePath $file
    Write-Host "修复文件: $file"
    
    # 读取文件内容
    $content = Get-Content -Path $filePath -Raw
    
    # 检查是否包含createBy或updateBy字段引用
    $hasCreateBy = $content -match 'getCreateBy\(\)'
    $hasUpdateBy = $content -match 'getUpdateBy\(\)'
    
    if ($hasCreateBy -or $hasUpdateBy) {
        # 移除createBy字段引用
        $content = $content -replace '\.eqIfPresent\([^\)]*getCreateBy\(\)[^\)]*\)\s*',''
        # 移除updateBy字段引用
        $content = $content -replace '\.eqIfPresent\([^\)]*getUpdateBy\(\)[^\)]*\)\s*',''
        
        # 保存修改
        Set-Content -Path $filePath -Value $content -Encoding UTF8
        Write-Host "  ✅ 已修复字段引用"
    } else {
        Write-Host "  ✅ 无需修复"
    }
}

Write-Host "\n所有Mapper文件修复完成！"
