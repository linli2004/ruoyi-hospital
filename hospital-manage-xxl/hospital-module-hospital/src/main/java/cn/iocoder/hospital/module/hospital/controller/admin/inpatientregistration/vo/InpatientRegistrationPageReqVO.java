package cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 住院登记分页 Request VO")
@Data
public class InpatientRegistrationPageReqVO extends PageParam {

    @Schema(description = "患者ID", example = "29929")
    private Long patientId;

    @Schema(description = "住院科室ID", example = "21954")
    private Long deptId;

    @Schema(description = "病床ID", example = "4737")
    private Long bedId;

    @Schema(description = "主治医生ID", example = "26789")
    private Long doctorId;

    @Schema(description = "责任护士ID", example = "30071")
    private Long nurseId;

    @Schema(description = "入院时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] admissionTime;

    @Schema(description = "入院诊断")
    private String admissionDiagnosis;

    @Schema(description = "入院类型 0门诊 1急诊 2转诊", example = "1")
    private String admissionType;

    @Schema(description = "住院押金")
    private BigDecimal deposit;

    @Schema(description = "状态 0住院中 1已出院 2转院 3待结算", example = "2")
    private String status;

    @Schema(description = "出院时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] dischargeTime;

    @Schema(description = "出院诊断")
    private String dischargeDiagnosis;

    @Schema(description = "出院建议")
    private String dischargeSuggest;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}