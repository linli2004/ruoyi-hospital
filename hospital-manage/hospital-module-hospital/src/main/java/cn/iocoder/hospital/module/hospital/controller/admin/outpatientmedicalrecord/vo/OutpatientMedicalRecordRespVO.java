package cn.iocoder.hospital.module.hospital.controller.admin.outpatientmedicalrecord.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 门诊病历 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OutpatientMedicalRecordRespVO extends BaseDO {

    @Schema(description = "病历ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17136")
    @ExcelProperty("病历ID")
    private Long medicalRecordId;

    @Schema(description = "挂号ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21867")
    @ExcelProperty("挂号ID")
    private Long registrationId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "228")
    @ExcelProperty("患者ID")
    private Long patientId;

    @Schema(description = "医生ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3439")
    @ExcelProperty("医生ID")
    private Long doctorId;

    @Schema(description = "主诉", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("主诉")
    private String mainComplaint;

    @Schema(description = "现病史", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("现病史")
    private String presentIllness;

    @Schema(description = "既往史")
    @ExcelProperty("既往史")
    private String pastIllness;

    @Schema(description = "体格检查", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("体格检查")
    private String physicalExamination;

    @Schema(description = "诊断结果", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("诊断结果")
    private String diagnosisResult;

    @Schema(description = "疾病编码 ICD-10")
    @ExcelProperty("疾病编码 ICD-10")
    private String diagnosisCode;

    @Schema(description = "治疗建议")
    @ExcelProperty("治疗建议")
    private String treatmentSuggest;

    @Schema(description = "复诊时间")
    @ExcelProperty("复诊时间")
    private LocalDateTime revisitTime;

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