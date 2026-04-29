package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 处方明细新增/修改 Request VO")
@Data
public class OutpatientPrescriptionItemSaveReqVO extends BaseDO {

    @Schema(description = "处方明细ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30399")
    private Long itemId;

    @Schema(description = "处方ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7475")
    @NotNull(message = "处方ID不能为空")
    private Long prescriptionId;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30854")
    @NotNull(message = "药品ID不能为空")
    private Long drugId;

    @Schema(description = "药品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "药品名称不能为空")
    private String drugName;

    @Schema(description = "药品规格", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "药品规格不能为空")
    private String specification;

    @Schema(description = "剂量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "剂量不能为空")
    private BigDecimal dosage;

    @Schema(description = "剂量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "剂量单位不能为空")
    private String dosageUnit;

    @Schema(description = "用法", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "用法不能为空")
    private String usage;

    @Schema(description = "用药频率", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "用药频率不能为空")
    private String usageFrequency;

    @Schema(description = "疗程 天")
    private Integer course;

    @Schema(description = "药品数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "药品数量不能为空")
    private Integer quantity;

    @Schema(description = "药品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "15946")
    @NotNull(message = "药品单价不能为空")
    private BigDecimal unitPrice;

    @Schema(description = "明细总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "29216")
    @NotNull(message = "明细总金额不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}