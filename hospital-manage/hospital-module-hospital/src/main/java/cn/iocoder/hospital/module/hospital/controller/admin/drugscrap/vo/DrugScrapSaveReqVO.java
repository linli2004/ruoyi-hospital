package cn.iocoder.hospital.module.hospital.controller.admin.drugscrap.vo;

import cn.iocoder.hospital.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 药品报废新增/修改 Request VO")
@Data
public class DrugScrapSaveReqVO extends BaseDO {

    @Schema(description = "报废ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19008")
    private Long scrapId;

    @Schema(description = "报废单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "报废单号不能为空")
    private String scrapNo;

    @Schema(description = "药品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12272")
    @NotNull(message = "药品ID不能为空")
    private Long drugId;

    @Schema(description = "报废数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "报废数量不能为空")
    private Integer quantity;

    @Schema(description = "报废原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "不香")
    @NotEmpty(message = "报废原因不能为空")
    private String scrapReason;

    @Schema(description = "报废时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "报废时间不能为空")
    private LocalDateTime scrapTime;

    @Schema(description = "报废人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "16236")
    @NotNull(message = "报废人员ID不能为空")
    private Long scrapUserId;

    @Schema(description = "审批人员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6660")
    @NotNull(message = "审批人员ID不能为空")
    private Long approveUserId;

    @Schema(description = "审批时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "审批时间不能为空")
    private LocalDateTime approveTime;

    @Schema(description = "创建者", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "创建者不能为空")
    private String createBy;

    @Schema(description = "更新者")
    private String updateBy;

    @Schema(description = "备注", example = "随便")
    private String remark;

}