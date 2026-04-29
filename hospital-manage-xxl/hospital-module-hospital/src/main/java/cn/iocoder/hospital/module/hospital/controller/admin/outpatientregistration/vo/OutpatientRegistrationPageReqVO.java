package cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration.vo;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 门诊挂号分页 Request VO")
@Data
public class OutpatientRegistrationPageReqVO extends PageParam {

    @Schema(description = "患者ID", example = "1570")
    private Long patientId;

    @Schema(description = "科室ID", example = "31335")
    private Long deptId;

    @Schema(description = "医生ID", example = "10420")
    private Long doctorId;

    @Schema(description = "挂号类型 0普通 1专家 2急诊", example = "2")
    private String registrationType;

    @Schema(description = "挂号费")
    private BigDecimal registrationFee;

    @Schema(description = "挂号日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDate[] registrationDate;

    @Schema(description = "挂号时段")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] registrationTime;

    @Schema(description = "就诊序号")
    private Integer serialNumber;

    @Schema(description = "状态 0待接诊 1接诊中 2已接诊 3取消", example = "2")
    private String status;

    @Schema(description = "取消原因", example = "不香")
    private String cancelReason;

    @Schema(description = "挂号人员ID", example = "17162")
    private Long registrationUserId;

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