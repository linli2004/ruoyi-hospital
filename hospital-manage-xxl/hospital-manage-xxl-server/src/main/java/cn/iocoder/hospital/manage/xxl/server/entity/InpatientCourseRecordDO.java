package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inpatient_course_record")
public class InpatientCourseRecordDO {
    private Long recordId;
    private Long registrationId;
    private Long patientId;
    private Long doctorId;
    private String recordType;
    private String courseContent;
    private LocalDateTime recordTime;
    private String recorderId;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    @TableId
    private Long courseId;
    private Long inpatientId;
    private BigDecimal temperature;
    private String bloodPressure;
    private Integer heartRate;
    private String createBy;
    private String updateBy;
}
