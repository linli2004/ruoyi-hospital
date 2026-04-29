package cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 住院医嘱新增/修改 Request VO")
@Data
public class InpatientAdviceSaveReqVO extends BaseDO {

    @Schema(description = "医嘱ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26667")
    private Long adviceId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1643")
    @NotNull(message = "住院ID不能为空")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26213")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "开嘱医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31722")
    @NotNull(message = "开嘱医生ID不能为空")
    private Long doctorId;

    @Schema(description = "医嘱编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "医嘱编号不能为空")
    private String adviceNo;

    @Schema(description = "医嘱类型 0长期 1临时", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "医嘱类型 0长期 1临时不能为空")
    private String adviceType;

    @Schema(description = "医嘱内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "医嘱内容不能为空")
    private String adviceContent;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "开始时间不能为空")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "状态 0待执行 1执行中 2终止 3作废", example = "1")
    private String status;

    @Schema(description = "执行护士ID", example = "29702")
    private Long executeUserId;

    @Schema(description = "执行时间")
    private LocalDateTime executeTime;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}