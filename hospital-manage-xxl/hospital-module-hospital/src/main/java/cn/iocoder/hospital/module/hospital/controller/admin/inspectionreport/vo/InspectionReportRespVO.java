package cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 检验报告 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InspectionReportRespVO extends BaseDO {

    @Schema(description = "报告ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5590")
    @ExcelProperty("报告ID")
    private Long reportId;

    @Schema(description = "申请单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11061")
    @ExcelProperty("申请单ID")
    private Long applyId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6123")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "检验项目ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5842")
    @ExcelProperty("检验项目ID")
    private Long itemId;

    @Schema(description = "检验项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("检验项目名称")
    private String itemName;

    @Schema(description = "检验结果", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("检验结果")
    private String inspectionResult;

    @Schema(description = "参考范围")
    @ExcelProperty("参考范围")
    private String referenceRange;

    @Schema(description = "结果说明")
    @ExcelProperty("结果说明")
    private String resultDesc;

    @Schema(description = "报告时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报告时间")
    private LocalDateTime reportTime;

    @Schema(description = "审核人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2122")
    @ExcelProperty("审核人员ID")
    private Long checkUserId;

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