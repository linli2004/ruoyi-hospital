package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescription.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 门诊处方新增/修改 Request VO")
@Data
public class OutpatientPrescriptionSaveReqVO extends BaseDO {

    @Schema(description = "处方ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23977")
    private Long prescriptionId;

    @Schema(description = "病历ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26557")
    @NotNull(message = "病历ID不能为空")
    private Long medicalRecordId;

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28159")
    @NotNull(message = "挂号ID不能为空")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10732")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "开方医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "16588")
    @NotNull(message = "开方医生ID不能为空")
    private Long doctorId;

    @Schema(description = "处方编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "处方编号不能为空")
    private String prescriptionNo;

    @Schema(description = "处方类型 0处方药 1非处方药", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "处方类型 0处方药 1非处方药不能为空")
    private String prescriptionType;

    @Schema(description = "开方时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "开方时间不能为空")
    private LocalDateTime prescriptionTime;

    @Schema(description = "处方总金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "处方总金额不能为空")
    private BigDecimal totalAmount;

    @Schema(description = "状态 0待取药 1已调配 2已取药 3作废", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "状态 0待取药 1已调配 2已取药 3作废不能为空")
    private String status;

    @Schema(description = "审核药师ID", example = "16371")
    private Long checkUserId;

    @Schema(description = "审核时间")
    private LocalDateTime checkTime;

    @Schema(description = "取药时间")
    private LocalDateTime takeMedicineTime;

    @Schema(description = "发药药师ID", example = "27000")
    private Long takeMedicineUserId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}