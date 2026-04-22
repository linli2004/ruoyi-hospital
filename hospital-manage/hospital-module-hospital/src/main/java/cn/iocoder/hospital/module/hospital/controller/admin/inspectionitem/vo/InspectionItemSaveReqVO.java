package cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 检验项目新增/修改 Request VO")
@Data
public class InspectionItemSaveReqVO extends BaseDO {

    @Schema(description = "检验项目ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24129")
    private Long itemId;

    @Schema(description = "检验项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "检验项目编号不能为空")
    private String itemNo;

    @Schema(description = "检验项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "检验项目名称不能为空")
    private String itemName;

    @Schema(description = "检验类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "检验类型不能为空")
    private String itemType;

    @Schema(description = "检验费用", requiredMode = Schema.RequiredMode.REQUIRED, example = "1649")
    @NotNull(message = "检验费用不能为空")
    private BigDecimal itemPrice;

    @Schema(description = "检验项目描述")
    private String itemDesc;

    @Schema(description = "状态 0启用 1禁用", example = "1")
    private String status;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}