package cn.iocoder.hospital.module.hospital.controller.admin.drug.vo;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 药品分页 Request VO")
@Data
public class DrugPageReqVO extends PageParam {

    @Schema(description = "药品编号")
    private String drugNo;

    @Schema(description = "药品名称", example = "芋艿")
    private String drugName;

    @Schema(description = "药品规格")
    private String specification;

    @Schema(description = "生产厂家")
    private String manufacturer;

    @Schema(description = "剂型")
    private String dosageForm;

    @Schema(description = "药品类别", example = "2")
    private String drugType;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "单价", example = "10208")
    private BigDecimal unitPrice;

    @Schema(description = "库存数量")
    private Integer stock;

    @Schema(description = "库存预警阈值")
    private Integer warningStock;

    @Schema(description = "有效期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDate[] expireDate;

    @Schema(description = "过敏提示")
    private String allergyTips;

    @Schema(description = "状态 0正常 1下架 2过期", example = "1")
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