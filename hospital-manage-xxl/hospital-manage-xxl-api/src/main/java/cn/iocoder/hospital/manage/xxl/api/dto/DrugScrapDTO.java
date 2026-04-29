package cn.iocoder.hospital.manage.xxl.api.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class DrugScrapDTO implements Serializable {
    private static final long serialVersionUID = 42L;

    private Long scrapId;
    private String scrapNo;
    private Long drugId;
    private String drugName;
    private String batchNo;
    private Integer quantity;
    private String unit;
    private String scrapReason;
    private LocalDateTime scrapTime;
    private Long operatorId;
    private String scrapStatus;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long scrapUserId;
    private Long approveUserId;
    private LocalDateTime approveTime;
    private String createBy;
    private String updateBy;

    public DrugScrapDTO() {
    }

    public Long getScrapId() {
        return scrapId;
    }

    public void setScrapId(Long scrapId) {
        this.scrapId = scrapId;
    }

    public String getScrapNo() {
        return scrapNo;
    }

    public void setScrapNo(String scrapNo) {
        this.scrapNo = scrapNo;
    }

    public Long getDrugId() {
        return drugId;
    }

    public void setDrugId(Long drugId) {
        this.drugId = drugId;
    }

    public String getDrugName() {
        return drugName;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getScrapReason() {
        return scrapReason;
    }

    public void setScrapReason(String scrapReason) {
        this.scrapReason = scrapReason;
    }

    public LocalDateTime getScrapTime() {
        return scrapTime;
    }

    public void setScrapTime(LocalDateTime scrapTime) {
        this.scrapTime = scrapTime;
    }

    public Long getOperatorId() {
        return operatorId != null ? operatorId : scrapUserId;
    }

    public void setOperatorId(Long operatorId) {
        this.operatorId = operatorId;
        if (this.scrapUserId == null) {
            this.scrapUserId = operatorId;
        }
    }

    public String getScrapStatus() {
        return scrapStatus;
    }

    public void setScrapStatus(String scrapStatus) {
        this.scrapStatus = scrapStatus;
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

    public Long getScrapUserId() {
        return scrapUserId;
    }

    public void setScrapUserId(Long scrapUserId) {
        this.scrapUserId = scrapUserId;
    }

    public Long getApproveUserId() {
        return approveUserId;
    }

    public void setApproveUserId(Long approveUserId) {
        this.approveUserId = approveUserId;
    }

    public LocalDateTime getApproveTime() {
        return approveTime;
    }

    public void setApproveTime(LocalDateTime approveTime) {
        this.approveTime = approveTime;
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
