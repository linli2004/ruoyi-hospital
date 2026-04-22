package cn.iocoder.hospital.module.hospital.controller.admin.inpatientsettlement.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 住院结算分页 Request VO")
@Data
public class InpatientSettlementPageReqVO extends PageParam {

    @Schema(description = "住院ID", example = "26838")
    private Long inpatientId;

    @Schema(description = "患者ID", example = "20152")
    private Long patientId;

    @Schema(description = "结算单号")
    private String settlementNo;

    @Schema(description = "床位费")
    private BigDecimal bedFee;

    @Schema(description = "药品费")
    private BigDecimal drugFee;

    @Schema(description = "检查费")
    private BigDecimal checkFee;

    @Schema(description = "诊疗费")
    private BigDecimal treatmentFee;

    @Schema(description = "护理费")
    private BigDecimal nursingFee;

    @Schema(description = "其他费用")
    private BigDecimal otherFee;

    @Schema(description = "总费用")
    private BigDecimal totalFee;

    @Schema(description = "已交押金")
    private BigDecimal deposit;

    @Schema(description = "应付费用")
    private BigDecimal payableFee;

    @Schema(description = "实付费用")
    private BigDecimal paidFee;

    @Schema(description = "退款金额")
    private BigDecimal refundFee;

    @Schema(description = "支付方式 0现金 1微信 2支付宝 3医保", example = "2")
    private String payType;

    @Schema(description = "结算时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] settlementTime;

    @Schema(description = "结算人员ID", example = "20348")
    private Long settlementUserId;

    @Schema(description = "发票编号")
    private String invoiceNo;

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