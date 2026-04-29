package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_outpatient_charge")
public class OutpatientChargeDO {
    @TableId
    private Long chargeId;
    private Long registrationId;
    private Long patientId;
    private String chargeNo;
    private String chargeType;
    private BigDecimal totalAmount;
    private BigDecimal actualAmount;
    private String paymentMethod;
    private String invoiceNo;
    private String chargeStatus;
    private Long cashierId;
    private LocalDateTime chargeTime;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private BigDecimal registrationFee;
    private BigDecimal drugFee;
    private BigDecimal checkFee;
    private BigDecimal totalFee;
    private String payType;
    private String payStatus;
    private LocalDateTime payTime;
    private LocalDateTime refundTime;
    private String refundReason;
    private Long chargeUserId;
    private String createBy;
    private String updateBy;
}
