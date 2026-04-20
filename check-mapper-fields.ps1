# 检查所有Mapper接口中的createBy和updateBy字段引用
$basePath = "c:\Users\30532\Desktop\ruoyi-vue-pro-master-jdk17\ruoyi-vue-pro-master-jdk17\yudao-module-hospital\src\main\java\cn\iocoder\yudao\module\hospital\dal\mysql"

# 查找所有Mapper.java文件
$mapperFiles = Get-ChildItem -Path $basePath -Recurse -Name "*Mapper.java"

Write-Host "找到 $($mapperFiles.Count) 个Mapper文件"

foreach ($file in $mapperFiles) {
    $filePath = Join-Path $basePath $file
    Write-Host "检查文件: $file"
    
    # 读取文件内容
    $content = Get-Content -Path $filePath -Raw
    
    # 检查是否包含createBy或updateBy字段引用
    $hasCreateBy = $content -match 'getCreateBy\(\)'
    $hasUpdateBy = $content -match 'getUpdateBy\(\)'
    
    if ($hasCreateBy -or $hasUpdateBy) {
        Write-Host "  ⚠️  包含已移除的字段引用:"
        if ($hasCreateBy) {
            Write-Host "    - createBy"
        }
        if ($hasUpdateBy) {
            Write-Host "    - updateBy"
        }
    } else {
        Write-Host "  ✅ 无已移除字段引用"
    }
}

Write-Host "\n检查完成！"
