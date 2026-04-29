package cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge;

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

import cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientcharge.OutpatientChargeDO;
import cn.iocoder.hospital.module.hospital.service.outpatientcharge.OutpatientChargeService;

@Tag(name = "管理后台 - 门诊收费")
@RestController
@RequestMapping("/hospital/outpatient-charge")
@Validated
public class OutpatientChargeController {

    @Resource
    private OutpatientChargeService outpatientChargeService;

    @PostMapping("/create")
    @Operation(summary = "创建门诊收费")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-charge:create')")
    public CommonResult<Long> createOutpatientCharge(@Valid @RequestBody OutpatientChargeSaveReqVO createReqVO) {
        return success(outpatientChargeService.createOutpatientCharge(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新门诊收费")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-charge:update')")
    public CommonResult<Boolean> updateOutpatientCharge(@Valid @RequestBody OutpatientChargeSaveReqVO updateReqVO) {
        outpatientChargeService.updateOutpatientCharge(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除门诊收费")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-charge:delete')")
    public CommonResult<Boolean> deleteOutpatientCharge(@RequestParam("id") Long id) {
        outpatientChargeService.deleteOutpatientCharge(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除门诊收费")
                @PreAuthorize("@ss.hasPermission('hospital:outpatient-charge:delete')")
    public CommonResult<Boolean> deleteOutpatientChargeList(@RequestParam("ids") List<Long> ids) {
        outpatientChargeService.deleteOutpatientChargeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得门诊收费")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-charge:query')")
    public CommonResult<OutpatientChargeRespVO> getOutpatientCharge(@RequestParam("id") Long id) {
        OutpatientChargeDO outpatientCharge = outpatientChargeService.getOutpatientCharge(id);
        return success(BeanUtils.toBean(outpatientCharge, OutpatientChargeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得门诊收费分页")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-charge:query')")
    public CommonResult<PageResult<OutpatientChargeRespVO>> getOutpatientChargePage(@Valid OutpatientChargePageReqVO pageReqVO) {
        PageResult<OutpatientChargeDO> pageResult = outpatientChargeService.getOutpatientChargePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OutpatientChargeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出门诊收费 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-charge:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOutpatientChargeExcel(@Valid OutpatientChargePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OutpatientChargeDO> list = outpatientChargeService.getOutpatientChargePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "门诊收费.xls", "数据", OutpatientChargeRespVO.class,
                        BeanUtils.toBean(list, OutpatientChargeRespVO.class));
    }

}