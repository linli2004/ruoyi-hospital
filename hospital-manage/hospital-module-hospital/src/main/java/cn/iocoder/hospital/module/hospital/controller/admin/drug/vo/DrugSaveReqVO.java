package cn.iocoder.hospital.module.hospital.controller.admin.drug.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 药品新增/修改 Request VO")
@Data
public class DrugSaveReqVO extends BaseDO {

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5710")
    private Long drugId;

    @Schema(description = "药品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "药品编号不能为空")
    private String drugNo;

    @Schema(description = "药品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "药品名称不能为空")
    private String drugName;

    @Schema(description = "药品规格", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "药品规格不能为空")
    private String specification;

    @Schema(description = "生产厂家", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "生产厂家不能为空")
    private String manufacturer;

    @Schema(description = "剂型", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "剂型不能为空")
    private String dosageForm;

    @Schema(description = "药品类别", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "药品类别不能为空")
    private String drugType;

    @Schema(description = "单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "单位不能为空")
    private String unit;

    @Schema(description = "单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "10208")
    @NotNull(message = "单价不能为空")
    private BigDecimal unitPrice;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存数量不能为空")
    private Integer stock;

    @Schema(description = "库存预警阈值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存预警阈值不能为空")
    private Integer warningStock;

    @Schema(description = "有效期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "有效期不能为空")
    private LocalDate expireDate;

    @Schema(description = "过敏提示")
    private String allergyTips;

    @Schema(description = "状态 0正常 1下架 2过期", example = "1")
    private String status;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}