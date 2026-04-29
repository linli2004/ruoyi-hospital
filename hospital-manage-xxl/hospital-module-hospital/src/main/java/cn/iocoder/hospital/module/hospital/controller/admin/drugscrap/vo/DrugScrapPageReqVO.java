package cn.iocoder.hospital.module.hospital.controller.admin.drugscrap.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 药品报废分页 Request VO")
@Data
public class DrugScrapPageReqVO extends PageParam {

    @Schema(description = "报废单号")
    private String scrapNo;

    @Schema(description = "药品ID", example = "12272")
    private Long drugId;

    @Schema(description = "报废数量")
    private Integer quantity;

    @Schema(description = "报废原因", example = "不香")
    private String scrapReason;

    @Schema(description = "报废时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] scrapTime;

    @Schema(description = "报废人员ID", example = "16236")
    private Long scrapUserId;

    @Schema(description = "审批人员ID", example = "6660")
    private Long approveUserId;

    @Schema(description = "审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] approveTime;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}