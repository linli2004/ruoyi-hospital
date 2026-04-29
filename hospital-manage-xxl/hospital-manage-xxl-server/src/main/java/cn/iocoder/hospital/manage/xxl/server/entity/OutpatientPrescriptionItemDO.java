package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_outpatient_prescription_item")
public class OutpatientPrescriptionItemDO {
    @TableId
    private Long itemId;
    private Long prescriptionId;
    private Long drugId;
    private String drugName;
    private String specification;
    private String unit;
    private BigDecimal unitPrice;
    private Integer quantity;
    private String dosage;
    private String frequency;
    private String route;
    private String usageNotes;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private String dosageUnit;
    @TableField("`usage`")
    private String usage;
    private String usageFrequency;
    private Integer course;
    private BigDecimal totalPrice;
    private String createBy;
    private String updateBy;
}
