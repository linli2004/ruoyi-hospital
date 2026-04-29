package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_drug_inbound")
public class DrugInboundDO {
    @TableId
    private Long inboundId;
    private String inboundNo;
    private Long supplierId;
    private String supplierName;
    private Long drugId;
    private String drugName;
    private String batchNo;
    private Integer quantity;
    private String unit;
    private Double unitPrice;
    private Double totalAmount;
    private LocalDateTime productionDate;
    private LocalDateTime expiryDate;
    private LocalDateTime inboundTime;
    private Long operatorId;
    private String inboundStatus;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private BigDecimal totalPrice;
    private LocalDate expireDate;
    private Long inboundUserId;
    private Long checkUserId;
    private LocalDateTime checkTime;
    private String createBy;
    private String updateBy;
}
