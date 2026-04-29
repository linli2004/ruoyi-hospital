package cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 检验报告新增/修改 Request VO")
@Data
public class InspectionReportSaveReqVO extends BaseDO {

    @Schema(description = "报告ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5590")
    private Long reportId;

    @Schema(description = "申请单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11061")
    @NotNull(message = "申请单ID不能为空")
    private Long applyId;

    @Schema(description = "患者ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6123")
    @NotNull(message = "患者ID不能为空")
    private Long patientId;

    @Schema(description = "检验项目ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5842")
    @NotNull(message = "检验项目ID不能为空")
    private Long itemId;

    @Schema(description = "检验项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "检验项目名称不能为空")
    private String itemName;

    @Schema(description = "检验结果", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "检验结果不能为空")
    private String inspectionResult;

    @Schema(description = "参考范围")
    private String referenceRange;

    @Schema(description = "结果说明")
    private String resultDesc;

    @Schema(description = "报告时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "报告时间不能为空")
    private LocalDateTime reportTime;

    @Schema(description = "审核人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2122")
    @NotNull(message = "审核人员ID不能为空")
    private Long checkUserId;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}