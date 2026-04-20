-- =============================================
-- Hospital 模块业务表初始化脚本（MySQL）
-- 作者：自动生成
-- 日期：2026-04-19
-- 说明：创建hospital模块所需的22张业务表
-- =============================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 1. 药品信息表 biz_drug
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_drug` (
    `drug_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '药品ID',
    `drug_no` VARCHAR(64) NOT NULL COMMENT '药品编号',
    `drug_name` VARCHAR(128) NOT NULL COMMENT '药品名称',
    `specification` VARCHAR(256) DEFAULT NULL COMMENT '药品规格',
    `manufacturer` VARCHAR(256) DEFAULT NULL COMMENT '生产厂家',
    `dosage_form` VARCHAR(64) DEFAULT NULL COMMENT '剂型',
    `drug_type` VARCHAR(64) DEFAULT NULL COMMENT '药品类别',
    `unit` VARCHAR(32) DEFAULT NULL COMMENT '单位',
    `unit_price` DECIMAL(10,2) DEFAULT NULL COMMENT '单价',
    `stock` INT DEFAULT 0 COMMENT '库存数量',
    `warning_stock` INT DEFAULT 10 COMMENT '库存预警阈值',
    `expire_date` DATE DEFAULT NULL COMMENT '有效期',
    `allergy_tips` VARCHAR(512) DEFAULT NULL COMMENT '过敏提示',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0正常 1下架 2过期',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`drug_id`),
    UNIQUE KEY `uk_drug_no` (`drug_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='药品信息表';

-- ----------------------------
-- 2. 药品入库表 biz_drug_inbound
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_drug_inbound` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `inbound_no` VARCHAR(64) NOT NULL COMMENT '入库单号',
    `drug_id` BIGINT NOT NULL COMMENT '药品ID',
    `quantity` INT NOT NULL COMMENT '入库数量',
    `batch_no` VARCHAR(64) DEFAULT NULL COMMENT '批次号',
    `supplier_id` BIGINT DEFAULT NULL COMMENT '供应商ID',
    `production_date` DATE DEFAULT NULL COMMENT '生产日期',
    `expire_date` DATE DEFAULT NULL COMMENT '有效期至',
    `unit_price` DECIMAL(10,2) DEFAULT NULL COMMENT '单价',
    `total_price` DECIMAL(12,2) DEFAULT NULL COMMENT '总价',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待审核 1已入库 2已驳回',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_inbound_no` (`inbound_no`),
    KEY `idx_drug_id` (`drug_id`),
    KEY `idx_supplier_id` (`supplier_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='药品入库表';

-- ----------------------------
-- 3. 药品出库表 biz_drug_outbound
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_drug_outbound` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `outbound_no` VARCHAR(64) NOT NULL COMMENT '出库单号',
    `drug_id` BIGINT NOT NULL COMMENT '药品ID',
    `quantity` INT NOT NULL COMMENT '出库数量',
    `batch_no` VARCHAR(64) DEFAULT NULL COMMENT '批次号',
    `target_type` VARCHAR(32) DEFAULT NULL COMMENT '目标类型 门诊/住院',
    `target_id` BIGINT DEFAULT NULL COMMENT '目标ID（处方/医嘱）',
    `outbound_date` DATETIME DEFAULT NULL COMMENT '出库时间',
    `receiver` VARCHAR(64) DEFAULT NULL COMMENT '领用人',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待出库 1已出库 2已取消',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_outbound_no` (`outbound_no`),
    KEY `idx_drug_id` (`drug_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='药品出库表';

-- ----------------------------
-- 4. 药品报废表 biz_drug_scrap
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_drug_scrap` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `scrap_no` VARCHAR(64) NOT NULL COMMENT '报废单号',
    `drug_id` BIGINT NOT NULL COMMENT '药品ID',
    `quantity` INT NOT NULL COMMENT '报废数量',
    `batch_no` VARCHAR(64) DEFAULT NULL COMMENT '批次号',
    `scrap_reason` VARCHAR(512) NOT NULL COMMENT '报废原因',
    `scrap_date` DATE DEFAULT NULL COMMENT '报废日期',
    `approver` VARCHAR(64) DEFAULT NULL COMMENT '审批人',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待审批 1已审批 2已驳回',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_scrap_no` (`scrap_no`),
    KEY `idx_drug_id` (`drug_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='药品报废表';

-- ----------------------------
-- 5. 病床管理表 biz_hospital_bed
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_hospital_bed` (
    `bed_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '病床ID',
    `bed_no` VARCHAR(32) NOT NULL COMMENT '床号',
    `ward_no` VARCHAR(32) DEFAULT NULL COMMENT '病房号',
    `department_id` BIGINT DEFAULT NULL COMMENT '科室ID',
    `bed_type` VARCHAR(32) DEFAULT NULL COMMENT '病床类型 普通ICU/VIP等',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0空闲 1占用 2维护中',
    `patient_id` BIGINT DEFAULT NULL COMMENT '当前患者ID',
    `daily_price` DECIMAL(10,2) DEFAULT NULL COMMENT '日费用',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`bed_id`),
    UNIQUE KEY `uk_bed_no` (`bed_no`),
    KEY `idx_department_id` (`department_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='病床管理表';

-- ----------------------------
-- 6. 患者信息表 biz_patient
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_patient` (
    `patient_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '患者ID',
    `patient_name` VARCHAR(64) NOT NULL COMMENT '患者姓名',
    `gender` CHAR(1) DEFAULT '2' COMMENT '性别 0女 1男 2未知',
    `age` INT DEFAULT NULL COMMENT '年龄',
    `id_card` VARCHAR(32) DEFAULT NULL COMMENT '身份证号 加密存储',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号 加密存储',
    `address` VARCHAR(512) DEFAULT NULL COMMENT '家庭住址',
    `allergy_history` VARCHAR(1024) DEFAULT NULL COMMENT '过敏史',
    `past_medical_history` TEXT DEFAULT NULL COMMENT '既往病史',
    `patient_type` CHAR(1) DEFAULT '0' COMMENT '患者类型 0普通 1慢病 2高危',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0正常 1注销',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`patient_id`),
    KEY `idx_phone` (`phone`),
    KEY `idx_id_card` (`id_card`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='患者信息表';

-- ----------------------------
-- 7. 患者随访表 biz_patient_follow
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_patient_follow` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `follow_date` DATE DEFAULT NULL COMMENT '随访日期',
    `follow_type` VARCHAR(32) DEFAULT NULL COMMENT '随访方式 电话/上门/微信等',
    `follow_content` TEXT DEFAULT NULL COMMENT '随访内容',
    `follow_result` VARCHAR(512) DEFAULT NULL COMMENT '随访结果',
    `next_follow_date` DATE DEFAULT NULL COMMENT '下次随访日期',
    `follower` VARCHAR(64) DEFAULT NULL COMMENT '随访人',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    KEY `idx_patient_id` (`patient_id`),
    KEY `idx_follow_date` (`follow_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='患者随访表';

-- ----------------------------
-- 8. 供应商管理表 biz_supplier
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_supplier` (
    `supplier_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '供应商ID',
    `supplier_name` VARCHAR(128) NOT NULL COMMENT '供应商名称',
    `contact_person` VARCHAR(64) DEFAULT NULL COMMENT '联系人',
    `contact_phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `address` VARCHAR(512) DEFAULT NULL COMMENT '地址',
    `license_no` VARCHAR(128) DEFAULT NULL COMMENT '营业执照号',
    `supply_type` VARCHAR(256) DEFAULT NULL COMMENT '供应类型',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0正常 1停用',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`supplier_id`),
    UNIQUE KEY `uk_supplier_name` (`supplier_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='供应商管理表';

-- ----------------------------
-- 9. 住院登记表 biz_inpatient_registration
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_inpatient_registration` (
    `registration_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '登记ID',
    `admission_no` VARCHAR(64) NOT NULL COMMENT '住院号',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `bed_id` BIGINT DEFAULT NULL COMMENT '病床ID',
    `department_id` BIGINT DEFAULT NULL COMMENT '科室ID',
    `attending_doctor` VARCHAR(64) DEFAULT NULL COMMENT '主治医生',
    `diagnosis` VARCHAR(512) DEFAULT NULL COMMENT '诊断',
    `admission_date` DATETIME DEFAULT NULL COMMENT '入院时间',
    `expected_discharge_date` DATE DEFAULT NULL COMMENT '预计出院时间',
    `discharge_date` DATETIME DEFAULT NULL COMMENT '实际出院时间',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0在院 1出院 2转院',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`registration_id`),
    UNIQUE KEY `uk_admission_no` (`admission_no`),
    KEY `idx_patient_id` (`patient_id`),
    KEY `idx_bed_id` (`bed_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='住院登记表';

-- ----------------------------
-- 10. 住院结算表 biz_inpatient_settlement
-- ----------------------------
CREATE TABLE IF NOT EXISTS `biz_inpatient_settlement` (
    `settlement_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '结算ID',
    `settlement_no` VARCHAR(64) NOT NULL COMMENT '结算单号',
    `registration_id` BIGINT NOT NULL COMMENT '住院登记ID',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `total_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '总金额',
    `insurance_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '医保报销',
    `self_pay_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '自费金额',
    `paid_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '已付金额',
    `refund_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '应退金额',
    `settlement_date` DATETIME DEFAULT NULL COMMENT '结算时间',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待结算 1已结算 2已退款',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`settlement_id`),
    UNIQUE KEY `uk_settlement_no` (`settlement_no`),
    KEY `idx_registration_id` (`registration_id`),
    KEY `idx_patient_id` (`patient_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='住院结算表';

-- ----------------------------
-- 11-22. 其他业务表（简化版结构）
-- ----------------------------

-- 住院医嘱表
CREATE TABLE IF NOT EXISTS `biz_inpatient_advice` (
    `advice_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '医嘱ID',
    `registration_id` BIGINT NOT NULL COMMENT '住院登记ID',
    `advice_type` VARCHAR(32) DEFAULT NULL COMMENT '医嘱类型 长期/临时',
    `content` TEXT NOT NULL COMMENT '医嘱内容',
    `doctor_id` BIGINT DEFAULT NULL COMMENT '开嘱医生',
    `start_time` DATETIME DEFAULT NULL COMMENT '开始时间',
    `end_time` DATETIME DEFAULT NULL COMMENT '结束时间',
    `frequency` VARCHAR(64) DEFAULT NULL COMMENT '频次',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待执行 1执行中 2已完成 3已停止',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`advice_id`),
    KEY `idx_registration_id` (`registration_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='住院医嘱表';

-- 病程记录表
CREATE TABLE IF NOT EXISTS `biz_inpatient_course_record` (
    `record_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    `registration_id` BIGINT NOT NULL COMMENT '住院登记ID',
    `record_date` DATE DEFAULT NULL COMMENT '记录日期',
    `chief_complaint` VARCHAR(512) DEFAULT NULL COMMENT '主诉',
    `present_illness` TEXT DEFAULT NULL COMMENT '现病史',
    `physical_examination` TEXT DEFAULT NULL COMMENT '体格检查',
    `treatment_plan` TEXT DEFAULT NULL COMMENT '治疗方案',
    `recorder` VARCHAR(64) DEFAULT NULL COMMENT '记录人',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`record_id`),
    KEY `idx_registration_id` (`registration_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='病程记录表';

-- 住院发药表
CREATE TABLE IF NOT EXISTS `biz_inpatient_drug_delivery` (
    `delivery_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '发药ID',
    `registration_id` BIGINT NOT NULL COMMENT '住院登记ID',
    `advice_id` BIGINT DEFAULT NULL COMMENT '医嘱ID',
    `drug_id` BIGINT NOT NULL COMMENT '药品ID',
    `quantity` INT NOT NULL COMMENT '发药数量',
    `delivery_time` DATETIME DEFAULT NULL COMMENT '发药时间',
    `deliverer` VARCHAR(64) DEFAULT NULL COMMENT '发药人',
    `recipient` VARCHAR(64) DEFAULT NULL COMMENT '领药人',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待发药 1已发药 2已退回',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`delivery_id`),
    KEY `idx_registration_id` (`registration_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='住院发药表';

-- 护理记录表
CREATE TABLE IF NOT EXISTS `biz_inpatient_nursing_record` (
    `nursing_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '护理记录ID',
    `registration_id` BIGINT NOT NULL COMMENT '住院登记ID',
    `nursing_date` DATETIME DEFAULT NULL COMMENT '护理时间',
    `nursing_type` VARCHAR(32) DEFAULT NULL COMMENT '护理类型',
    `nursing_content` TEXT DEFAULT NULL COMMENT '护理内容',
    `vital_signs` VARCHAR(512) DEFAULT NULL COMMENT '生命体征',
    `nurse` VARCHAR(64) DEFAULT NULL COMMENT '护士',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`nursing_id`),
    KEY `idx_registration_id` (`registration_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='护理记录表';

-- 检验申请表
CREATE TABLE IF NOT EXISTS `biz_inspection_apply` (
    `apply_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '申请ID',
    `apply_no` VARCHAR(64) NOT NULL COMMENT '申请单号',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `item_ids` TEXT DEFAULT NULL COMMENT '检验项目IDs',
    `apply_type` VARCHAR(32) DEFAULT NULL COMMENT '申请类型 门诊/住院',
    `doctor` VARCHAR(64) DEFAULT NULL COMMENT '开单医生',
    `apply_time` DATETIME DEFAULT NULL COMMENT '申请时间',
    `sample_time` DATETIME DEFAULT NULL COMMENT '采样时间',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待采样 1已采样 2检测中 3已完成 4已取消',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`apply_id`),
    UNIQUE KEY `uk_apply_no` (`apply_no`),
    KEY `idx_patient_id` (`patient_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='检验申请表';

-- 检验项目表
CREATE TABLE IF NOT EXISTS `biz_inspection_item` (
    `item_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '项目ID',
    `item_code` VARCHAR(64) NOT NULL COMMENT '项目编码',
    `item_name` VARCHAR(128) NOT NULL COMMENT '项目名称',
    `category` VARCHAR(64) DEFAULT NULL COMMENT '分类',
    `unit` VARCHAR(32) DEFAULT NULL COMMENT '单位',
    `reference_range` VARCHAR(256) DEFAULT NULL COMMENT '参考范围',
    `price` DECIMAL(10,2) DEFAULT NULL COMMENT '价格',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0正常 1停用',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`item_id`),
    UNIQUE KEY `uk_item_code` (`item_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='检验项目表';

-- 检验报告表
CREATE TABLE IF NOT EXISTS `biz_inspection_report` (
    `report_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '报告ID',
    `report_no` VARCHAR(64) NOT NULL COMMENT '报告编号',
    `apply_id` BIGINT NOT NULL COMMENT '申请ID',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `result_content` TEXT DEFAULT NULL COMMENT '检验结果',
    `conclusion` VARCHAR(1024) DEFAULT NULL COMMENT '结论',
    `report_doctor` VARCHAR(64) DEFAULT NULL COMMENT '报告医生',
    `audit_doctor` VARCHAR(64) DEFAULT NULL COMMENT '审核医生',
    `report_time` DATETIME DEFAULT NULL COMMENT '报告时间',
    `audit_time` DATETIME DEFAULT NULL COMMENT '审核时间',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待审核 1已审核 2已作废',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`report_id`),
    UNIQUE KEY `uk_report_no` (`report_no`),
    KEY `idx_apply_id` (`apply_id`),
    KEY `idx_patient_id` (`patient_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='检验报告表';

-- 门诊挂号表
CREATE TABLE IF NOT EXISTS `biz_outpatient_registration` (
    `registration_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '挂号ID',
    `registration_no` VARCHAR(64) NOT NULL COMMENT '挂号单号',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `department_id` BIGINT DEFAULT NULL COMMENT '科室ID',
    `doctor_id` BIGINT DEFAULT NULL COMMENT '医生ID',
    `registration_date` DATE DEFAULT NULL COMMENT '挂号日期',
    `period` VARCHAR(16) DEFAULT NULL COMMENT '时段 上午/下午',
    `fee` DECIMAL(10,2) DEFAULT NULL COMMENT '挂号费',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0已挂号 1已就诊 2已取消 3已退号',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`registration_id`),
    UNIQUE KEY `uk_registration_no` (`registration_no`),
    KEY `idx_patient_id` (`patient_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='门诊挂号表';

-- 门诊病历表
CREATE TABLE IF NOT EXISTS `biz_outpatient_medical_record` (
    `record_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '病历ID',
    `registration_id` BIGINT NOT NULL COMMENT '挂号ID',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `chief_complaint` VARCHAR(512) DEFAULT NULL COMMENT '主诉',
    `present_illness` TEXT DEFAULT NULL COMMENT '现病史',
    `past_history` TEXT DEFAULT NULL COMMENT '既往史',
    `physical_exam` TEXT DEFAULT NULL COMMENT '体格检查',
    `diagnosis` VARCHAR(512) DEFAULT NULL COMMENT '诊断',
    `treatment_advice` TEXT DEFAULT NULL COMMENT '治疗建议',
    `doctor` VARCHAR(64) DEFAULT NULL COMMENT '医生',
    `visit_date` DATETIME DEFAULT NULL COMMENT '就诊日期',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`record_id`),
    KEY `idx_registration_id` (`registration_id`),
    KEY `idx_patient_id` (`patient_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='门诊病历表';

-- 门诊处方表
CREATE TABLE IF NOT EXISTS `biz_outpatient_prescription` (
    `prescription_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '处方ID',
    `prescription_no` VARCHAR(64) NOT NULL COMMENT '处方编号',
    `registration_id` BIGINT NOT NULL COMMENT '挂号ID',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `diagnosis` VARCHAR(512) DEFAULT NULL COMMENT '诊断',
    `doctor` VARCHAR(64) DEFAULT NULL COMMENT '开方医生',
    `prescription_date` DATETIME DEFAULT NULL COMMENT '开方日期',
    `total_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '总金额',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待收费 1已收费 2已配药 3已取药 4已退',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`prescription_id`),
    UNIQUE KEY `uk_prescription_no` (`prescription_no`),
    KEY `idx_registration_id` (`registration_id`),
    KEY `idx_patient_id` (`patient_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='门诊处方表';

-- 处方明细表
CREATE TABLE IF NOT EXISTS `biz_outpatient_prescription_item` (
    `item_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '明细ID',
    `prescription_id` BIGINT NOT NULL COMMENT '处方ID',
    `drug_id` BIGINT NOT NULL COMMENT '药品ID',
    `drug_name` VARCHAR(128) DEFAULT NULL COMMENT '药品名称',
    `specification` VARCHAR(256) DEFAULT NULL COMMENT '规格',
    `quantity` INT NOT NULL COMMENT '数量',
    `unit` VARCHAR(32) DEFAULT NULL COMMENT '单位',
    `dosage` VARCHAR(64) DEFAULT NULL COMMENT '用法用量',
    `unit_price` DECIMAL(10,2) DEFAULT NULL COMMENT '单价',
    `amount` DECIMAL(12,2) DEFAULT NULL COMMENT '金额',
    `days` INT DEFAULT NULL COMMENT '天数',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`item_id`),
    KEY `idx_prescription_id` (`prescription_id`),
    KEY `idx_drug_id` (`drug_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='处方明细表';

-- 门诊收费表
CREATE TABLE IF NOT EXISTS `biz_outpatient_charge` (
    `charge_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '收费ID',
    `charge_no` VARCHAR(64) NOT NULL COMMENT '收费单号',
    `registration_id` BIGINT DEFAULT NULL COMMENT '挂号ID',
    `patient_id` BIGINT NOT NULL COMMENT '患者ID',
    `prescription_id` BIGINT DEFAULT NULL COMMENT '处方ID',
    `total_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '总金额',
    `discount_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '优惠金额',
    `actual_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '实收金额',
    `payment_method` VARCHAR(32) DEFAULT NULL COMMENT '支付方式 现金/医保/微信/支付宝',
    `charge_time` DATETIME DEFAULT NULL COMMENT '收费时间',
    `cashier` VARCHAR(64) DEFAULT NULL COMMENT '收费员',
    `status` CHAR(1) DEFAULT '0' COMMENT '状态 0待支付 1已支付 2已退款',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
    `remark` VARCHAR(512) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`charge_id`),
    UNIQUE KEY `uk_charge_no` (`charge_no`),
    KEY `idx_patient_id` (`patient_id`),
    KEY `idx_prescription_id` (`prescription_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='门诊收费表';

SET FOREIGN_KEY_CHECKS = 1;

-- 验证表创建成功
SELECT COUNT(*) AS 'Created Tables Count' FROM information_schema.tables 
WHERE table_schema = DATABASE() AND table_name LIKE 'biz_%';
