package cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 住院登记 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InpatientRegistrationRespVO extends BaseDO {

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "936")
    @ExcelProperty("住院ID")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29929")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "住院科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21954")
    @ExcelProperty("住院科室ID")
    private Long deptId;

    @Schema(description = "病床ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4737")
    @ExcelProperty("病床ID")
    private Long bedId;

    @Schema(description = "主治医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26789")
    @ExcelProperty("主治医生ID")
    private Long doctorId;

    @Schema(description = "责任护士ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30071")
    @ExcelProperty("责任护士ID")
    private Long nurseId;

    @Schema(description = "入院时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入院时间")
    private LocalDateTime admissionTime;

    @Schema(description = "入院诊断", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入院诊断")
    private String admissionDiagnosis;

    @Schema(description = "入院类型 0门诊 1急诊 2转诊", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("入院类型 0门诊 1急诊 2转诊")
    private String admissionType;

    @Schema(description = "住院押金", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("住院押金")
    private BigDecimal deposit;

    @Schema(description = "状态 0住院中 1已出院 2转院 3待结算", example = "2")
    @ExcelProperty("状态 0住院中 1已出院 2转院 3待结算")
    private String status;

    @Schema(description = "出院时间")
    @ExcelProperty("出院时间")
    private LocalDateTime dischargeTime;

    @Schema(description = "出院诊断")
    @ExcelProperty("出院诊断")
    private String dischargeDiagnosis;

    @Schema(description = "出院建议")
    @ExcelProperty("出院建议")
    private String dischargeSuggest;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

}