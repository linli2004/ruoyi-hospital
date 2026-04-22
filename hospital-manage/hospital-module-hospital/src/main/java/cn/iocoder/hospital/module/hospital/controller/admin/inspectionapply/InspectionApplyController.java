package cn.iocoder.hospital.module.hospital.controller.admin.inspectionapply;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.CommonResult;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;
import static cn.iocoder.hospital.framework.common.pojo.CommonResult.success;

import cn.iocoder.hospital.framework.excel.core.util.ExcelUtils;

import cn.iocoder.hospital.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.hospital.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.hospital.module.hospital.controller.admin.inspectionapply.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionapply.InspectionApplyDO;
import cn.iocoder.hospital.module.hospital.service.inspectionapply.InspectionApplyService;

@Tag(name = "管理后台 - 检验申请")
@RestController
@RequestMapping("/hospital/inspection-apply")
@Validated
public class InspectionApplyController {

    @Resource
    private InspectionApplyService inspectionApplyService;

    @PostMapping("/create")
    @Operation(summary = "创建检验申请")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-apply:create')")
    public CommonResult<Long> createInspectionApply(@Valid @RequestBody InspectionApplySaveReqVO createReqVO) {
        return success(inspectionApplyService.createInspectionApply(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新检验申请")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-apply:update')")
    public CommonResult<Boolean> updateInspectionApply(@Valid @RequestBody InspectionApplySaveReqVO updateReqVO) {
        inspectionApplyService.updateInspectionApply(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除检验申请")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inspection-apply:delete')")
    public CommonResult<Boolean> deleteInspectionApply(@RequestParam("id") Long id) {
        inspectionApplyService.deleteInspectionApply(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除检验申请")
                @PreAuthorize("@ss.hasPermission('hospital:inspection-apply:delete')")
    public CommonResult<Boolean> deleteInspectionApplyList(@RequestParam("ids") List<Long> ids) {
        inspectionApplyService.deleteInspectionApplyListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得检验申请")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-apply:query')")
    public CommonResult<InspectionApplyRespVO> getInspectionApply(@RequestParam("id") Long id) {
        InspectionApplyDO inspectionApply = inspectionApplyService.getInspectionApply(id);
        return success(BeanUtils.toBean(inspectionApply, InspectionApplyRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得检验申请分页")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-apply:query')")
    public CommonResult<PageResult<InspectionApplyRespVO>> getInspectionApplyPage(@Valid InspectionApplyPageReqVO pageReqVO) {
        PageResult<InspectionApplyDO> pageResult = inspectionApplyService.getInspectionApplyPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InspectionApplyRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出检验申请 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-apply:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInspectionApplyExcel(@Valid InspectionApplyPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InspectionApplyDO> list = inspectionApplyService.getInspectionApplyPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "检验申请.xls", "数据", InspectionApplyRespVO.class,
                        BeanUtils.toBean(list, InspectionApplyRespVO.class));
    }

}