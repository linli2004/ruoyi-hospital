package cn.iocoder.hospital.manage.xxl.api.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SupplierDTO implements Serializable {
    private static final long serialVersionUID = 42L;

    private Long supplierId;
    private String supplierName;
    private String supplierCode;
    private String contactPerson;
    private String contactPhone;
    private String email;
    private String address;
    private String licenseNo;
    private LocalDateTime licenceExpiry;
    private String businessScope;
    private String supplierType;
    private String status;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private String phone;
    private String qualification;
    private LocalDate qualificationExpire;
    private String creditRating;
    private String createBy;
    private String updateBy;

    public SupplierDTO() {
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getContactPhone() {
        return contactPhone != null ? contactPhone : phone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
        if (this.phone == null) {
            this.phone = contactPhone;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLicenseNo() {
        return licenseNo != null ? licenseNo : qualification;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
        if (this.qualification == null) {
            this.qualification = licenseNo;
        }
    }

    public LocalDateTime getLicenceExpiry() {
        return licenceExpiry;
    }

    public void setLicenceExpiry(LocalDateTime licenceExpiry) {
        this.licenceExpiry = licenceExpiry;
    }

    public String getBusinessScope() {
        return businessScope;
    }

    public void setBusinessScope(String businessScope) {
        this.businessScope = businessScope;
    }

    public String getSupplierType() {
        return supplierType != null ? supplierType : creditRating;
    }

    public void setSupplierType(String supplierType) {
        this.supplierType = supplierType;
        if (this.creditRating == null) {
            this.creditRating = supplierType;
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public LocalDate getQualificationExpire() {
        return qualificationExpire;
    }

    public void setQualificationExpire(LocalDate qualificationExpire) {
        this.qualificationExpire = qualificationExpire;
    }

    public String getCreditRating() {
        return creditRating;
    }

    public void setCreditRating(String creditRating) {
        this.creditRating = creditRating;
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
