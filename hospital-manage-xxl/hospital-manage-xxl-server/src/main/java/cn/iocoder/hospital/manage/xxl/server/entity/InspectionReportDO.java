package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_inspection_report")
public class InspectionReportDO {
    @TableId
    private Long reportId;
    private Long applyId;
    private Long patientId;
    private Long doctorId;
    private String reportNo;
    private String inspectionResult;
    private String normalRange;
    private String reportStatus;
    private Long examinerId;
    private LocalDateTime examinationTime;
    private Long reviewerId;
    private LocalDateTime reviewTime;
    private String reportContent;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private Long itemId;
    private String itemName;
    private String referenceRange;
    private String resultDesc;
    private LocalDateTime reportTime;
    private Long checkUserId;
    private String createBy;
    private String updateBy;
}
