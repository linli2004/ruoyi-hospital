package cn.iocoder.hospital.module.hospital.controller.admin.patientfollow.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 患者随访 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PatientFollowRespVO extends BaseDO {

    @Schema(description = "随访ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15868")
    @ExcelProperty("随访ID")
    private Long followId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8462")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "随访时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("随访时间")
    private LocalDateTime followTime;

    @Schema(description = "随访类型 0电话 1上门 2线上", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("随访类型 0电话 1上门 2线上")
    private String followType;

    @Schema(description = "随访内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("随访内容")
    private String followContent;

    @Schema(description = "下次随访时间")
    @ExcelProperty("下次随访时间")
    private LocalDateTime nextFollowTime;

    @Schema(description = "随访人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24827")
    @ExcelProperty("随访人员ID")
    private Long followUserId;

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