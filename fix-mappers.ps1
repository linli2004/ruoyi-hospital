# 批量修复所有Mapper接口中的createBy和updateBy字段引用
$basePath = "c:\Users\30532\Desktop\ruoyi-vue-pro-master-jdk17\ruoyi-vue-pro-master-jdk17\yudao-module-hospital\src\main\java\cn\iocoder\yudao\module\hospital\dal\mysql"

# 手动指定需要修复的Mapper文件
$mapperFiles = @(
    "drugoutbound\DrugOutboundMapper.java",
    "drugscrap\DrugScrapMapper.java",
    "hospitalbed\HospitalBedMapper.java",
    "inpatientadvice\InpatientAdviceMapper.java",
    "inpatientcourserecord\InpatientCourseRecordMapper.java",
    "inpatientdrugdelivery\InpatientDrugDeliveryMapper.java",
    "inpatientnursingrecord\InpatientNursingRecordMapper.java",
    "inpatientregistration\InpatientRegistrationMapper.java",
    "inpatientsettlement\InpatientSettlementMapper.java",
    "inspectionapply\InspectionApplyMapper.java",
    "inspectionitem\InspectionItemMapper.java",
    "inspectionreport\InspectionReportMapper.java",
    "outpatientcharge\OutpatientChargeMapper.java",
    "outpatientmedicalrecord\OutpatientMedicalRecordMapper.java",
    "outpatientprescription\OutpatientPrescriptionMapper.java",
    "outpatientprescriptionitem\OutpatientPrescriptionItemMapper.java",
    "outpatientregistration\OutpatientRegistrationMapper.java",
    "patient\PatientMapper.java",
    "patientfollow\PatientFollowMapper.java",
    "supplier\SupplierMapper.java"
)

Write-Host "开始修复 $($mapperFiles.Count) 个Mapper文件"

foreach ($file in $mapperFiles) {
    $filePath = Join-Path $basePath $file
    Write-Host "修复文件: $file"
    
    # 读取文件内容
    $content = Get-Content -Path $filePath -Raw
    
    # 移除createBy和updateBy字段引用
    $content = $content -replace '\.eqIfPresent\([^\)]*getCreateBy\(\)[^\)]*\)\s*',''
    $content = $content -replace '\.eqIfPresent\([^\)]*getUpdateBy\(\)[^\)]*\)\s*',''
    
    # 保存修改
    Set-Content -Path $filePath -Value $content -Encoding UTF8
    Write-Host "  ✅ 已修复"
}

Write-Host "\n所有Mapper文件修复完成！"
