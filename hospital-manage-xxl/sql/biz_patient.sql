CREATE DATABASE IF NOT EXISTS hospital_manage DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE hospital_manage;

DROP TABLE IF EXISTS biz_patient;
CREATE TABLE biz_patient (
    patient_id BIGINT NOT NULL AUTO_INCREMENT COMMENT '患者ID',
    patient_name VARCHAR(64) NOT NULL COMMENT '患者姓名',
    gender VARCHAR(8) COMMENT '性别 0女 1男 2未知',
    age INT COMMENT '年龄',
    id_card VARCHAR(18) COMMENT '身份证号',
    phone VARCHAR(20) COMMENT '手机号',
    address VARCHAR(256) COMMENT '家庭地址',
    allergy_history VARCHAR(1024) COMMENT '过敏史',
    past_medical_history VARCHAR(1024) COMMENT '既往病史',
    patient_type VARCHAR(8) COMMENT '患者类型 0门诊 1住院 2急诊',
    status VARCHAR(8) COMMENT '状态 0正常 1停用',
    remark VARCHAR(512) COMMENT '备注',
    dept_id BIGINT COMMENT '部门ID',
    tenant_id BIGINT COMMENT '租户ID',
    creator VARCHAR(64) COMMENT '创建者',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updater VARCHAR(64) COMMENT '更新者',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除 0未删除 1已删除',
    PRIMARY KEY (patient_id),
    INDEX idx_patient_type (patient_type),
    INDEX idx_phone (phone),
    INDEX idx_id_card (id_card),
    INDEX idx_tenant_id (tenant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='患者表';
