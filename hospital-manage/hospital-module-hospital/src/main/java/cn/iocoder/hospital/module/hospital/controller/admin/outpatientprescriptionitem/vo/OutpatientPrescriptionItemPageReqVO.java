package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 处方明细分页 Request VO")
@Data
public class OutpatientPrescriptionItemPageReqVO extends PageParam {

    @Schema(description = "处方ID", example = "7475")
    private Long prescriptionId;

    @Schema(description = "药品ID", example = "30854")
    private Long drugId;

    @Schema(description = "药品名称", example = "芋艿")
    private String drugName;

    @Schema(description = "药品规格")
    private String specification;

    @Schema(description = "剂量")
    private BigDecimal dosage;

    @Schema(description = "剂量单位")
    private String dosageUnit;

    @Schema(description = "用法")
    private String usage;

    @Schema(description = "用药频率")
    private String usageFrequency;

    @Schema(description = "疗程 天")
    private Integer course;

    @Schema(description = "药品数量")
    private Integer quantity;

    @Schema(description = "药品单价", example = "15946")
    private BigDecimal unitPrice;

    @Schema(description = "明细总金额", example = "29216")
    private BigDecimal totalPrice;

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