package cn.iocoder.hospital.module.hospital.controller.admin.outpatientmedicalrecord.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 门诊病历分页 Request VO")
@Data
public class OutpatientMedicalRecordPageReqVO extends PageParam {

    @Schema(description = "挂号ID", example = "21867")
    private Long registrationId;

    @Schema(description = "患者ID", example = "228")
    private Long patientId;

    @Schema(description = "医生ID", example = "3439")
    private Long doctorId;

    @Schema(description = "主诉")
    private String mainComplaint;

    @Schema(description = "现病史")
    private String presentIllness;

    @Schema(description = "既往史")
    private String pastIllness;

    @Schema(description = "体格检查")
    private String physicalExamination;

    @Schema(description = "诊断结果")
    private String diagnosisResult;

    @Schema(description = "疾病编码 ICD-10")
    private String diagnosisCode;

    @Schema(description = "治疗建议")
    private String treatmentSuggest;

    @Schema(description = "复诊时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] revisitTime;

    @Schema(description = "创建者")
    private String createBy;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}