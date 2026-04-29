package cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 门诊挂号新增/修改 Request VO")
@Data
public class OutpatientRegistrationSaveReqVO extends BaseDO {

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12540")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1570")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31335")
    @NotNull(message = "科室ID不能为空")
    private Long deptId;

    @Schema(description = "医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10420")
    @NotNull(message = "医生ID不能为空")
    private Long doctorId;

    @Schema(description = "挂号类型 0普通 1专家 2急诊", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "挂号类型 0普通 1专家 2急诊不能为空")
    private String registrationType;

    @Schema(description = "挂号费", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "挂号费不能为空")
    private BigDecimal registrationFee;

    @Schema(description = "挂号日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "挂号日期不能为空")
    private LocalDate registrationDate;

    @Schema(description = "挂号时段", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "挂号时段不能为空")
    private String registrationTime;

    @Schema(description = "就诊序号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "就诊序号不能为空")
    private Integer serialNumber;

    @Schema(description = "状态 0待接诊 1接诊中 2已接诊 3取消", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "状态 0待接诊 1接诊中 2已接诊 3取消不能为空")
    private String status;

    @Schema(description = "取消原因", example = "不香")
    private String cancelReason;

    @Schema(description = "挂号人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17162")
    @NotNull(message = "挂号人员ID不能为空")
    private Long registrationUserId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}