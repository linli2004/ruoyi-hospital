package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescription.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 门诊处方分页 Request VO")
@Data
public class OutpatientPrescriptionPageReqVO extends PageParam {

    @Schema(description = "病历ID", example = "26557")
    private Long medicalRecordId;

    @Schema(description = "挂号ID", example = "28159")
    private Long registrationId;

    @Schema(description = "患者ID", example = "10732")
    private Long patientId;

    @Schema(description = "开方医生ID", example = "16588")
    private Long doctorId;

    @Schema(description = "处方编号")
    private String prescriptionNo;

    @Schema(description = "处方类型 0处方药 1非处方药", example = "2")
    private String prescriptionType;

    @Schema(description = "开方时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] prescriptionTime;

    @Schema(description = "处方总金额")
    private BigDecimal totalAmount;

    @Schema(description = "状态 0待取药 1已调配 2已取药 3作废", example = "1")
    private String status;

    @Schema(description = "审核药师ID", example = "16371")
    private Long checkUserId;

    @Schema(description = "审核时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] checkTime;

    @Schema(description = "取药时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] takeMedicineTime;

    @Schema(description = "发药药师ID", example = "27000")
    private Long takeMedicineUserId;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}