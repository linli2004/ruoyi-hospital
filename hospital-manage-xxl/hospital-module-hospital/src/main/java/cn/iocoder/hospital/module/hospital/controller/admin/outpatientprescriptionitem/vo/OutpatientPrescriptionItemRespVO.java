package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 处方明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OutpatientPrescriptionItemRespVO extends BaseDO {

    @Schema(description = "处方明细ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30399")
    @ExcelProperty("处方明细ID")
    private Long itemId;

    @Schema(description = "处方ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7475")
    @ExcelProperty("处方ID")
    private Long prescriptionId;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30854")
    @ExcelProperty("药品ID")
    private Long drugId;

    @Schema(description = "药品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("药品名称")
    private String drugName;

    @Schema(description = "药品规格", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("药品规格")
    private String specification;

    @Schema(description = "剂量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("剂量")
    private BigDecimal dosage;

    @Schema(description = "剂量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("剂量单位")
    private String dosageUnit;

    @Schema(description = "用法", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("用法")
    private String usage;

    @Schema(description = "用药频率", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("用药频率")
    private String usageFrequency;

    @Schema(description = "疗程 天")
    @ExcelProperty("疗程 天")
    private Integer course;

    @Schema(description = "药品数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("药品数量")
    private Integer quantity;

    @Schema(description = "药品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "15946")
    @ExcelProperty("药品单价")
    private BigDecimal unitPrice;

    @Schema(description = "明细总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "29216")
    @ExcelProperty("明细总金额")
    private BigDecimal totalPrice;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

}