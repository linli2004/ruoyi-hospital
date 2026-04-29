package cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 药品出库新增/修改 Request VO")
@Data
public class DrugOutboundSaveReqVO extends BaseDO {

    @Schema(description = "出库ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4644")
    private Long outboundId;

    @Schema(description = "出库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "出库单号不能为空")
    private String outboundNo;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22859")
    @NotNull(message = "药品ID不能为空")
    private Long drugId;

    @Schema(description = "出库类型 0门诊 1住院 2报废 3调拨", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "出库类型 0门诊 1住院 2报废 3调拨不能为空")
    private String outboundType;

    @Schema(description = "关联ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6097")
    @NotNull(message = "关联ID不能为空")
    private Long relatedId;

    @Schema(description = "出库数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "出库数量不能为空")
    private Integer quantity;

    @Schema(description = "出库单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "7046")
    @NotNull(message = "出库单价不能为空")
    private BigDecimal unitPrice;

    @Schema(description = "出库总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "30600")
    @NotNull(message = "出库总金额不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "出库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "出库时间不能为空")
    private LocalDateTime outboundTime;

    @Schema(description = "出库人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28634")
    @NotNull(message = "出库人员ID不能为空")
    private Long outboundUserId;

    @Schema(description = "接收人员ID", example = "2445")
    private Long receiveUserId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}