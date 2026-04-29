package cn.iocoder.hospital.module.hospital.controller.admin.outpatientmedicalrecord.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 门诊病历新增/修改 Request VO")
@Data
public class OutpatientMedicalRecordSaveReqVO extends BaseDO {

    @Schema(description = "病历ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17136")
    private Long medicalRecordId;

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21867")
    @NotNull(message = "挂号ID不能为空")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "228")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3439")
    @NotNull(message = "医生ID不能为空")
    private Long doctorId;

    @Schema(description = "主诉", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "主诉不能为空")
    private String mainComplaint;

    @Schema(description = "现病史", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "现病史不能为空")
    private String presentIllness;

    @Schema(description = "既往史")
    private String pastIllness;

    @Schema(description = "体格检查", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "体格检查不能为空")
    private String physicalExamination;

    @Schema(description = "诊断结果", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "诊断结果不能为空")
    private String diagnosisResult;

    @Schema(description = "疾病编码 ICD-10")
    private String diagnosisCode;

    @Schema(description = "治疗建议")
    private String treatmentSuggest;

    @Schema(description = "复诊时间")
    private LocalDateTime revisitTime;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}