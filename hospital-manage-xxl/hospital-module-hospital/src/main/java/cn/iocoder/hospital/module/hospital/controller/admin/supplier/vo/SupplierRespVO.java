package cn.iocoder.hospital.module.hospital.controller.admin.supplier.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 供应商 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SupplierRespVO extends BaseDO {

    @Schema(description = "供应商ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10474")
    @ExcelProperty("供应商ID")
    private Long supplierId;

    @Schema(description = "供应商名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("供应商名称")
    private String supplierName;

    @Schema(description = "联系人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("联系人")
    private String contactPerson;

    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("联系电话")
    private String phone;

    @Schema(description = "供应商地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("供应商地址")
    private String address;

    @Schema(description = "资质证书路径")
    @ExcelProperty("资质证书路径")
    private String qualification;

    @Schema(description = "资质有效期")
    @ExcelProperty("资质有效期")
    private LocalDate qualificationExpire;

    @Schema(description = "信用等级 0一般 1良好 2优秀")
    @ExcelProperty("信用等级 0一般 1良好 2优秀")
    private String creditRating;

    @Schema(description = "状态 0正常 1暂停 2终止", example = "2")
    @ExcelProperty("状态 0正常 1暂停 2终止")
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

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

}