package cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 检验项目 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InspectionItemRespVO extends BaseDO {

    @Schema(description = "检验项目ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24129")
    @ExcelProperty("检验项目ID")
    private Long itemId;

    @Schema(description = "检验项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("检验项目编号")
    private String itemNo;

    @Schema(description = "检验项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("检验项目名称")
    private String itemName;

    @Schema(description = "检验类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("检验类型")
    private String itemType;

    @Schema(description = "检验费用", requiredMode = Schema.RequiredMode.REQUIRED, example = "1649")
    @ExcelProperty("检验费用")
    private BigDecimal itemPrice;

    @Schema(description = "检验项目描述")
    @ExcelProperty("检验项目描述")
    private String itemDesc;

    @Schema(description = "状态 0启用 1禁用", example = "1")
    @ExcelProperty("状态 0启用 1禁用")
    private String status;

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