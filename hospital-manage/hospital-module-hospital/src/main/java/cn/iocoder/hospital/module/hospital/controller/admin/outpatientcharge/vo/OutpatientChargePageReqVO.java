package cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 门诊收费分页 Request VO")
@Data
public class OutpatientChargePageReqVO extends PageParam {

    @Schema(description = "挂号ID", example = "10886")
    private Long registrationId;

    @Schema(description = "患者ID", example = "23482")
    private Long patientId;

    @Schema(description = "收费单号")
    private String chargeNo;

    @Schema(description = "挂号费")
    private BigDecimal registrationFee;

    @Schema(description = "药品费")
    private BigDecimal drugFee;

    @Schema(description = "检查费")
    private BigDecimal checkFee;

    @Schema(description = "总费用")
    private BigDecimal totalFee;

    @Schema(description = "支付方式 0现金 1微信 2支付宝 3医保", example = "1")
    private String payType;

    @Schema(description = "支付状态 0未支付 1已支付 2已退款", example = "2")
    private String payStatus;

    @Schema(description = "支付时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] payTime;

    @Schema(description = "退款时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] refundTime;

    @Schema(description = "退款原因", example = "不好")
    private String refundReason;

    @Schema(description = "收费人员ID", example = "10726")
    private Long chargeUserId;

    @Schema(description = "发票编号")
    private String invoiceNo;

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