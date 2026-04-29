package cn.iocoder.hospital.manage.xxl.api.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HospitalBedDTO implements Serializable {
    private static final long serialVersionUID = 42L;

    private Long bedId;
    private String bedNo;
    private String wardNo;
    private String wardName;
    private Long deptId;
    private String deptName;
    private String bedType;
    private String status;
    private Long patientId;
    private Long doctorId;
    private LocalDateTime occupyTime;
    private LocalDateTime expectedDischargeTime;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private BigDecimal bedPrice;
    private Long currentPatientId;
    private String createBy;
    private String updateBy;

    public HospitalBedDTO() {
    }

    public Long getBedId() {
        return bedId;
    }

    public void setBedId(Long bedId) {
        this.bedId = bedId;
    }

    public String getBedNo() {
        return bedNo;
    }

    public void setBedNo(String bedNo) {
        this.bedNo = bedNo;
    }

    public String getWardNo() {
        return wardNo;
    }

    public void setWardNo(String wardNo) {
        this.wardNo = wardNo;
    }

    public String getWardName() {
        return wardName;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getPatientId() {
        return patientId != null ? patientId : currentPatientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
        if (this.currentPatientId == null) {
            this.currentPatientId = patientId;
        }
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDateTime getOccupyTime() {
        return occupyTime;
    }

    public void setOccupyTime(LocalDateTime occupyTime) {
        this.occupyTime = occupyTime;
    }

    public LocalDateTime getExpectedDischargeTime() {
        return expectedDischargeTime;
    }

    public void setExpectedDischargeTime(LocalDateTime expectedDischargeTime) {
        this.expectedDischargeTime = expectedDischargeTime;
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

    public BigDecimal getBedPrice() {
        return bedPrice;
    }

    public void setBedPrice(BigDecimal bedPrice) {
        this.bedPrice = bedPrice;
    }

    public Long getCurrentPatientId() {
        return currentPatientId;
    }

    public void setCurrentPatientId(Long currentPatientId) {
        this.currentPatientId = currentPatientId;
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
