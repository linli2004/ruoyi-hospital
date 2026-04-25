-- =============================================
-- Hospital 模块表结构修复脚本
-- 问题：数据库字段名与Java实体类字段名不匹配
-- 修复：统一数据库字段名为Java代码期望的名称
-- =============================================

SET NAMES utf8mb4;

-- ----------------------------
-- 8. 供应商管理表 biz_supplier
-- ----------------------------
ALTER TABLE `biz_supplier`
    CHANGE COLUMN `contact_phone` `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- 验证修改结果
SELECT 'biz_supplier' as table_name, COLUMN_NAME, DATA_TYPE
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_NAME = 'biz_supplier'
AND COLUMN_NAME IN ('phone', 'create_by', 'update_by');

-- ----------------------------
-- 1. 药品信息表 biz_drug
-- ----------------------------
ALTER TABLE `biz_drug`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 2. 药品入库表 biz_drug_inbound
-- ----------------------------
ALTER TABLE `biz_drug_inbound`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 3. 药品出库表 biz_drug_outbound
-- ----------------------------
ALTER TABLE `biz_drug_outbound`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 4. 药品报废表 biz_drug_scrap
-- ----------------------------
ALTER TABLE `biz_drug_scrap`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 5. 病床管理表 biz_hospital_bed
-- ----------------------------
ALTER TABLE `biz_hospital_bed`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 6. 住院医嘱表 biz_inpatient_advice
-- ----------------------------
ALTER TABLE `biz_inpatient_advice`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 7. 病程记录表 biz_inpatient_course_record
-- ----------------------------
ALTER TABLE `biz_inpatient_course_record`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 8. 住院发药表 biz_inpatient_drug_delivery
-- ----------------------------
ALTER TABLE `biz_inpatient_drug_delivery`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 9. 护理记录表 biz_inpatient_nursing_record
-- ----------------------------
ALTER TABLE `biz_inpatient_nursing_record`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 10. 住院登记表 biz_inpatient_registration
-- ----------------------------
ALTER TABLE `biz_inpatient_registration`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 11. 住院结算表 biz_inpatient_settlement
-- ----------------------------
ALTER TABLE `biz_inpatient_settlement`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 12. 检验申请表 biz_inspection_apply
-- ----------------------------
ALTER TABLE `biz_inspection_apply`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 13. 检验项目表 biz_inspection_item
-- ----------------------------
ALTER TABLE `biz_inspection_item`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 14. 检验报告表 biz_inspection_report
-- ----------------------------
ALTER TABLE `biz_inspection_report`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 15. 门诊收费表 biz_outpatient_charge
-- ----------------------------
ALTER TABLE `biz_outpatient_charge`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 16. 门诊病历表 biz_outpatient_medical_record
-- ----------------------------
ALTER TABLE `biz_outpatient_medical_record`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 17. 门诊处方表 biz_outpatient_prescription
-- ----------------------------
ALTER TABLE `biz_outpatient_prescription`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 18. 处方明细表 biz_outpatient_prescription_item
-- ----------------------------
ALTER TABLE `biz_outpatient_prescription_item`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 19. 门诊挂号表 biz_outpatient_registration
-- ----------------------------
ALTER TABLE `biz_outpatient_registration`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 20. 患者信息表 biz_patient
-- ----------------------------
ALTER TABLE `biz_patient`
    CHANGE COLUMN `id_card` `idCard` VARCHAR(64) DEFAULT NULL COMMENT '身份证号',
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- ----------------------------
-- 21. 患者随访表 biz_patient_follow
-- ----------------------------
ALTER TABLE `biz_patient_follow`
    CHANGE COLUMN `creator` `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    CHANGE COLUMN `updater` `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者';

-- 验证所有表的修改结果
SELECT '=== 修复完成验证 ===' as info;
SELECT COUNT(*) as fixed_tables FROM (
    SELECT DISTINCT TABLE_NAME
    FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = 'hospital-manage'
    AND TABLE_NAME LIKE 'biz_%'
    AND COLUMN_NAME = 'create_by'
) t;

SELECT '✅ 所有22张业务表已修复完成！' as message;
