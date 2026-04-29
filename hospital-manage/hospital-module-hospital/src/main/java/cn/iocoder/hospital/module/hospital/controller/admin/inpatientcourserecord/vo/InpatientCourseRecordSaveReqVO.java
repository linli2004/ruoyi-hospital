package cn.iocoder.hospital.module.hospital.controller.admin.inpatientcourserecord.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 病程记录新增/修改 Request VO")
@Data
public class InpatientCourseRecordSaveReqVO extends BaseDO {

    @Schema(description = "病程ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2881")
    private Long courseId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22968")
    @NotNull(message = "住院ID不能为空")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4989")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "记录医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27688")
    @NotNull(message = "记录医生ID不能为空")
    private Long doctorId;

    @Schema(description = "记录时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "记录时间不能为空")
    private LocalDateTime recordTime;

    @Schema(description = "病程内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "病程内容不能为空")
    private String courseContent;

    @Schema(description = "体温 ℃")
    private BigDecimal temperature;

    @Schema(description = "血压")
    private String bloodPressure;

    @Schema(description = "心率 次/分")
    private Integer heartRate;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}