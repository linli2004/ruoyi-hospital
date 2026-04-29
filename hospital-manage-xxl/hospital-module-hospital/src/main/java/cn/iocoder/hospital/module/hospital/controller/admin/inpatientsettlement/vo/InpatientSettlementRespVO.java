package cn.iocoder.hospital.module.hospital.controller.admin.inpatientsettlement.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 住院结算 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InpatientSettlementRespVO extends BaseDO {

    @Schema(description = "结算ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25164")
    @ExcelProperty("结算ID")
    private Long settlementId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26838")
    @ExcelProperty("住院ID")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20152")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "结算单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("结算单号")
    private String settlementNo;

    @Schema(description = "床位费")
    @ExcelProperty("床位费")
    private BigDecimal bedFee;

    @Schema(description = "药品费")
    @ExcelProperty("药品费")
    private BigDecimal drugFee;

    @Schema(description = "检查费")
    @ExcelProperty("检查费")
    private BigDecimal checkFee;

    @Schema(description = "诊疗费")
    @ExcelProperty("诊疗费")
    private BigDecimal treatmentFee;

    @Schema(description = "护理费")
    @ExcelProperty("护理费")
    private BigDecimal nursingFee;

    @Schema(description = "其他费用")
    @ExcelProperty("其他费用")
    private BigDecimal otherFee;

    @Schema(description = "总费用")
    @ExcelProperty("总费用")
    private BigDecimal totalFee;

    @Schema(description = "已交押金")
    @ExcelProperty("已交押金")
    private BigDecimal deposit;

    @Schema(description = "应付费用")
    @ExcelProperty("应付费用")
    private BigDecimal payableFee;

    @Schema(description = "实付费用")
    @ExcelProperty("实付费用")
    private BigDecimal paidFee;

    @Schema(description = "退款金额")
    @ExcelProperty("退款金额")
    private BigDecimal refundFee;

    @Schema(description = "支付方式 0现金 1微信 2支付宝 3医保", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("支付方式 0现金 1微信 2支付宝 3医保")
    private String payType;

    @Schema(description = "结算时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("结算时间")
    private LocalDateTime settlementTime;

    @Schema(description = "结算人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20348")
    @ExcelProperty("结算人员ID")
    private Long settlementUserId;

    @Schema(description = "发票编号")
    @ExcelProperty("发票编号")
    private String invoiceNo;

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