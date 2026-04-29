package cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionreport.InspectionReportDO;
import cn.iocoder.hospital.module.hospital.service.inspectionreport.InspectionReportService;

@Tag(name = "管理后台 - 检验报告")
@RestController
@RequestMapping("/hospital/inspection-report")
@Validated
public class InspectionReportController {

    @Resource
    private InspectionReportService inspectionReportService;

    @PostMapping("/create")
    @Operation(summary = "创建检验报告")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-report:create')")
    public CommonResult<Long> createInspectionReport(@Valid @RequestBody InspectionReportSaveReqVO createReqVO) {
        return success(inspectionReportService.createInspectionReport(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新检验报告")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-report:update')")
    public CommonResult<Boolean> updateInspectionReport(@Valid @RequestBody InspectionReportSaveReqVO updateReqVO) {
        inspectionReportService.updateInspectionReport(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除检验报告")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inspection-report:delete')")
    public CommonResult<Boolean> deleteInspectionReport(@RequestParam("id") Long id) {
        inspectionReportService.deleteInspectionReport(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除检验报告")
                @PreAuthorize("@ss.hasPermission('hospital:inspection-report:delete')")
    public CommonResult<Boolean> deleteInspectionReportList(@RequestParam("ids") List<Long> ids) {
        inspectionReportService.deleteInspectionReportListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得检验报告")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-report:query')")
    public CommonResult<InspectionReportRespVO> getInspectionReport(@RequestParam("id") Long id) {
        InspectionReportDO inspectionReport = inspectionReportService.getInspectionReport(id);
        return success(BeanUtils.toBean(inspectionReport, InspectionReportRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得检验报告分页")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-report:query')")
    public CommonResult<PageResult<InspectionReportRespVO>> getInspectionReportPage(@Valid InspectionReportPageReqVO pageReqVO) {
        PageResult<InspectionReportDO> pageResult = inspectionReportService.getInspectionReportPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InspectionReportRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出检验报告 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-report:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInspectionReportExcel(@Valid InspectionReportPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InspectionReportDO> list = inspectionReportService.getInspectionReportPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "检验报告.xls", "数据", InspectionReportRespVO.class,
                        BeanUtils.toBean(list, InspectionReportRespVO.class));
    }

}