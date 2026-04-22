package cn.iocoder.hospital.module.hospital.controller.admin.inspectionapply.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 检验申请分页 Request VO")
@Data
public class InspectionApplyPageReqVO extends PageParam {

    @Schema(description = "申请单号")
    private String applyNo;

    @Schema(description = "患者ID", example = "1298")
    private Long patientId;

    @Schema(description = "关联ID 门诊/住院ID", example = "12810")
    private Long relatedId;

    @Schema(description = "申请类型 0门诊 1住院", example = "2")
    private String applyType;

    @Schema(description = "申请科室ID", example = "27430")
    private Long deptId;

    @Schema(description = "申请医生ID", example = "7074")
    private Long doctorId;

    @Schema(description = "申请时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] applyTime;

    @Schema(description = "检验项目")
    private String inspectionItems;

    @Schema(description = "检验总费用", example = "7763")
    private BigDecimal totalPrice;

    @Schema(description = "状态 0待检验 1检验中 2已完成 3取消", example = "1")
    private String status;

    @Schema(description = "检验人员ID", example = "16610")
    private Long inspectionUserId;

    @Schema(description = "检验完成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] completeTime;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}