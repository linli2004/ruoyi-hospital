package cn.iocoder.hospital.module.hospital.controller.admin.inpatientnursingrecord.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 住院护理记录新增/修改 Request VO")
@Data
public class InpatientNursingRecordSaveReqVO extends BaseDO {

    @Schema(description = "护理ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8973")
    private Long nursingId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24607")
    @NotNull(message = "住院ID不能为空")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23572")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "护理人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21210")
    @NotNull(message = "护理人员ID不能为空")
    private Long nurseId;

    @Schema(description = "记录时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "记录时间不能为空")
    private LocalDateTime recordTime;

    @Schema(description = "体温 ℃", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "体温 ℃不能为空")
    private BigDecimal temperature;

    @Schema(description = "血压", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "血压不能为空")
    private String bloodPressure;

    @Schema(description = "心率 次/分", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "心率 次/分不能为空")
    private Integer heartRate;

    @Schema(description = "呼吸频率 次/分", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "呼吸频率 次/分不能为空")
    private Integer respiratoryRate;

    @Schema(description = "护理内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "护理内容不能为空")
    private String nursingContent;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}