package cn.iocoder.hospital.module.hospital.controller.admin.hospitalbed.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 病床新增/修改 Request VO")
@Data
public class HospitalBedSaveReqVO extends BaseDO {

    @Schema(description = "病床ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18649")
    private Long bedId;

    @Schema(description = "科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19147")
    @NotNull(message = "科室ID不能为空")
    private Long deptId;

    @Schema(description = "病床编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "病床编号不能为空")
    private String bedNo;

    @Schema(description = "病床类型 0普通 1重症 2VIP", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "病床类型 0普通 1重症 2VIP不能为空")
    private String bedType;

    @Schema(description = "病床单价 每日", requiredMode = Schema.RequiredMode.REQUIRED, example = "21122")
    @NotNull(message = "病床单价 每日不能为空")
    private BigDecimal bedPrice;

    @Schema(description = "状态 0空闲 1占用 2消毒 3维修", example = "2")
    private String status;

    @Schema(description = "当前患者ID", example = "31149")
    private Long currentPatientId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}