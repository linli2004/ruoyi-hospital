package cn.iocoder.hospital.module.hospital.controller.admin.supplier.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 供应商新增/修改 Request VO")
@Data
public class SupplierSaveReqVO extends BaseDO {

    @Schema(description = "供应商ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10474")
    private Long supplierId;

    @Schema(description = "供应商名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "供应商名称不能为空")
    private String supplierName;

    @Schema(description = "联系人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "联系人不能为空")
    private String contactPerson;

    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "联系电话不能为空")
    private String phone;

    @Schema(description = "供应商地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "供应商地址不能为空")
    private String address;

    @Schema(description = "资质证书路径")
    private String qualification;

    @Schema(description = "资质有效期")
    private LocalDate qualificationExpire;

    @Schema(description = "信用等级 0一般 1良好 2优秀")
    private String creditRating;

    @Schema(description = "状态 0正常 1暂停 2终止", example = "2")
    private String status;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}