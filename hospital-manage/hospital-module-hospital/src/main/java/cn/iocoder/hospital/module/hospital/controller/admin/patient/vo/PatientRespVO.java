package cn.iocoder.hospital.module.hospital.controller.admin.patient.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 患者信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PatientRespVO extends BaseDO {

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15466")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "患者姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("患者姓名")
    private String patientName;

    @Schema(description = "性别 0女 1男 2未知", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("性别 0女 1男 2未知")
    private String gender;

    @Schema(description = "年龄", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("年龄")
    private Integer age;

    @Schema(description = "身份证号 加密存储", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("身份证号 加密存储")
    private String idCard;

    @Schema(description = "手机号 加密存储", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("手机号 加密存储")
    private String phone;

    @Schema(description = "家庭住址")
    @ExcelProperty("家庭住址")
    private String address;

    @Schema(description = "过敏史")
    @ExcelProperty("过敏史")
    private String allergyHistory;

    @Schema(description = "既往病史")
    @ExcelProperty("既往病史")
    private String pastMedicalHistory;

    @Schema(description = "患者类型 0普通 1慢病 2高危", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("患者类型 0普通 1慢病 2高危")
    private String patientType;

    @Schema(description = "状态 0正常 1注销", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态 0正常 1注销")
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