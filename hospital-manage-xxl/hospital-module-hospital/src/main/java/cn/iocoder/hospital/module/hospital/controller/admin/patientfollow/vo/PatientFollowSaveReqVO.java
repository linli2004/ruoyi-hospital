package cn.iocoder.hospital.module.hospital.controller.admin.patientfollow.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 患者随访新增/修改 Request VO")
@Data
public class PatientFollowSaveReqVO extends BaseDO {

    @Schema(description = "随访ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15868")
    private Long followId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8462")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "随访时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "随访时间不能为空")
    private LocalDateTime followTime;

    @Schema(description = "随访类型 0电话 1上门 2线上", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "随访类型 0电话 1上门 2线上不能为空")
    private String followType;

    @Schema(description = "随访内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "随访内容不能为空")
    private String followContent;

    @Schema(description = "下次随访时间")
    private LocalDateTime nextFollowTime;

    @Schema(description = "随访人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24827")
    @NotNull(message = "随访人员ID不能为空")
    private Long followUserId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}