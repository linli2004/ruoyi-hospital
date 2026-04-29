package cn.iocoder.hospital.module.hospital.enums;

import cn.iocoder.hospital.framework.common.exception.ErrorCode;

/**
 * 医院模块 错误码枚举
 *
 * 错误码段：1-099-0000 ~ 1-099-9999
 */
public interface ErrorCodeConstants {

    // ========== 患者信息 1-099-0001 ==========
    ErrorCode PATIENT_NOT_EXISTS = new ErrorCode(10990001, "患者不存在");

    // ========== 患者随访 1-099-0011 ==========
    ErrorCode PATIENT_FOLLOW_NOT_EXISTS = new ErrorCode(10990011, "患者随访不存在");

    // ========== 门诊挂号 1-099-0021 ==========
    ErrorCode OUTPATIENT_REGISTRATION_NOT_EXISTS = new ErrorCode(10990021, "门诊挂号不存在");

    // ========== 门诊病历 1-099-0031 ==========
    ErrorCode OUTPATIENT_MEDICAL_RECORD_NOT_EXISTS = new ErrorCode(10990031, "门诊病历不存在");

    // ========== 门诊处方 1-099-0041 ==========
    ErrorCode OUTPATIENT_PRESCRIPTION_NOT_EXISTS = new ErrorCode(10990041, "门诊处方不存在");

    // ========== 处方明细 1-099-0051 ==========
    ErrorCode OUTPATIENT_PRESCRIPTION_ITEM_NOT_EXISTS = new ErrorCode(10990051, "处方明细不存在");

    // ========== 门诊收费 1-099-0061 ==========
    ErrorCode OUTPATIENT_CHARGE_NOT_EXISTS = new ErrorCode(10990061, "门诊收费不存在");

    // ========== 病床 1-099-0071 ==========
    ErrorCode HOSPITAL_BED_NOT_EXISTS = new ErrorCode(10990071, "病床不存在");

    // ========== 住院登记 1-099-0081 ==========
    ErrorCode INPATIENT_REGISTRATION_NOT_EXISTS = new ErrorCode(10990081, "住院登记不存在");

    // ========== 病程记录 1-099-0091 ==========
    ErrorCode INPATIENT_COURSE_RECORD_NOT_EXISTS = new ErrorCode(10990091, "病程记录不存在");

    // ========== 住院医嘱 1-099-0101 ==========
    ErrorCode INPATIENT_ADVICE_NOT_EXISTS = new ErrorCode(10990101, "住院医嘱不存在");

    // ========== 住院护理 1-099-0111 ==========
    ErrorCode INPATIENT_NURSING_RECORD_NOT_EXISTS = new ErrorCode(10990111, "住院护理记录不存在");

    // ========== 住院发药 1-099-0121 ==========
    ErrorCode INPATIENT_DRUG_DELIVERY_NOT_EXISTS = new ErrorCode(10990121, "住院发药记录不存在");

    // ========== 住院结算 1-099-0131 ==========
    ErrorCode INPATIENT_SETTLEMENT_NOT_EXISTS = new ErrorCode(10990131, "住院结算不存在");

    // ========== 药品信息 1-099-0141 ==========
    ErrorCode DRUG_NOT_EXISTS = new ErrorCode(10990141, "药品不存在");

    // ========== 供应商 1-099-0151 ==========
    ErrorCode SUPPLIER_NOT_EXISTS = new ErrorCode(10990151, "供应商不存在");

    // ========== 药品入库 1-099-0161 ==========
    ErrorCode DRUG_INBOUND_NOT_EXISTS = new ErrorCode(10990161, "药品入库不存在");

    // ========== 药品出库 1-099-0171 ==========
    ErrorCode DRUG_OUTBOUND_NOT_EXISTS = new ErrorCode(10990171, "药品出库不存在");

    // ========== 药品报废 1-099-0181 ==========
    ErrorCode DRUG_SCRAP_NOT_EXISTS = new ErrorCode(10990181, "药品报废不存在");

    // ========== 检验项目 1-099-0191 ==========
    ErrorCode INSPECTION_ITEM_NOT_EXISTS = new ErrorCode(10990191, "检验项目不存在");

    // ========== 检验申请 1-099-0201 ==========
    ErrorCode INSPECTION_APPLY_NOT_EXISTS = new ErrorCode(10990201, "检验申请不存在");

    // ========== 检验报告 1-099-0211 ==========
    ErrorCode INSPECTION_REPORT_NOT_EXISTS = new ErrorCode(10990211, "检验报告不存在");

}