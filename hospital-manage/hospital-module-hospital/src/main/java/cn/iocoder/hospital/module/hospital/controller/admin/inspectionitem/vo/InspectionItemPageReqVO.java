package cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 检验项目分页 Request VO")
@Data
public class InspectionItemPageReqVO extends PageParam {

    @Schema(description = "检验项目编号")
    private String itemNo;

    @Schema(description = "检验项目名称", example = "赵六")
    private String itemName;

    @Schema(description = "检验类型", example = "2")
    private String itemType;

    @Schema(description = "检验费用", example = "1649")
    private BigDecimal itemPrice;

    @Schema(description = "检验项目描述")
    private String itemDesc;

    @Schema(description = "状态 0启用 1禁用", example = "1")
    private String status;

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