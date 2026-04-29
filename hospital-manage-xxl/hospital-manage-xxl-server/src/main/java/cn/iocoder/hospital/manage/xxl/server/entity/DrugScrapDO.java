package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_drug_scrap")
public class DrugScrapDO {
    @TableId
    private Long scrapId;
    private String scrapNo;
    private Long drugId;
    private String drugName;
    private String batchNo;
    private Integer quantity;
    private String unit;
    private String scrapReason;
    private LocalDateTime scrapTime;
    private Long operatorId;
    private String scrapStatus;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long scrapUserId;
    private Long approveUserId;
    private LocalDateTime approveTime;
    private String createBy;
    private String updateBy;
}
