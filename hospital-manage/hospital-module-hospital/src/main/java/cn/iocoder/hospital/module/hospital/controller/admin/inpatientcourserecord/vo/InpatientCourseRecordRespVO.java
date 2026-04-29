package cn.iocoder.hospital.module.hospital.controller.admin.inpatientcourserecord.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 病程记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InpatientCourseRecordRespVO extends BaseDO {

    @Schema(description = "病程ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2881")
    @ExcelProperty("病程ID")
    private Long courseId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22968")
    @ExcelProperty("住院ID")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4989")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "记录医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27688")
    @ExcelProperty("记录医生ID")
    private Long doctorId;

    @Schema(description = "记录时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("记录时间")
    private LocalDateTime recordTime;

    @Schema(description = "病程内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("病程内容")
    private String courseContent;

    @Schema(description = "体温 ℃")
    @ExcelProperty("体温 ℃")
    private BigDecimal temperature;

    @Schema(description = "血压")
    @ExcelProperty("血压")
    private String bloodPressure;

    @Schema(description = "心率 次/分")
    @ExcelProperty("心率 次/分")
    private Integer heartRate;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

}