package cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 门诊收费新增/修改 Request VO")
@Data
public class OutpatientChargeSaveReqVO extends BaseDO {

    @Schema(description = "收费ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18250")
    private Long chargeId;

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10886")
    @NotNull(message = "挂号ID不能为空")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "23482")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "收费单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "收费单号不能为空")
    private String chargeNo;

    @Schema(description = "挂号费")
    private BigDecimal registrationFee;

    @Schema(description = "药品费")
    private BigDecimal drugFee;

    @Schema(description = "检查费")
    private BigDecimal checkFee;

    @Schema(description = "总费用")
    private BigDecimal totalFee;

    @Schema(description = "支付方式 0现金 1微信 2支付宝 3医保", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "支付方式 0现金 1微信 2支付宝 3医保不能为空")
    private String payType;

    @Schema(description = "支付状态 0未支付 1已支付 2已退款", example = "2")
    private String payStatus;

    @Schema(description = "支付时间")
    private LocalDateTime payTime;

    @Schema(description = "退款时间")
    private LocalDateTime refundTime;

    @Schema(description = "退款原因", example = "不好")
    private String refundReason;

    @Schema(description = "收费人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10726")
    @NotNull(message = "收费人员ID不能为空")
    private Long chargeUserId;

    @Schema(description = "发票编号")
    private String invoiceNo;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}