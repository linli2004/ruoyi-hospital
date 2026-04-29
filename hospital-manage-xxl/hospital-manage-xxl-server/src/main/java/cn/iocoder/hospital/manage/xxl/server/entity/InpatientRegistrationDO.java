package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inpatient_registration")
public class InpatientRegistrationDO {
    private Long registrationId;
    private Long patientId;
    private String registrationNo;
    private Long deptId;
    private String deptName;
    private Long bedId;
    private String bedNo;
    private Long doctorId;
    private String doctorName;
    private String admissionType;
    private String admissionReason;
    private LocalDateTime admissionTime;
    private LocalDateTime expectedDischargeTime;
    private String status;
    private String depositAmount;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    @TableId
    private Long inpatientId;
    private Long nurseId;
    private String admissionDiagnosis;
    private BigDecimal deposit;
    private LocalDateTime dischargeTime;
    private String dischargeDiagnosis;
    private String dischargeSuggest;
    private String createBy;
    private String updateBy;
}
