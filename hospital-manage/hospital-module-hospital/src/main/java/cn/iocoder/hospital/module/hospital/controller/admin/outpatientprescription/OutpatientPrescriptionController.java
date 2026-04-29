package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescription;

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

import cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescription.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescription.OutpatientPrescriptionDO;
import cn.iocoder.hospital.module.hospital.service.outpatientprescription.OutpatientPrescriptionService;

@Tag(name = "管理后台 - 门诊处方")
@RestController
@RequestMapping("/hospital/outpatient-prescription")
@Validated
public class OutpatientPrescriptionController {

    @Resource
    private OutpatientPrescriptionService outpatientPrescriptionService;

    @PostMapping("/create")
    @Operation(summary = "创建门诊处方")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription:create')")
    public CommonResult<Long> createOutpatientPrescription(@Valid @RequestBody OutpatientPrescriptionSaveReqVO createReqVO) {
        return success(outpatientPrescriptionService.createOutpatientPrescription(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新门诊处方")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription:update')")
    public CommonResult<Boolean> updateOutpatientPrescription(@Valid @RequestBody OutpatientPrescriptionSaveReqVO updateReqVO) {
        outpatientPrescriptionService.updateOutpatientPrescription(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除门诊处方")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription:delete')")
    public CommonResult<Boolean> deleteOutpatientPrescription(@RequestParam("id") Long id) {
        outpatientPrescriptionService.deleteOutpatientPrescription(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除门诊处方")
                @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription:delete')")
    public CommonResult<Boolean> deleteOutpatientPrescriptionList(@RequestParam("ids") List<Long> ids) {
        outpatientPrescriptionService.deleteOutpatientPrescriptionListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得门诊处方")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription:query')")
    public CommonResult<OutpatientPrescriptionRespVO> getOutpatientPrescription(@RequestParam("id") Long id) {
        OutpatientPrescriptionDO outpatientPrescription = outpatientPrescriptionService.getOutpatientPrescription(id);
        return success(BeanUtils.toBean(outpatientPrescription, OutpatientPrescriptionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得门诊处方分页")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription:query')")
    public CommonResult<PageResult<OutpatientPrescriptionRespVO>> getOutpatientPrescriptionPage(@Valid OutpatientPrescriptionPageReqVO pageReqVO) {
        PageResult<OutpatientPrescriptionDO> pageResult = outpatientPrescriptionService.getOutpatientPrescriptionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OutpatientPrescriptionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出门诊处方 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOutpatientPrescriptionExcel(@Valid OutpatientPrescriptionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OutpatientPrescriptionDO> list = outpatientPrescriptionService.getOutpatientPrescriptionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "门诊处方.xls", "数据", OutpatientPrescriptionRespVO.class,
                        BeanUtils.toBean(list, OutpatientPrescriptionRespVO.class));
    }

}