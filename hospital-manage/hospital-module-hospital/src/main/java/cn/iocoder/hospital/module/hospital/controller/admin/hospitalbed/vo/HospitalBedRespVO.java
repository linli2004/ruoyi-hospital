package cn.iocoder.hospital.module.hospital.controller.admin.hospitalbed.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 病床 Response VO")
@Data
@ExcelIgnoreUnannotated
public class HospitalBedRespVO extends BaseDO {

    @Schema(description = "病床ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18649")
    @ExcelProperty("病床ID")
    private Long bedId;

    @Schema(description = "科室ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19147")
    @ExcelProperty("科室ID")
    private Long deptId;

    @Schema(description = "病床编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("病床编号")
    private String bedNo;

    @Schema(description = "病床类型 0普通 1重症 2VIP", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("病床类型 0普通 1重症 2VIP")
    private String bedType;

    @Schema(description = "病床单价 每日", requiredMode = Schema.RequiredMode.REQUIRED, example = "21122")
    @ExcelProperty("病床单价 每日")
    private BigDecimal bedPrice;

    @Schema(description = "状态 0空闲 1占用 2消毒 3维修", example = "2")
    @ExcelProperty("状态 0空闲 1占用 2消毒 3维修")
    private String status;

    @Schema(description = "当前患者ID", example = "31149")
    @ExcelProperty("当前患者ID")
    private Long currentPatientId;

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