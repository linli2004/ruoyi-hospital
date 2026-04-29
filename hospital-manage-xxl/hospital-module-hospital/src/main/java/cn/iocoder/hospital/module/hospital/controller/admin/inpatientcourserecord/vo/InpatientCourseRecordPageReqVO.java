package cn.iocoder.hospital.module.hospital.controller.admin.inpatientcourserecord.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 病程记录分页 Request VO")
@Data
public class InpatientCourseRecordPageReqVO extends PageParam {

    @Schema(description = "住院ID", example = "22968")
    private Long inpatientId;

    @Schema(description = "患者ID", example = "4989")
    private Long patientId;

    @Schema(description = "记录医生ID", example = "27688")
    private Long doctorId;

    @Schema(description = "记录时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] recordTime;

    @Schema(description = "病程内容")
    private String courseContent;

    @Schema(description = "体温 ℃")
    private BigDecimal temperature;

    @Schema(description = "血压")
    private String bloodPressure;

    @Schema(description = "心率 次/分")
    private Integer heartRate;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}