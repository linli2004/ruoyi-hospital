package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inpatient_nursing_record")
public class InpatientNursingRecordDO {
    private Long recordId;
    private Long registrationId;
    private Long patientId;
    private Long nurseId;
    private String recordType;
    private String nursingContent;
    private LocalDateTime recordTime;
    private String vitalSigns;
    private String temperature;
    private String bloodPressure;
    private String pulse;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    @TableId
    private Long nursingId;
    private Long inpatientId;
    private Integer heartRate;
    private Integer respiratoryRate;
    private String createBy;
    private String updateBy;
}
