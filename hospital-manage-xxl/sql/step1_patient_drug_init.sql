CREATE DATABASE IF NOT EXISTS hospital_manage DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE hospital_manage;

DROP TABLE IF EXISTS biz_patient;
CREATE TABLE biz_patient (
    `patient_id` BIGINT NOT NULL AUTO_INCREMENT,
    `patient_name` VARCHAR(255),
    `gender` VARCHAR(255),
    `age` INT,
    `id_card` VARCHAR(255),
    `phone` VARCHAR(255),
    `address` VARCHAR(255),
    `allergy_history` TEXT,
    `past_medical_history` TEXT,
    `patient_type` VARCHAR(255),
    `status` VARCHAR(255),
    `remark` TEXT,
    `dept_id` BIGINT,
    `tenant_id` BIGINT,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `creator` VARCHAR(255),
    `updater` VARCHAR(255),
    `deleted` TINYINT DEFAULT 0,
    `create_by` VARCHAR(255),
    `update_by` VARCHAR(255),
    PRIMARY KEY (`patient_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

DROP TABLE IF EXISTS biz_drug;
CREATE TABLE biz_drug (
    `drug_id` BIGINT NOT NULL AUTO_INCREMENT,
    `drug_name` VARCHAR(255),
    `drug_code` VARCHAR(255),
    `specification` VARCHAR(255),
    `manufacturer` VARCHAR(255),
    `unit` VARCHAR(255),
    `price` DOUBLE,
    `stock_quantity` INT,
    `min_stock` INT,
    `category` VARCHAR(255),
    `status` VARCHAR(255),
    `expiry_date` DATETIME,
    `supplier_id` VARCHAR(255),
    `remark` TEXT,
    `tenant_id` BIGINT,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `creator` VARCHAR(255),
    `updater` VARCHAR(255),
    `deleted` TINYINT DEFAULT 0,
    `drug_no` VARCHAR(255),
    `dosage_form` VARCHAR(255),
    `drug_type` VARCHAR(255),
    `unit_price` DECIMAL(14,2),
    `stock` INT,
    `warning_stock` INT,
    `expire_date` DATE,
    `allergy_tips` VARCHAR(255),
    `create_by` VARCHAR(255),
    `update_by` VARCHAR(255),
    PRIMARY KEY (`drug_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
