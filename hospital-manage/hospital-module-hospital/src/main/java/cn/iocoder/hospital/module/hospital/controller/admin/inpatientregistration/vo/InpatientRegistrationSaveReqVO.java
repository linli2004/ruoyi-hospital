package cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 住院登记新增/修改 Request VO")
@Data
public class InpatientRegistrationSaveReqVO extends BaseDO {

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "936")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29929")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "住院科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21954")
    @NotNull(message = "住院科室ID不能为空")
    private Long deptId;

    @Schema(description = "病床ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4737")
    @NotNull(message = "病床ID不能为空")
    private Long bedId;

    @Schema(description = "主治医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26789")
    @NotNull(message = "主治医生ID不能为空")
    private Long doctorId;

    @Schema(description = "责任护士ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30071")
    @NotNull(message = "责任护士ID不能为空")
    private Long nurseId;

    @Schema(description = "入院时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "入院时间不能为空")
    private LocalDateTime admissionTime;

    @Schema(description = "入院诊断", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "入院诊断不能为空")
    private String admissionDiagnosis;

    @Schema(description = "入院类型 0门诊 1急诊 2转诊", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "入院类型 0门诊 1急诊 2转诊不能为空")
    private String admissionType;

    @Schema(description = "住院押金", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "住院押金不能为空")
    private BigDecimal deposit;

    @Schema(description = "状态 0住院中 1已出院 2转院 3待结算", example = "2")
    private String status;

    @Schema(description = "出院时间")
    private LocalDateTime dischargeTime;

    @Schema(description = "出院诊断")
    private String dischargeDiagnosis;

    @Schema(description = "出院建议")
    private String dischargeSuggest;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}