package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_drug")
public class DrugDO {
    @TableId
    private Long drugId;
    private String drugName;
    private String drugCode;
    private String specification;
    private String manufacturer;
    private String unit;
    private Double price;
    private Integer stockQuantity;
    private Integer minStock;
    private String category;
    private String status;
    private LocalDateTime expiryDate;
    private String supplierId;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private String drugNo;
    private String dosageForm;
    private String drugType;
    private BigDecimal unitPrice;
    private Integer stock;
    private Integer warningStock;
    private LocalDate expireDate;
    private String allergyTips;
    private String createBy;
    private String updateBy;
}
