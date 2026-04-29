package cn.iocoder.hospital.manage.xxl.api.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class OutpatientMedicalRecordDTO implements Serializable {
    private static final long serialVersionUID = 42L;

    private Long recordId;
    private Long registrationId;
    private Long patientId;
    private Long doctorId;
    private String chiefComplaint;
    private String presentIllness;
    private String pastHistory;
    private String physicalExamination;
    private String diagnosis;
    private String treatmentPlan;
    private String advice;
    private LocalDateTime visitDate;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long medicalRecordId;
    private String mainComplaint;
    private String pastIllness;
    private String diagnosisResult;
    private String diagnosisCode;
    private String treatmentSuggest;
    private LocalDateTime revisitTime;
    private String createBy;
    private String updateBy;

    public OutpatientMedicalRecordDTO() {
    }

    public Long getRecordId() {
        return recordId != null ? recordId : medicalRecordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
        if (this.medicalRecordId == null) {
            this.medicalRecordId = recordId;
        }
    }

    public Long getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(Long registrationId) {
        this.registrationId = registrationId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public String getChiefComplaint() {
        return chiefComplaint != null ? chiefComplaint : mainComplaint;
    }

    public void setChiefComplaint(String chiefComplaint) {
        this.chiefComplaint = chiefComplaint;
        if (this.mainComplaint == null) {
            this.mainComplaint = chiefComplaint;
        }
    }

    public String getPresentIllness() {
        return presentIllness;
    }

    public void setPresentIllness(String presentIllness) {
        this.presentIllness = presentIllness;
    }

    public String getPastHistory() {
        return pastHistory != null ? pastHistory : pastIllness;
    }

    public void setPastHistory(String pastHistory) {
        this.pastHistory = pastHistory;
        if (this.pastIllness == null) {
            this.pastIllness = pastHistory;
        }
    }

    public String getPhysicalExamination() {
        return physicalExamination;
    }

    public void setPhysicalExamination(String physicalExamination) {
        this.physicalExamination = physicalExamination;
    }

    public String getDiagnosis() {
        return diagnosis != null ? diagnosis : diagnosisResult;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
        if (this.diagnosisResult == null) {
            this.diagnosisResult = diagnosis;
        }
    }

    public String getTreatmentPlan() {
        return treatmentPlan != null ? treatmentPlan : treatmentSuggest;
    }

    public void setTreatmentPlan(String treatmentPlan) {
        this.treatmentPlan = treatmentPlan;
        if (this.treatmentSuggest == null) {
            this.treatmentSuggest = treatmentPlan;
        }
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }

    public LocalDateTime getVisitDate() {
        return visitDate != null ? visitDate : revisitTime;
    }

    public void setVisitDate(LocalDateTime visitDate) {
        this.visitDate = visitDate;
        if (this.revisitTime == null) {
            this.revisitTime = visitDate;
        }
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

    public Long getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(Long medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMainComplaint() {
        return mainComplaint;
    }

    public void setMainComplaint(String mainComplaint) {
        this.mainComplaint = mainComplaint;
    }

    public String getPastIllness() {
        return pastIllness;
    }

    public void setPastIllness(String pastIllness) {
        this.pastIllness = pastIllness;
    }

    public String getDiagnosisResult() {
        return diagnosisResult;
    }

    public void setDiagnosisResult(String diagnosisResult) {
        this.diagnosisResult = diagnosisResult;
    }

    public String getDiagnosisCode() {
        return diagnosisCode;
    }

    public void setDiagnosisCode(String diagnosisCode) {
        this.diagnosisCode = diagnosisCode;
    }

    public String getTreatmentSuggest() {
        return treatmentSuggest;
    }

    public void setTreatmentSuggest(String treatmentSuggest) {
        this.treatmentSuggest = treatmentSuggest;
    }

    public LocalDateTime getRevisitTime() {
        return revisitTime;
    }

    public void setRevisitTime(LocalDateTime revisitTime) {
        this.revisitTime = revisitTime;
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
