package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_outpatient_medical_record")
public class OutpatientMedicalRecordDO {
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
    @TableId
    private Long medicalRecordId;
    private String mainComplaint;
    private String pastIllness;
    private String diagnosisResult;
    private String diagnosisCode;
    private String treatmentSuggest;
    private LocalDateTime revisitTime;
    private String createBy;
    private String updateBy;
}
