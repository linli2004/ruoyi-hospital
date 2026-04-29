package cn.iocoder.hospital.module.hospital.controller.admin.supplier.vo;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 供应商分页 Request VO")
@Data
public class SupplierPageReqVO extends PageParam {

    @Schema(description = "供应商名称", example = "赵六")
    private String supplierName;

    @Schema(description = "联系人")
    private String contactPerson;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "供应商地址")
    private String address;

    @Schema(description = "资质证书路径")
    private String qualification;

    @Schema(description = "资质有效期")
    private LocalDate qualificationExpire;

    @Schema(description = "信用等级 0一般 1良好 2优秀")
    private String creditRating;

    @Schema(description = "状态 0正常 1暂停 2终止", example = "2")
    private String status;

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