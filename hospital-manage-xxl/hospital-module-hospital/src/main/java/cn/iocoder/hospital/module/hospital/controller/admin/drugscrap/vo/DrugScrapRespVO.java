package cn.iocoder.hospital.module.hospital.controller.admin.drugscrap.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 药品报废 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DrugScrapRespVO extends BaseDO {

    @Schema(description = "报废ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19008")
    @ExcelProperty("报废ID")
    private Long scrapId;

    @Schema(description = "报废单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报废单号")
    private String scrapNo;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12272")
    @ExcelProperty("药品ID")
    private Long drugId;

    @Schema(description = "报废数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报废数量")
    private Integer quantity;

    @Schema(description = "报废原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "不香")
    @ExcelProperty("报废原因")
    private String scrapReason;

    @Schema(description = "报废时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报废时间")
    private LocalDateTime scrapTime;

    @Schema(description = "报废人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "16236")
    @ExcelProperty("报废人员ID")
    private Long scrapUserId;

    @Schema(description = "审批人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6660")
    @ExcelProperty("审批人员ID")
    private Long approveUserId;

    @Schema(description = "审批时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("审批时间")
    private LocalDateTime approveTime;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建者")
    private String createBy;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    @ExcelProperty("更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

}