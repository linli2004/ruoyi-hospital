package cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 住院医嘱 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InpatientAdviceRespVO extends BaseDO {

    @Schema(description = "医嘱ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26667")
    @ExcelProperty("医嘱ID")
    private Long adviceId;

    @Schema(description = "住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1643")
    @ExcelProperty("住院ID")
    private Long inpatientId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26213")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "开嘱医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31722")
    @ExcelProperty("开嘱医生ID")
    private Long doctorId;

    @Schema(description = "医嘱编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("医嘱编号")
    private String adviceNo;

    @Schema(description = "医嘱类型 0长期 1临时", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("医嘱类型 0长期 1临时")
    private String adviceType;

    @Schema(description = "医嘱内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("医嘱内容")
    private String adviceContent;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private LocalDateTime endTime;

    @Schema(description = "状态 0待执行 1执行中 2终止 3作废", example = "1")
    @ExcelProperty("状态 0待执行 1执行中 2终止 3作废")
    private String status;

    @Schema(description = "执行护士ID", example = "29702")
    @ExcelProperty("执行护士ID")
    private Long executeUserId;

    @Schema(description = "执行时间")
    @ExcelProperty("执行时间")
    private LocalDateTime executeTime;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

}