package cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 检验报告分页 Request VO")
@Data
public class InspectionReportPageReqVO extends PageParam {

    @Schema(description = "申请单ID", example = "11061")
    private Long applyId;

    @Schema(description = "患者ID", example = "6123")
    private Long patientId;

    @Schema(description = "检验项目ID", example = "5842")
    private Long itemId;

    @Schema(description = "检验项目名称", example = "张三")
    private String itemName;

    @Schema(description = "检验结果")
    private String inspectionResult;

    @Schema(description = "参考范围")
    private String referenceRange;

    @Schema(description = "结果说明")
    private String resultDesc;

    @Schema(description = "报告时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportTime;

    @Schema(description = "审核人员ID", example = "2122")
    private Long checkUserId;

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