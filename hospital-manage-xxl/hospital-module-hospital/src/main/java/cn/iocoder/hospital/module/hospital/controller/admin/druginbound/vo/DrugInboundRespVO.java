package cn.iocoder.hospital.module.hospital.controller.admin.druginbound.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 药品入库 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DrugInboundRespVO extends BaseDO {

    @Schema(description = "入库ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13573")
    @ExcelProperty("入库ID")
    private Long inboundId;

    @Schema(description = "入库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入库单号")
    private String inboundNo;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30735")
    @ExcelProperty("药品ID")
    private Long drugId;

    @Schema(description = "供应商ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6315")
    @ExcelProperty("供应商ID")
    private Long supplierId;

    @Schema(description = "入库数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入库数量")
    private Integer quantity;

    @Schema(description = "入库单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "30351")
    @ExcelProperty("入库单价")
    private BigDecimal unitPrice;

    @Schema(description = "入库总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "7702")
    @ExcelProperty("入库总金额")
    private BigDecimal totalPrice;

    @Schema(description = "入库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入库时间")
    private LocalDateTime inboundTime;

    @Schema(description = "药品有效期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("药品有效期")
    private LocalDate expireDate;

    @Schema(description = "入库人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23551")
    @ExcelProperty("入库人员ID")
    private Long inboundUserId;

    @Schema(description = "审核人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7034")
    @ExcelProperty("审核人员ID")
    private Long checkUserId;

    @Schema(description = "审核时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("审核时间")
    private LocalDateTime checkTime;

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