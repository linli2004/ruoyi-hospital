package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_patient")
public class PatientDO {
    @TableId
    private Long patientId;
    private String patientName;
    private String gender;
    private Integer age;
    private String idCard;
    private String phone;
    private String address;
    private String allergyHistory;
    private String pastMedicalHistory;
    private String patientType;
    private String status;
    private String remark;
    private Long deptId;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private String createBy;
    private String updateBy;
}
