package cn.iocoder.hospital.module.hospital.controller.admin.inpatientnursingrecord.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 住院护理记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InpatientNursingRecordRespVO extends BaseDO {

    @Schema(description = "护理ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8973")
    @ExcelProperty("护理ID")
    private Long nursingId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24607")
    @ExcelProperty("住院ID")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23572")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "护理人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21210")
    @ExcelProperty("护理人员ID")
    private Long nurseId;

    @Schema(description = "记录时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("记录时间")
    private LocalDateTime recordTime;

    @Schema(description = "体温 ℃", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("体温 ℃")
    private BigDecimal temperature;

    @Schema(description = "血压", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("血压")
    private String bloodPressure;

    @Schema(description = "心率 次/分", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("心率 次/分")
    private Integer heartRate;

    @Schema(description = "呼吸频率 次/分", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("呼吸频率 次/分")
    private Integer respiratoryRate;

    @Schema(description = "护理内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("护理内容")
    private String nursingContent;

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