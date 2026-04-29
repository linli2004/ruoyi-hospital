package cn.iocoder.hospital.module.hospital.controller.admin.patient.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.hospital.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 患者信息分页 Request VO")
@Data
public class PatientPageReqVO extends PageParam {

    @Schema(description = "患者姓名", example = "赵六")
    private String patientName;

    @Schema(description = "性别 0女 1男 2未知")
    private String gender;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "身份证号 加密存储")
    private String idCard;

    @Schema(description = "手机号 加密存储")
    private String phone;

    @Schema(description = "家庭住址")
    private String address;

    @Schema(description = "过敏史")
    private String allergyHistory;

    @Schema(description = "既往病史")
    private String pastMedicalHistory;

    @Schema(description = "患者类型 0普通 1慢病 2高危", example = "1")
    private String patientType;

    @Schema(description = "状态 0正常 1注销", example = "1")
    private String status;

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