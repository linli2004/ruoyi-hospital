package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_patient_follow")
public class PatientFollowDO {
    @TableId
    private Long followId;
    private Long patientId;
    private String patientName;
    private String followType;
    private LocalDateTime followTime;
    private LocalDateTime nextFollowTime;
    private String followContent;
    private String followResult;
    private String followStatus;
    private Long doctorId;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long followUserId;
    private String createBy;
    private String updateBy;
}
