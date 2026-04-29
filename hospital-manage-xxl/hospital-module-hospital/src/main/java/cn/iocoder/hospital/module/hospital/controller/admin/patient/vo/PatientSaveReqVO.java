package cn.iocoder.hospital.module.hospital.controller.admin.patient.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 患者信息新增/修改 Request VO")
@Data
public class PatientSaveReqVO extends BaseDO {

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15466")
    private Long patientId;

    @Schema(description = "患者姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "患者姓名不能为空")
    private String patientName;

    @Schema(description = "性别 0女 1男 2未知", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "性别 0女 1男 2未知不能为空")
    private String gender;

    @Schema(description = "年龄", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "年龄不能为空")
    private Integer age;

    @Schema(description = "身份证号 加密存储", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "身份证号 加密存储不能为空")
    private String idCard;

    @Schema(description = "手机号 加密存储", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "手机号 加密存储不能为空")
    private String phone;

    @Schema(description = "家庭住址")
    private String address;

    @Schema(description = "过敏史")
    private String allergyHistory;

    @Schema(description = "既往病史")
    private String pastMedicalHistory;

    @Schema(description = "患者类型 0普通 1慢病 2高危", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "患者类型 0普通 1慢病 2高危不能为空")
    private String patientType;

    @Schema(description = "状态 0正常 1注销", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "状态 0正常 1注销不能为空")
    private String status;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}