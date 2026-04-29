package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescription.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 门诊处方 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OutpatientPrescriptionRespVO extends BaseDO {

    @Schema(description = "处方ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23977")
    @ExcelProperty("处方ID")
    private Long prescriptionId;

    @Schema(description = "病历ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26557")
    @ExcelProperty("病历ID")
    private Long medicalRecordId;

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28159")
    @ExcelProperty("挂号ID")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10732")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "开方医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "16588")
    @ExcelProperty("开方医生ID")
    private Long doctorId;

    @Schema(description = "处方编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("处方编号")
    private String prescriptionNo;

    @Schema(description = "处方类型 0处方药 1非处方药", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("处方类型 0处方药 1非处方药")
    private String prescriptionType;

    @Schema(description = "开方时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("开方时间")
    private LocalDateTime prescriptionTime;

    @Schema(description = "处方总金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("处方总金额")
    private BigDecimal totalAmount;

    @Schema(description = "状态 0待取药 1已调配 2已取药 3作废", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态 0待取药 1已调配 2已取药 3作废")
    private String status;

    @Schema(description = "审核药师ID", example = "16371")
    @ExcelProperty("审核药师ID")
    private Long checkUserId;

    @Schema(description = "审核时间")
    @ExcelProperty("审核时间")
    private LocalDateTime checkTime;

    @Schema(description = "取药时间")
    @ExcelProperty("取药时间")
    private LocalDateTime takeMedicineTime;

    @Schema(description = "发药药师ID", example = "27000")
    @ExcelProperty("发药药师ID")
    private Long takeMedicineUserId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

}