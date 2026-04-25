-- =============================================
-- Hospital 模块按钮权限修复脚本
-- 问题：所有按钮权限的 parent_id 指向不存在的菜单
-- 修复：将 parent_id 修正为正确的业务模块菜单 ID
-- =============================================

-- 先查看当前状态
SELECT '=== 修复前的错误 parent_id ===' as info;
SELECT sm.id, sm.permission, sm.parent_id,
       (SELECT name FROM system_menu WHERE id = sm.parent_id) as parent_name_should_be
FROM system_menu sm
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:%'
  AND sm.deleted = 0
LIMIT 10;

-- 开始修复：更新每个模块的按钮权限 parent_id

-- 1. 药品信息 (drug) - 菜单ID: 5987
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/drug/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:drug:%'
  AND sm.deleted = 0;

-- 2. 药品入库 (drug-inbound) - 菜单ID: 5997
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/druginbound/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:drug-inbound:%'
  AND sm.deleted = 0;

-- 3. 药品出库 (drug-outbound) - 菜单ID: 6007
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/drugoutbound/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:drug-outbound:%'
  AND sm.deleted = 0;

-- 4. 药品报废 (drug-scrap) - 菜单ID: 6017
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/drugscrap/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:drug-scrap:%'
  AND sm.deleted = 0;

-- 5. 病床管理 (bed) - 菜单ID: 6027
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/hospitalbed/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:bed:%'
  AND sm.deleted = 0;

-- 6. 住院医嘱 (inpatient-advice) - 菜单ID: 6037
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inpatientadvice/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inpatient-advice:%'
  AND sm.deleted = 0;

-- 7. 病程记录 (inpatient-course-record) - 菜单ID: 6047
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inpatientcourserecord/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inpatient-course-record:%'
  AND sm.deleted = 0;

-- 8. 住院发药 (inpatient-drug-delivery) - 菜单ID: 6057
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inpatientdrugdelivery/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inpatient-drug-delivery:%'
  AND sm.deleted = 0;

-- 9. 护理记录 (inpatient-nursing-record) - 菜单ID: 6067
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inpatientnursingrecord/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inpatient-nursing-record:%'
  AND sm.deleted = 0;

-- 10. 住院登记 (inpatient-registration) - 菜单ID: 6077
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inpatientregistration/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inpatient-registration:%'
  AND sm.deleted = 0;

-- 11. 住院结算 (inpatient-settlement) - 菜单ID: 6087
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inpatientsettlement/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inpatient-settlement:%'
  AND sm.deleted = 0;

-- 12. 检验申请 (inspection-apply) - 菜单ID: 6097
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inspectionapply/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inspection-apply:%'
  AND sm.deleted = 0;

-- 13. 检验项目 (inspection-item) - 菜单ID: 6107
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inspectionitem/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inspection-item:%'
  AND sm.deleted = 0;

-- 14. 检验报告 (inspection-report) - 菜单ID: 6117
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/inspectionreport/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:inspection-report:%'
  AND sm.deleted = 0;

-- 15. 门诊收费 (outpatient-charge) - 菜单ID: 6127
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/outpatientcharge/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:outpatient-charge:%'
  AND sm.deleted = 0;

-- 16. 门诊病历 (outpatient-medical-record) - 菜单ID: 6137
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/outpatientmedicalrecord/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:outpatient-medical-record:%'
  AND sm.deleted = 0;

-- 17. 门诊处方 (outpatient-prescription) - 菜单ID: 6147
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescription/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:outpatient-prescription:%'
  AND sm.deleted = 0;

-- 18. 处方明细 (outpatient-prescription-item) - 菜单ID: 6157
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescriptionitem/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:outpatient-prescription-item:%'
  AND sm.deleted = 0;

-- 19. 门诊挂号 (outpatient-registration) - 菜单ID: 6167
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/outpatientregistration/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:outpatient-registration:%'
  AND sm.deleted = 0;

-- 20. 患者信息 (patient) - 菜单ID: 6177
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/patient/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:patient:%'
  AND sm.deleted = 0;

-- 21. 患者随访 (patient-follow) - 菜单ID: 6187
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/patientfollow/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:patient-follow:%'
  AND sm.deleted = 0;

-- 22. 供应商管理 (supplier) - 菜单ID: 6197
UPDATE system_menu sm
INNER JOIN (
    SELECT id FROM system_menu WHERE component = 'hospital/supplier/index' AND deleted = 0 LIMIT 1
) parent_menu ON 1=1
SET sm.parent_id = parent_menu.id
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:supplier:%'
  AND sm.deleted = 0;

-- 验证修复结果
SELECT '=== 修复后的正确 parent_id ===' as info;
SELECT sm.id, sm.permission, sm.parent_id,
       (SELECT name FROM system_menu WHERE id = sm.parent_id) as parent_name
FROM system_menu sm
WHERE sm.type = 3
  AND sm.permission LIKE 'hospital:patient:%'
  AND sm.deleted = 0;

SELECT '✅ 修复完成！请清除浏览器缓存并重新登录！' as message;
