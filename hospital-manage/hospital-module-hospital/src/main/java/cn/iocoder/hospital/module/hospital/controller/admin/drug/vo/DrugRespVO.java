package cn.iocoder.hospital.module.hospital.controller.admin.drug.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 药品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DrugRespVO extends BaseDO {

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5710")
    @ExcelProperty("药品ID")
    private Long drugId;

    @Schema(description = "药品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("药品编号")
    private String drugNo;

    @Schema(description = "药品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("药品名称")
    private String drugName;

    @Schema(description = "药品规格", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("药品规格")
    private String specification;

    @Schema(description = "生产厂家", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("生产厂家")
    private String manufacturer;

    @Schema(description = "剂型", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("剂型")
    private String dosageForm;

    @Schema(description = "药品类别", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("药品类别")
    private String drugType;

    @Schema(description = "单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单位")
    private String unit;

    @Schema(description = "单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "10208")
    @ExcelProperty("单价")
    private BigDecimal unitPrice;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存数量")
    private Integer stock;

    @Schema(description = "库存预警阈值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存预警阈值")
    private Integer warningStock;

    @Schema(description = "有效期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("有效期")
    private LocalDate expireDate;

    @Schema(description = "过敏提示")
    @ExcelProperty("过敏提示")
    private String allergyTips;

    @Schema(description = "状态 0正常 1下架 2过期", example = "1")
    @ExcelProperty("状态 0正常 1下架 2过期")
    private String status;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

}