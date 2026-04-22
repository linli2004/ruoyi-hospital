package cn.iocoder.hospital.module.hospital.controller.admin.druginbound.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 药品入库新增/修改 Request VO")
@Data
public class DrugInboundSaveReqVO extends BaseDO {

    @Schema(description = "入库ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13573")
    private Long inboundId;

    @Schema(description = "入库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "入库单号不能为空")
    private String inboundNo;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30735")
    @NotNull(message = "药品ID不能为空")
    private Long drugId;

    @Schema(description = "供应商ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6315")
    @NotNull(message = "供应商ID不能为空")
    private Long supplierId;

    @Schema(description = "入库数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "入库数量不能为空")
    private Integer quantity;

    @Schema(description = "入库单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "30351")
    @NotNull(message = "入库单价不能为空")
    private BigDecimal unitPrice;

    @Schema(description = "入库总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "7702")
    @NotNull(message = "入库总金额不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "入库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "入库时间不能为空")
    private LocalDateTime inboundTime;

    @Schema(description = "药品有效期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "药品有效期不能为空")
    private LocalDate expireDate;

    @Schema(description = "入库人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23551")
    @NotNull(message = "入库人员ID不能为空")
    private Long inboundUserId;

    @Schema(description = "审核人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7034")
    @NotNull(message = "审核人员ID不能为空")
    private Long checkUserId;

    @Schema(description = "审核时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "审核时间不能为空")
    private LocalDateTime checkTime;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}