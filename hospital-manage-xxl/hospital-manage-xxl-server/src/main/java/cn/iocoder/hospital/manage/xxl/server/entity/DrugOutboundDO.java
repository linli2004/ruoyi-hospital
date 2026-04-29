package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_drug_outbound")
public class DrugOutboundDO {
    @TableId
    private Long outboundId;
    private String outboundNo;
    private Long drugId;
    private String drugName;
    private String batchNo;
    private Integer quantity;
    private String unit;
    private String outboundType;
    private String recipientDept;
    private Long recipientId;
    private LocalDateTime outboundTime;
    private Long operatorId;
    private String outboundStatus;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long relatedId;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
    private Long outboundUserId;
    private Long receiveUserId;
    private String createBy;
    private String updateBy;
}
