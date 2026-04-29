package cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 药品出库 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DrugOutboundRespVO extends BaseDO {

    @Schema(description = "出库ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4644")
    @ExcelProperty("出库ID")
    private Long outboundId;

    @Schema(description = "出库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出库单号")
    private String outboundNo;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22859")
    @ExcelProperty("药品ID")
    private Long drugId;

    @Schema(description = "出库类型 0门诊 1住院 2报废 3调拨", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("出库类型 0门诊 1住院 2报废 3调拨")
    private String outboundType;

    @Schema(description = "关联ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6097")
    @ExcelProperty("关联ID")
    private Long relatedId;

    @Schema(description = "出库数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出库数量")
    private Integer quantity;

    @Schema(description = "出库单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "7046")
    @ExcelProperty("出库单价")
    private BigDecimal unitPrice;

    @Schema(description = "出库总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "30600")
    @ExcelProperty("出库总金额")
    private BigDecimal totalPrice;

    @Schema(description = "出库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出库时间")
    private LocalDateTime outboundTime;

    @Schema(description = "出库人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28634")
    @ExcelProperty("出库人员ID")
    private Long outboundUserId;

    @Schema(description = "接收人员ID", example = "2445")
    @ExcelProperty("接收人员ID")
    private Long receiveUserId;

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