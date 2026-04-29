package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_outpatient_prescription")
public class OutpatientPrescriptionDO {
    @TableId
    private Long prescriptionId;
    private Long recordId;
    private Long patientId;
    private Long doctorId;
    private String prescriptionNo;
    private String prescriptionType;
    private String diagnosis;
    private BigDecimal totalAmount;
    private String status;
    private LocalDateTime prescriptionDate;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long medicalRecordId;
    private Long registrationId;
    private LocalDateTime prescriptionTime;
    private Long checkUserId;
    private LocalDateTime checkTime;
    private LocalDateTime takeMedicineTime;
    private Long takeMedicineUserId;
    private String createBy;
    private String updateBy;
}
