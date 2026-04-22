package cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 药品出库分页 Request VO")
@Data
public class DrugOutboundPageReqVO extends PageParam {

    @Schema(description = "出库单号")
    private String outboundNo;

    @Schema(description = "药品ID", example = "22859")
    private Long drugId;

    @Schema(description = "出库类型 0门诊 1住院 2报废 3调拨", example = "1")
    private String outboundType;

    @Schema(description = "关联ID", example = "6097")
    private Long relatedId;

    @Schema(description = "出库数量")
    private Integer quantity;

    @Schema(description = "出库单价", example = "7046")
    private BigDecimal unitPrice;

    @Schema(description = "出库总金额", example = "30600")
    private BigDecimal totalPrice;

    @Schema(description = "出库时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] outboundTime;

    @Schema(description = "出库人员ID", example = "28634")
    private Long outboundUserId;

    @Schema(description = "接收人员ID", example = "2445")
    private Long receiveUserId;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}