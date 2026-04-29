package cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 住院医嘱分页 Request VO")
@Data
public class InpatientAdvicePageReqVO extends PageParam {

    @Schema(description = "住院ID", example = "1643")
    private Long inpatientId;

    @Schema(description = "患者ID", example = "26213")
    private Long patientId;

    @Schema(description = "开嘱医生ID", example = "31722")
    private Long doctorId;

    @Schema(description = "医嘱编号")
    private String adviceNo;

    @Schema(description = "医嘱类型 0长期 1临时", example = "1")
    private String adviceType;

    @Schema(description = "医嘱内容")
    private String adviceContent;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "状态 0待执行 1执行中 2终止 3作废", example = "1")
    private String status;

    @Schema(description = "执行护士ID", example = "29702")
    private Long executeUserId;

    @Schema(description = "执行时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] executeTime;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}