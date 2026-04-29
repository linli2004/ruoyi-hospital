package cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 门诊挂号 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OutpatientRegistrationRespVO extends BaseDO {

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12540")
    @ExcelProperty("挂号ID")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1570")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31335")
    @ExcelProperty("科室ID")
    private Long deptId;

    @Schema(description = "医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10420")
    @ExcelProperty("医生ID")
    private Long doctorId;

    @Schema(description = "挂号类型 0普通 1专家 2急诊", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("挂号类型 0普通 1专家 2急诊")
    private String registrationType;

    @Schema(description = "挂号费", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("挂号费")
    private BigDecimal registrationFee;

    @Schema(description = "挂号日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("挂号日期")
    private LocalDate registrationDate;

    @Schema(description = "挂号时段", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("挂号时段")
    private String registrationTime;

    @Schema(description = "就诊序号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("就诊序号")
    private Integer serialNumber;

    @Schema(description = "状态 0待接诊 1接诊中 2已接诊 3取消", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态 0待接诊 1接诊中 2已接诊 3取消")
    private String status;

    @Schema(description = "取消原因", example = "不香")
    @ExcelProperty("取消原因")
    private String cancelReason;

    @Schema(description = "挂号人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17162")
    @ExcelProperty("挂号人员ID")
    private Long registrationUserId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

}