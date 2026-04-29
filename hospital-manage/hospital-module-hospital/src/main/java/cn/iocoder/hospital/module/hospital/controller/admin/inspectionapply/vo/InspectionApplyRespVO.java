package cn.iocoder.hospital.module.hospital.controller.admin.inspectionapply.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 检验申请 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InspectionApplyRespVO extends BaseDO {

    @Schema(description = "申请单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20462")
    @ExcelProperty("申请单ID")
    private Long applyId;

    @Schema(description = "申请单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("申请单号")
    private String applyNo;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1298")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "关联ID 门诊/住院ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12810")
    @ExcelProperty("关联ID 门诊/住院ID")
    private Long relatedId;

    @Schema(description = "申请类型 0门诊 1住院", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("申请类型 0门诊 1住院")
    private String applyType;

    @Schema(description = "申请科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27430")
    @ExcelProperty("申请科室ID")
    private Long deptId;

    @Schema(description = "申请医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7074")
    @ExcelProperty("申请医生ID")
    private Long doctorId;

    @Schema(description = "申请时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("申请时间")
    private LocalDateTime applyTime;

    @Schema(description = "检验项目", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("检验项目")
    private String inspectionItems;

    @Schema(description = "检验总费用", requiredMode = Schema.RequiredMode.REQUIRED, example = "7763")
    @ExcelProperty("检验总费用")
    private BigDecimal totalPrice;

    @Schema(description = "状态 0待检验 1检验中 2已完成 3取消", example = "1")
    @ExcelProperty("状态 0待检验 1检验中 2已完成 3取消")
    private String status;

    @Schema(description = "检验人员ID", example = "16610")
    @ExcelProperty("检验人员ID")
    private Long inspectionUserId;

    @Schema(description = "检验完成时间")
    @ExcelProperty("检验完成时间")
    private LocalDateTime completeTime;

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