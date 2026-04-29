package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inpatient_advice")
public class InpatientAdviceDO {
    @TableId
    private Long adviceId;
    private Long registrationId;
    private Long patientId;
    private Long doctorId;
    private String adviceNo;
    private String adviceType;
    private String adviceContent;
    private LocalDateTime startTime;
    private LocalDateTime stopTime;
    private String status;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long inpatientId;
    private LocalDateTime endTime;
    private Long executeUserId;
    private LocalDateTime executeTime;
    private String createBy;
    private String updateBy;
}
