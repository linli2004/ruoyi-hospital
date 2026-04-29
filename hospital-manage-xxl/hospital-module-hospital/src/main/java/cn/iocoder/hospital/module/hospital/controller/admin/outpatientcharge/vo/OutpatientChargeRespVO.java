package cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 门诊收费 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OutpatientChargeRespVO extends BaseDO {

    @Schema(description = "收费ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18250")
    @ExcelProperty("收费ID")
    private Long chargeId;

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10886")
    @ExcelProperty("挂号ID")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23482")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "收费单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("收费单号")
    private String chargeNo;

    @Schema(description = "挂号费")
    @ExcelProperty("挂号费")
    private BigDecimal registrationFee;

    @Schema(description = "药品费")
    @ExcelProperty("药品费")
    private BigDecimal drugFee;

    @Schema(description = "检查费")
    @ExcelProperty("检查费")
    private BigDecimal checkFee;

    @Schema(description = "总费用")
    @ExcelProperty("总费用")
    private BigDecimal totalFee;

    @Schema(description = "支付方式 0现金 1微信 2支付宝 3医保", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("支付方式 0现金 1微信 2支付宝 3医保")
    private String payType;

    @Schema(description = "支付状态 0未支付 1已支付 2已退款", example = "2")
    @ExcelProperty("支付状态 0未支付 1已支付 2已退款")
    private String payStatus;

    @Schema(description = "支付时间")
    @ExcelProperty("支付时间")
    private LocalDateTime payTime;

    @Schema(description = "退款时间")
    @ExcelProperty("退款时间")
    private LocalDateTime refundTime;

    @Schema(description = "退款原因", example = "不好")
    @ExcelProperty("退款原因")
    private String refundReason;

    @Schema(description = "收费人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10726")
    @ExcelProperty("收费人员ID")
    private Long chargeUserId;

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

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

}