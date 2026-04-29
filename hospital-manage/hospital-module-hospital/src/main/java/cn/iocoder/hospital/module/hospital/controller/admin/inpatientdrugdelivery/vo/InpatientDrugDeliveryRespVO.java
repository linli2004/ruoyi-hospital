package cn.iocoder.hospital.module.hospital.controller.admin.inpatientdrugdelivery.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 住院发药 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InpatientDrugDeliveryRespVO extends BaseDO {

    @Schema(description = "发药ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15227")
    @ExcelProperty("发药ID")
    private Long deliveryId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25621")
    @ExcelProperty("住院ID")
    private Long inpatientId;

    @Schema(description = "医嘱ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17760")
    @ExcelProperty("医嘱ID")
    private Long adviceId;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9577")
    @ExcelProperty("药品ID")
    private Long drugId;

    @Schema(description = "药品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("药品名称")
    private String drugName;

    @Schema(description = "药品规格", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("药品规格")
    private String specification;

    @Schema(description = "发药数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("发药数量")
    private Integer quantity;

    @Schema(description = "剂量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("剂量")
    private BigDecimal dosage;

    @Schema(description = "剂量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("剂量单位")
    private String dosageUnit;

    @Schema(description = "用法", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("用法")
    private String usage;

    @Schema(description = "发药时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("发药时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "发药药师ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27768")
    @ExcelProperty("发药药师ID")
    private Long pharmacistId;

    @Schema(description = "领药护士ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1861")
    @ExcelProperty("领药护士ID")
    private Long nurseId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

}