package cn.iocoder.hospital.module.hospital.controller.admin.druginbound.vo;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 药品入库分页 Request VO")
@Data
public class DrugInboundPageReqVO extends PageParam {

    @Schema(description = "入库单号")
    private String inboundNo;

    @Schema(description = "药品ID", example = "30735")
    private Long drugId;

    @Schema(description = "供应商ID", example = "6315")
    private Long supplierId;

    @Schema(description = "入库数量")
    private Integer quantity;

    @Schema(description = "入库单价", example = "30351")
    private BigDecimal unitPrice;

    @Schema(description = "入库总金额", example = "7702")
    private BigDecimal totalPrice;

    @Schema(description = "入库时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] inboundTime;

    @Schema(description = "药品有效期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDate[] expireDate;

    @Schema(description = "入库人员ID", example = "23551")
    private Long inboundUserId;

    @Schema(description = "审核人员ID", example = "7034")
    private Long checkUserId;

    @Schema(description = "审核时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] checkTime;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}