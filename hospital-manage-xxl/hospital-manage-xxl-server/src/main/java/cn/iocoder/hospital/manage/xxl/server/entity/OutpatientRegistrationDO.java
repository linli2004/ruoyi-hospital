package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_outpatient_registration")
public class OutpatientRegistrationDO {
    @TableId
    private Long registrationId;
    private Long patientId;
    private String patientName;
    private String registrationNo;
    private String department;
    private String doctorId;
    private String doctorName;
    private String registrationType;
    private Double registrationFee;
    private String registrationStatus;
    private LocalDateTime registrationTime;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long deptId;
    private LocalDate registrationDate;
    private Integer serialNumber;
    private String status;
    private String cancelReason;
    private Long registrationUserId;
    private String createBy;
    private String updateBy;
}
