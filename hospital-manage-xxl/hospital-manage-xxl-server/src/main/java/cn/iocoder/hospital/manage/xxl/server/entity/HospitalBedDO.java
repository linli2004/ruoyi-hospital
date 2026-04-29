package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_hospital_bed")
public class HospitalBedDO {
    @TableId
    private Long bedId;
    private String bedNo;
    private String wardNo;
    private String wardName;
    private Long deptId;
    private String deptName;
    private String bedType;
    private String status;
    private Long patientId;
    private Long doctorId;
    private LocalDateTime occupyTime;
    private LocalDateTime expectedDischargeTime;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private BigDecimal bedPrice;
    private Long currentPatientId;
    private String createBy;
    private String updateBy;
}
