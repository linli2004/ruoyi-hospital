-- =============================================
-- 修复脚本：为所有业务表添加缺失的 creator/updater 列
-- 问题：BaseDO使用creator/updater做自动填充，但表结构中没有这两列
-- 解决：在所有biz_表中添加creator和updater列
-- =============================================

SET NAMES utf8mb4;

-- 为所有hospital模块的业务表添加 creator 和 updater 列
-- 这些列是 BaseDO 的自动填充字段所必需的

ALTER TABLE `biz_supplier`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_drug`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_drug_inbound`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_drug_outbound`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_drug_scrap`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_hospital_bed`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inpatient_advice`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inpatient_course_record`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inpatient_drug_delivery`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inpatient_nursing_record`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inpatient_registration`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inpatient_settlement`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inspection_apply`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inspection_item`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_inspection_report`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_outpatient_charge`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_outpatient_medical_record`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_outpatient_prescription`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_outpatient_prescription_item`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_outpatient_registration`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_patient`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

ALTER TABLE `biz_patient_follow`
    ADD COLUMN `creator` VARCHAR(64) DEFAULT '' COMMENT '创建人' AFTER `update_by`,
    ADD COLUMN `updater` VARCHAR(64) DEFAULT '' COMMENT '更新人' AFTER `creator`;

-- 验证修复结果
SELECT COUNT(*) as tables_fixed
FROM (
    SELECT DISTINCT TABLE_NAME
    FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = 'hospital-manage'
    AND TABLE_NAME LIKE 'biz_%'
    AND COLUMN_NAME = 'creator'
) t;

SELECT '✅ 所有22张业务表已添加 creator/updater 列！现在可以正常插入数据了。' as message;
