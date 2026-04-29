package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inspection_apply")
public class InspectionApplyDO {
    @TableId
    private Long applyId;
    private Long patientId;
    private Long doctorId;
    private String applyNo;
    private String inspectionType;
    private String clinicalInfo;
    private String inspectionPart;
    private String applyReason;
    private LocalDateTime applyTime;
    private String status;
    private LocalDateTime scheduledTime;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long relatedId;
    private String applyType;
    private Long deptId;
    private String inspectionItems;
    private BigDecimal totalPrice;
    private Long inspectionUserId;
    private LocalDateTime completeTime;
    private String createBy;
    private String updateBy;
}
