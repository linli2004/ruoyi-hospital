package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inspection_item")
public class InspectionItemDO {
    @TableId
    private Long itemId;
    private String itemName;
    private String itemCode;
    private String category;
    private String description;
    private String sampleType;
    private String turnaroundTime;
    private BigDecimal price;
    private String status;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private String itemNo;
    private String itemType;
    private BigDecimal itemPrice;
    private String itemDesc;
    private String createBy;
    private String updateBy;
}
