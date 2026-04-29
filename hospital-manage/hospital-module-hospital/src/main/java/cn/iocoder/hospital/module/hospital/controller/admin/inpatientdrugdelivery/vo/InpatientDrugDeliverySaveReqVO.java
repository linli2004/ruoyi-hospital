package cn.iocoder.hospital.module.hospital.controller.admin.inpatientdrugdelivery.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 住院发药新增/修改 Request VO")
@Data
public class InpatientDrugDeliverySaveReqVO extends BaseDO {

    @Schema(description = "发药ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15227")
    private Long deliveryId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25621")
    @NotNull(message = "住院ID不能为空")
    private Long inpatientId;

    @Schema(description = "医嘱ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17760")
    @NotNull(message = "医嘱ID不能为空")
    private Long adviceId;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9577")
    @NotNull(message = "药品ID不能为空")
    private Long drugId;

    @Schema(description = "药品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "药品名称不能为空")
    private String drugName;

    @Schema(description = "药品规格", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "药品规格不能为空")
    private String specification;

    @Schema(description = "发药数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发药数量不能为空")
    private Integer quantity;

    @Schema(description = "剂量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "剂量不能为空")
    private BigDecimal dosage;

    @Schema(description = "剂量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "剂量单位不能为空")
    private String dosageUnit;

    @Schema(description = "用法", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "用法不能为空")
    private String usage;

    @Schema(description = "发药时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发药时间不能为空")
    private LocalDateTime deliveryTime;

    @Schema(description = "发药药师ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27768")
    @NotNull(message = "发药药师ID不能为空")
    private Long pharmacistId;

    @Schema(description = "领药护士ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1861")
    @NotNull(message = "领药护士ID不能为空")
    private Long nurseId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}