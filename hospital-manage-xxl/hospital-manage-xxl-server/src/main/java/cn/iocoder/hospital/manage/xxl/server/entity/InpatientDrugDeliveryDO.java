package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inpatient_drug_delivery")
public class InpatientDrugDeliveryDO {
    @TableId
    private Long deliveryId;
    private Long registrationId;
    private Long adviceId;
    private Long patientId;
    private Long drugId;
    private String drugName;
    private Integer quantity;
    private String unit;
    private String deliveryMethod;
    private LocalDateTime deliveryTime;
    private Long nurseId;
    private String status;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long inpatientId;
    private String specification;
    private BigDecimal dosage;
    private String dosageUnit;
    @TableField("`usage`")
    private String usage;
    private Long pharmacistId;
    private String createBy;
    private String updateBy;
}
