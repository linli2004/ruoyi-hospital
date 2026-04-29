-- Align existing hospital business tables with the current Java DO field names.
-- This migration is intentionally non-destructive: it renames known legacy
-- columns, adds missing columns, and relaxes legacy required columns that are
-- no longer populated by the generated CRUD forms.

SET NAMES utf8mb4;

ALTER TABLE `biz_patient`
    CHANGE COLUMN `idCard` `id_card` VARCHAR(64) DEFAULT NULL COMMENT 'ID card';

ALTER TABLE `biz_supplier`
    ADD COLUMN `qualification` VARCHAR(256) DEFAULT NULL COMMENT 'qualification' AFTER `address`,
    ADD COLUMN `qualification_expire` DATE DEFAULT NULL COMMENT 'qualification expire date' AFTER `qualification`,
    ADD COLUMN `credit_rating` VARCHAR(32) DEFAULT NULL COMMENT 'credit rating' AFTER `qualification_expire`;

ALTER TABLE `biz_hospital_bed`
    CHANGE COLUMN `department_id` `dept_id` BIGINT DEFAULT NULL COMMENT 'department id',
    CHANGE COLUMN `patient_id` `current_patient_id` BIGINT DEFAULT NULL COMMENT 'current patient id',
    CHANGE COLUMN `daily_price` `bed_price` DECIMAL(10,2) DEFAULT NULL COMMENT 'bed price';

ALTER TABLE `biz_drug_inbound`
    CHANGE COLUMN `id` `inbound_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'inbound id',
    ADD COLUMN `inbound_time` DATETIME DEFAULT NULL COMMENT 'inbound time' AFTER `total_price`,
    ADD COLUMN `inbound_user_id` BIGINT DEFAULT NULL COMMENT 'inbound user id' AFTER `expire_date`,
    ADD COLUMN `check_user_id` BIGINT DEFAULT NULL COMMENT 'check user id' AFTER `inbound_user_id`,
    ADD COLUMN `check_time` DATETIME DEFAULT NULL COMMENT 'check time' AFTER `check_user_id`;

ALTER TABLE `biz_drug_outbound`
    CHANGE COLUMN `id` `outbound_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'outbound id',
    CHANGE COLUMN `target_type` `outbound_type` VARCHAR(32) DEFAULT NULL COMMENT 'outbound type',
    CHANGE COLUMN `target_id` `related_id` BIGINT DEFAULT NULL COMMENT 'related id',
    CHANGE COLUMN `outbound_date` `outbound_time` DATETIME DEFAULT NULL COMMENT 'outbound time',
    ADD COLUMN `unit_price` DECIMAL(10,2) DEFAULT NULL COMMENT 'unit price' AFTER `quantity`,
    ADD COLUMN `total_price` DECIMAL(12,2) DEFAULT NULL COMMENT 'total price' AFTER `unit_price`,
    ADD COLUMN `outbound_user_id` BIGINT DEFAULT NULL COMMENT 'outbound user id' AFTER `outbound_time`,
    ADD COLUMN `receive_user_id` BIGINT DEFAULT NULL COMMENT 'receive user id' AFTER `outbound_user_id`;

ALTER TABLE `biz_drug_scrap`
    CHANGE COLUMN `id` `scrap_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'scrap id',
    CHANGE COLUMN `scrap_date` `scrap_time` DATETIME DEFAULT NULL COMMENT 'scrap time',
    ADD COLUMN `scrap_user_id` BIGINT DEFAULT NULL COMMENT 'scrap user id' AFTER `scrap_time`,
    ADD COLUMN `approve_user_id` BIGINT DEFAULT NULL COMMENT 'approve user id' AFTER `scrap_user_id`,
    ADD COLUMN `approve_time` DATETIME DEFAULT NULL COMMENT 'approve time' AFTER `approve_user_id`;

ALTER TABLE `biz_inpatient_registration`
    CHANGE COLUMN `registration_id` `inpatient_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'inpatient id',
    CHANGE COLUMN `department_id` `dept_id` BIGINT DEFAULT NULL COMMENT 'department id',
    CHANGE COLUMN `admission_date` `admission_time` DATETIME DEFAULT NULL COMMENT 'admission time',
    CHANGE COLUMN `diagnosis` `admission_diagnosis` VARCHAR(512) DEFAULT NULL COMMENT 'admission diagnosis',
    CHANGE COLUMN `discharge_date` `discharge_time` DATETIME DEFAULT NULL COMMENT 'discharge time',
    MODIFY COLUMN `admission_no` VARCHAR(64) DEFAULT NULL COMMENT 'legacy admission no',
    ADD COLUMN `doctor_id` BIGINT DEFAULT NULL COMMENT 'doctor id' AFTER `bed_id`,
    ADD COLUMN `nurse_id` BIGINT DEFAULT NULL COMMENT 'nurse id' AFTER `doctor_id`,
    ADD COLUMN `admission_type` VARCHAR(32) DEFAULT NULL COMMENT 'admission type' AFTER `admission_diagnosis`,
    ADD COLUMN `deposit` DECIMAL(12,2) DEFAULT NULL COMMENT 'deposit' AFTER `admission_type`,
    ADD COLUMN `discharge_diagnosis` VARCHAR(512) DEFAULT NULL COMMENT 'discharge diagnosis' AFTER `discharge_time`,
    ADD COLUMN `discharge_suggest` VARCHAR(512) DEFAULT NULL COMMENT 'discharge suggest' AFTER `discharge_diagnosis`;

ALTER TABLE `biz_inpatient_settlement`
    CHANGE COLUMN `registration_id` `inpatient_id` BIGINT NOT NULL COMMENT 'inpatient id',
    ADD COLUMN `bed_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'bed fee' AFTER `settlement_no`,
    ADD COLUMN `drug_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'drug fee' AFTER `bed_fee`,
    ADD COLUMN `check_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'check fee' AFTER `drug_fee`,
    ADD COLUMN `treatment_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'treatment fee' AFTER `check_fee`,
    ADD COLUMN `nursing_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'nursing fee' AFTER `treatment_fee`,
    ADD COLUMN `other_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'other fee' AFTER `nursing_fee`,
    ADD COLUMN `total_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'total fee' AFTER `other_fee`,
    ADD COLUMN `deposit` DECIMAL(12,2) DEFAULT NULL COMMENT 'deposit' AFTER `total_fee`,
    ADD COLUMN `payable_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'payable fee' AFTER `deposit`,
    ADD COLUMN `paid_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'paid fee' AFTER `payable_fee`,
    ADD COLUMN `refund_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'refund fee' AFTER `paid_fee`,
    ADD COLUMN `pay_type` VARCHAR(32) DEFAULT NULL COMMENT 'pay type' AFTER `refund_fee`,
    ADD COLUMN `settlement_time` DATETIME DEFAULT NULL COMMENT 'settlement time' AFTER `pay_type`,
    ADD COLUMN `settlement_user_id` BIGINT DEFAULT NULL COMMENT 'settlement user id' AFTER `settlement_time`,
    ADD COLUMN `invoice_no` VARCHAR(64) DEFAULT NULL COMMENT 'invoice no' AFTER `settlement_user_id`;

ALTER TABLE `biz_inpatient_advice`
    CHANGE COLUMN `registration_id` `inpatient_id` BIGINT NOT NULL COMMENT 'inpatient id',
    CHANGE COLUMN `content` `advice_content` TEXT NOT NULL COMMENT 'advice content',
    ADD COLUMN `patient_id` BIGINT DEFAULT NULL COMMENT 'patient id' AFTER `inpatient_id`,
    ADD COLUMN `advice_no` VARCHAR(64) DEFAULT NULL COMMENT 'advice no' AFTER `doctor_id`,
    ADD COLUMN `execute_user_id` BIGINT DEFAULT NULL COMMENT 'execute user id' AFTER `status`,
    ADD COLUMN `execute_time` DATETIME DEFAULT NULL COMMENT 'execute time' AFTER `execute_user_id`;

ALTER TABLE `biz_inpatient_course_record`
    CHANGE COLUMN `record_id` `course_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'course id',
    CHANGE COLUMN `registration_id` `inpatient_id` BIGINT NOT NULL COMMENT 'inpatient id',
    CHANGE COLUMN `record_date` `record_time` DATETIME DEFAULT NULL COMMENT 'record time',
    ADD COLUMN `patient_id` BIGINT DEFAULT NULL COMMENT 'patient id' AFTER `inpatient_id`,
    ADD COLUMN `doctor_id` BIGINT DEFAULT NULL COMMENT 'doctor id' AFTER `patient_id`,
    ADD COLUMN `course_content` TEXT DEFAULT NULL COMMENT 'course content' AFTER `record_time`,
    ADD COLUMN `temperature` DECIMAL(5,2) DEFAULT NULL COMMENT 'temperature' AFTER `course_content`,
    ADD COLUMN `blood_pressure` VARCHAR(32) DEFAULT NULL COMMENT 'blood pressure' AFTER `temperature`,
    ADD COLUMN `heart_rate` INT DEFAULT NULL COMMENT 'heart rate' AFTER `blood_pressure`;

ALTER TABLE `biz_inpatient_drug_delivery`
    CHANGE COLUMN `registration_id` `inpatient_id` BIGINT NOT NULL COMMENT 'inpatient id',
    ADD COLUMN `drug_name` VARCHAR(128) DEFAULT NULL COMMENT 'drug name' AFTER `drug_id`,
    ADD COLUMN `specification` VARCHAR(256) DEFAULT NULL COMMENT 'specification' AFTER `drug_name`,
    ADD COLUMN `dosage` DECIMAL(10,2) DEFAULT NULL COMMENT 'dosage' AFTER `quantity`,
    ADD COLUMN `dosage_unit` VARCHAR(32) DEFAULT NULL COMMENT 'dosage unit' AFTER `dosage`,
    ADD COLUMN `usage` VARCHAR(128) DEFAULT NULL COMMENT 'usage' AFTER `dosage_unit`,
    ADD COLUMN `pharmacist_id` BIGINT DEFAULT NULL COMMENT 'pharmacist id' AFTER `delivery_time`,
    ADD COLUMN `nurse_id` BIGINT DEFAULT NULL COMMENT 'nurse id' AFTER `pharmacist_id`;

ALTER TABLE `biz_inpatient_nursing_record`
    CHANGE COLUMN `registration_id` `inpatient_id` BIGINT NOT NULL COMMENT 'inpatient id',
    CHANGE COLUMN `nursing_date` `record_time` DATETIME DEFAULT NULL COMMENT 'record time',
    ADD COLUMN `patient_id` BIGINT DEFAULT NULL COMMENT 'patient id' AFTER `inpatient_id`,
    ADD COLUMN `nurse_id` BIGINT DEFAULT NULL COMMENT 'nurse id' AFTER `patient_id`,
    ADD COLUMN `temperature` DECIMAL(5,2) DEFAULT NULL COMMENT 'temperature' AFTER `record_time`,
    ADD COLUMN `blood_pressure` VARCHAR(32) DEFAULT NULL COMMENT 'blood pressure' AFTER `temperature`,
    ADD COLUMN `heart_rate` INT DEFAULT NULL COMMENT 'heart rate' AFTER `blood_pressure`,
    ADD COLUMN `respiratory_rate` INT DEFAULT NULL COMMENT 'respiratory rate' AFTER `heart_rate`;

ALTER TABLE `biz_inspection_apply`
    CHANGE COLUMN `item_ids` `inspection_items` TEXT DEFAULT NULL COMMENT 'inspection items',
    ADD COLUMN `related_id` BIGINT DEFAULT NULL COMMENT 'related id' AFTER `patient_id`,
    ADD COLUMN `dept_id` BIGINT DEFAULT NULL COMMENT 'department id' AFTER `apply_type`,
    ADD COLUMN `doctor_id` BIGINT DEFAULT NULL COMMENT 'doctor id' AFTER `dept_id`,
    ADD COLUMN `total_price` DECIMAL(12,2) DEFAULT NULL COMMENT 'total price' AFTER `inspection_items`,
    ADD COLUMN `inspection_user_id` BIGINT DEFAULT NULL COMMENT 'inspection user id' AFTER `status`,
    ADD COLUMN `complete_time` DATETIME DEFAULT NULL COMMENT 'complete time' AFTER `inspection_user_id`;

ALTER TABLE `biz_inspection_item`
    CHANGE COLUMN `item_code` `item_no` VARCHAR(64) NOT NULL COMMENT 'item no',
    CHANGE COLUMN `category` `item_type` VARCHAR(64) DEFAULT NULL COMMENT 'item type',
    CHANGE COLUMN `price` `item_price` DECIMAL(10,2) DEFAULT NULL COMMENT 'item price',
    ADD COLUMN `item_desc` VARCHAR(512) DEFAULT NULL COMMENT 'item description' AFTER `item_price`;

ALTER TABLE `biz_inspection_report`
    MODIFY COLUMN `report_no` VARCHAR(64) DEFAULT NULL COMMENT 'legacy report no',
    CHANGE COLUMN `result_content` `inspection_result` TEXT DEFAULT NULL COMMENT 'inspection result',
    CHANGE COLUMN `conclusion` `result_desc` VARCHAR(1024) DEFAULT NULL COMMENT 'result description',
    ADD COLUMN `item_id` BIGINT DEFAULT NULL COMMENT 'item id' AFTER `patient_id`,
    ADD COLUMN `item_name` VARCHAR(128) DEFAULT NULL COMMENT 'item name' AFTER `item_id`,
    ADD COLUMN `reference_range` VARCHAR(256) DEFAULT NULL COMMENT 'reference range' AFTER `inspection_result`,
    ADD COLUMN `check_user_id` BIGINT DEFAULT NULL COMMENT 'check user id' AFTER `report_time`;

ALTER TABLE `biz_outpatient_charge`
    ADD COLUMN `registration_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'registration fee' AFTER `charge_no`,
    ADD COLUMN `drug_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'drug fee' AFTER `registration_fee`,
    ADD COLUMN `check_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'check fee' AFTER `drug_fee`,
    ADD COLUMN `total_fee` DECIMAL(12,2) DEFAULT NULL COMMENT 'total fee' AFTER `check_fee`,
    ADD COLUMN `pay_type` VARCHAR(32) DEFAULT NULL COMMENT 'pay type' AFTER `total_fee`,
    ADD COLUMN `pay_status` VARCHAR(32) DEFAULT NULL COMMENT 'pay status' AFTER `pay_type`,
    ADD COLUMN `pay_time` DATETIME DEFAULT NULL COMMENT 'pay time' AFTER `pay_status`,
    ADD COLUMN `refund_time` DATETIME DEFAULT NULL COMMENT 'refund time' AFTER `pay_time`,
    ADD COLUMN `refund_reason` VARCHAR(512) DEFAULT NULL COMMENT 'refund reason' AFTER `refund_time`,
    ADD COLUMN `charge_user_id` BIGINT DEFAULT NULL COMMENT 'charge user id' AFTER `refund_reason`,
    ADD COLUMN `invoice_no` VARCHAR(64) DEFAULT NULL COMMENT 'invoice no' AFTER `charge_user_id`;

ALTER TABLE `biz_outpatient_medical_record`
    CHANGE COLUMN `record_id` `medical_record_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'medical record id',
    CHANGE COLUMN `chief_complaint` `main_complaint` VARCHAR(512) DEFAULT NULL COMMENT 'main complaint',
    CHANGE COLUMN `past_history` `past_illness` TEXT DEFAULT NULL COMMENT 'past illness',
    CHANGE COLUMN `physical_exam` `physical_examination` TEXT DEFAULT NULL COMMENT 'physical examination',
    CHANGE COLUMN `diagnosis` `diagnosis_result` VARCHAR(512) DEFAULT NULL COMMENT 'diagnosis result',
    CHANGE COLUMN `treatment_advice` `treatment_suggest` TEXT DEFAULT NULL COMMENT 'treatment suggest',
    ADD COLUMN `doctor_id` BIGINT DEFAULT NULL COMMENT 'doctor id' AFTER `patient_id`,
    ADD COLUMN `diagnosis_code` VARCHAR(64) DEFAULT NULL COMMENT 'diagnosis code' AFTER `diagnosis_result`,
    ADD COLUMN `revisit_time` DATETIME DEFAULT NULL COMMENT 'revisit time' AFTER `treatment_suggest`;

ALTER TABLE `biz_outpatient_prescription`
    CHANGE COLUMN `prescription_date` `prescription_time` DATETIME DEFAULT NULL COMMENT 'prescription time',
    ADD COLUMN `medical_record_id` BIGINT DEFAULT NULL COMMENT 'medical record id' AFTER `prescription_id`,
    ADD COLUMN `doctor_id` BIGINT DEFAULT NULL COMMENT 'doctor id' AFTER `patient_id`,
    ADD COLUMN `prescription_type` VARCHAR(32) DEFAULT NULL COMMENT 'prescription type' AFTER `prescription_no`,
    ADD COLUMN `check_user_id` BIGINT DEFAULT NULL COMMENT 'check user id' AFTER `status`,
    ADD COLUMN `check_time` DATETIME DEFAULT NULL COMMENT 'check time' AFTER `check_user_id`,
    ADD COLUMN `take_medicine_time` DATETIME DEFAULT NULL COMMENT 'take medicine time' AFTER `check_time`,
    ADD COLUMN `take_medicine_user_id` BIGINT DEFAULT NULL COMMENT 'take medicine user id' AFTER `take_medicine_time`;

ALTER TABLE `biz_outpatient_prescription_item`
    CHANGE COLUMN `amount` `total_price` DECIMAL(12,2) DEFAULT NULL COMMENT 'total price',
    CHANGE COLUMN `days` `course` INT DEFAULT NULL COMMENT 'course',
    ADD COLUMN `dosage_unit` VARCHAR(32) DEFAULT NULL COMMENT 'dosage unit' AFTER `dosage`,
    ADD COLUMN `usage` VARCHAR(128) DEFAULT NULL COMMENT 'usage' AFTER `dosage_unit`,
    ADD COLUMN `usage_frequency` VARCHAR(64) DEFAULT NULL COMMENT 'usage frequency' AFTER `usage`;

ALTER TABLE `biz_outpatient_registration`
    CHANGE COLUMN `department_id` `dept_id` BIGINT DEFAULT NULL COMMENT 'department id',
    CHANGE COLUMN `period` `registration_time` VARCHAR(16) DEFAULT NULL COMMENT 'registration time',
    CHANGE COLUMN `fee` `registration_fee` DECIMAL(10,2) DEFAULT NULL COMMENT 'registration fee',
    MODIFY COLUMN `registration_no` VARCHAR(64) DEFAULT NULL COMMENT 'legacy registration no',
    ADD COLUMN `registration_type` VARCHAR(32) DEFAULT NULL COMMENT 'registration type' AFTER `doctor_id`,
    ADD COLUMN `serial_number` INT DEFAULT NULL COMMENT 'serial number' AFTER `registration_time`,
    ADD COLUMN `cancel_reason` VARCHAR(512) DEFAULT NULL COMMENT 'cancel reason' AFTER `status`,
    ADD COLUMN `registration_user_id` BIGINT DEFAULT NULL COMMENT 'registration user id' AFTER `cancel_reason`;

ALTER TABLE `biz_patient_follow`
    CHANGE COLUMN `id` `follow_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'follow id',
    CHANGE COLUMN `follow_date` `follow_time` DATETIME DEFAULT NULL COMMENT 'follow time',
    CHANGE COLUMN `next_follow_date` `next_follow_time` DATETIME DEFAULT NULL COMMENT 'next follow time',
    ADD COLUMN `follow_user_id` BIGINT DEFAULT NULL COMMENT 'follow user id' AFTER `next_follow_time`;
