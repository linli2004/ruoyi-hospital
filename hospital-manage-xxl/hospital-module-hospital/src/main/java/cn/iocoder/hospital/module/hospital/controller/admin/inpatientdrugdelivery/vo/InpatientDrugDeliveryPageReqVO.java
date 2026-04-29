package cn.iocoder.hospital.module.hospital.controller.admin.inpatientdrugdelivery.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 住院发药分页 Request VO")
@Data
public class InpatientDrugDeliveryPageReqVO extends PageParam {

    @Schema(description = "住院ID", example = "25621")
    private Long inpatientId;

    @Schema(description = "医嘱ID", example = "17760")
    private Long adviceId;

    @Schema(description = "药品ID", example = "9577")
    private Long drugId;

    @Schema(description = "药品名称", example = "李四")
    private String drugName;

    @Schema(description = "药品规格")
    private String specification;

    @Schema(description = "发药数量")
    private Integer quantity;

    @Schema(description = "剂量")
    private BigDecimal dosage;

    @Schema(description = "剂量单位")
    private String dosageUnit;

    @Schema(description = "用法")
    private String usage;

    @Schema(description = "发药时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] deliveryTime;

    @Schema(description = "发药药师ID", example = "27768")
    private Long pharmacistId;

    @Schema(description = "领药护士ID", example = "1861")
    private Long nurseId;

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