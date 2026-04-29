package cn.iocoder.hospital.module.hospital.controller.admin.hospitalbed.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 病床分页 Request VO")
@Data
public class HospitalBedPageReqVO extends PageParam {

    @Schema(description = "科室ID", example = "19147")
    private Long deptId;

    @Schema(description = "病床编号")
    private String bedNo;

    @Schema(description = "病床类型 0普通 1重症 2VIP", example = "2")
    private String bedType;

    @Schema(description = "病床单价 每日", example = "21122")
    private BigDecimal bedPrice;

    @Schema(description = "状态 0空闲 1占用 2消毒 3维修", example = "2")
    private String status;

    @Schema(description = "当前患者ID", example = "31149")
    private Long currentPatientId;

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