package cn.iocoder.hospital.manage.xxl.api.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class InpatientSettlementDTO implements Serializable {
    private static final long serialVersionUID = 42L;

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

    public InpatientSettlementDTO() {
    }

    public Long getSettlementId() {
        return settlementId;
    }

    public void setSettlementId(Long settlementId) {
        this.settlementId = settlementId;
    }

    public Long getRegistrationId() {
        return registrationId != null ? registrationId : inpatientId;
    }

    public void setRegistrationId(Long registrationId) {
        this.registrationId = registrationId;
        if (this.inpatientId == null) {
            this.inpatientId = registrationId;
        }
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getSettlementNo() {
        return settlementNo;
    }

    public void setSettlementNo(String settlementNo) {
        this.settlementNo = settlementNo;
    }

    public BigDecimal getTotalCost() {
        return totalCost != null ? totalCost : totalFee;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
        if (this.totalFee == null) {
            this.totalFee = totalCost;
        }
    }

    public BigDecimal getMedicalInsurancePay() {
        return medicalInsurancePay;
    }

    public void setMedicalInsurancePay(BigDecimal medicalInsurancePay) {
        this.medicalInsurancePay = medicalInsurancePay;
    }

    public BigDecimal getPersonalPay() {
        return personalPay;
    }

    public void setPersonalPay(BigDecimal personalPay) {
        this.personalPay = personalPay;
    }

    public BigDecimal getDeposit() {
        return deposit;
    }

    public void setDeposit(BigDecimal deposit) {
        this.deposit = deposit;
    }

    public BigDecimal getRefundAmount() {
        return refundAmount != null ? refundAmount : refundFee;
    }

    public void setRefundAmount(BigDecimal refundAmount) {
        this.refundAmount = refundAmount;
        if (this.refundFee == null) {
            this.refundFee = refundAmount;
        }
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getSettlementStatus() {
        return settlementStatus;
    }

    public void setSettlementStatus(String settlementStatus) {
        this.settlementStatus = settlementStatus;
    }

    public LocalDateTime getSettlementTime() {
        return settlementTime;
    }

    public void setSettlementTime(LocalDateTime settlementTime) {
        this.settlementTime = settlementTime;
    }

    public Long getCashierId() {
        return cashierId;
    }

    public void setCashierId(Long cashierId) {
        this.cashierId = cashierId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getUpdater() {
        return updater;
    }

    public void setUpdater(String updater) {
        this.updater = updater;
    }

    public Integer getDeleted() {
        return deleted;
    }

    public void setDeleted(Integer deleted) {
        this.deleted = deleted;
    }

    public Long getInpatientId() {
        return inpatientId;
    }

    public void setInpatientId(Long inpatientId) {
        this.inpatientId = inpatientId;
    }

    public BigDecimal getBedFee() {
        return bedFee;
    }

    public void setBedFee(BigDecimal bedFee) {
        this.bedFee = bedFee;
    }

    public BigDecimal getDrugFee() {
        return drugFee;
    }

    public void setDrugFee(BigDecimal drugFee) {
        this.drugFee = drugFee;
    }

    public BigDecimal getCheckFee() {
        return checkFee;
    }

    public void setCheckFee(BigDecimal checkFee) {
        this.checkFee = checkFee;
    }

    public BigDecimal getTreatmentFee() {
        return treatmentFee;
    }

    public void setTreatmentFee(BigDecimal treatmentFee) {
        this.treatmentFee = treatmentFee;
    }

    public BigDecimal getNursingFee() {
        return nursingFee;
    }

    public void setNursingFee(BigDecimal nursingFee) {
        this.nursingFee = nursingFee;
    }

    public BigDecimal getOtherFee() {
        return otherFee;
    }

    public void setOtherFee(BigDecimal otherFee) {
        this.otherFee = otherFee;
    }

    public BigDecimal getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(BigDecimal totalFee) {
        this.totalFee = totalFee;
    }

    public BigDecimal getPayableFee() {
        return payableFee;
    }

    public void setPayableFee(BigDecimal payableFee) {
        this.payableFee = payableFee;
    }

    public BigDecimal getPaidFee() {
        return paidFee;
    }

    public void setPaidFee(BigDecimal paidFee) {
        this.paidFee = paidFee;
    }

    public BigDecimal getRefundFee() {
        return refundFee;
    }

    public void setRefundFee(BigDecimal refundFee) {
        this.refundFee = refundFee;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public Long getSettlementUserId() {
        return settlementUserId;
    }

    public void setSettlementUserId(Long settlementUserId) {
        this.settlementUserId = settlementUserId;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

}
