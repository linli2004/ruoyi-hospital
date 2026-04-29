package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inpatient_settlement")
public class InpatientSettlementDO {
    @TableId
    private Long settlementId;
    private Long registrationId;
    private Long patientId;
    private String settlementNo;
    private BigDecimal totalCost;
    private BigDecimal medicalInsurancePay;
    private BigDecimal personalPay;
    private BigDecimal deposit;
    private BigDecimal refundAmount;
    private String paymentMethod;
    private String settlementStatus;
    private LocalDateTime settlementTime;
    private Long cashierId;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long inpatientId;
    private BigDecimal bedFee;
    private BigDecimal drugFee;
    private BigDecimal checkFee;
    private BigDecimal treatmentFee;
    private BigDecimal nursingFee;
    private BigDecimal otherFee;
    private BigDecimal totalFee;
    private BigDecimal payableFee;
    private BigDecimal paidFee;
    private BigDecimal refundFee;
    private String payType;
    private Long settlementUserId;
    private String invoiceNo;
    private String createBy;
    private String updateBy;
}
