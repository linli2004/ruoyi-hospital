package cn.iocoder.hospital.module.hospital.controller.admin.inspectionapply.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 检验申请新增/修改 Request VO")
@Data
public class InspectionApplySaveReqVO extends BaseDO {

    @Schema(description = "申请单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20462")
    private Long applyId;

    @Schema(description = "申请单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "申请单号不能为空")
    private String applyNo;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1298")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "关联ID 门诊/住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12810")
    @NotNull(message = "关联ID 门诊/住院ID不能为空")
    private Long relatedId;

    @Schema(description = "申请类型 0门诊 1住院", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "申请类型 0门诊 1住院不能为空")
    private String applyType;

    @Schema(description = "申请科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27430")
    @NotNull(message = "申请科室ID不能为空")
    private Long deptId;

    @Schema(description = "申请医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7074")
    @NotNull(message = "申请医生ID不能为空")
    private Long doctorId;

    @Schema(description = "申请时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "申请时间不能为空")
    private LocalDateTime applyTime;

    @Schema(description = "检验项目", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "检验项目不能为空")
    private String inspectionItems;

    @Schema(description = "检验总费用", requiredMode = Schema.RequiredMode.REQUIRED, example = "7763")
    @NotNull(message = "检验总费用不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "状态 0待检验 1检验中 2已完成 3取消", example = "1")
    private String status;

    @Schema(description = "检验人员ID", example = "16610")
    private Long inspectionUserId;

    @Schema(description = "检验完成时间")
    private LocalDateTime completeTime;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}