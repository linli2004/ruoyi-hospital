package cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem;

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

import cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescriptionitem.OutpatientPrescriptionItemDO;
import cn.iocoder.hospital.module.hospital.service.outpatientprescriptionitem.OutpatientPrescriptionItemService;

@Tag(name = "管理后台 - 处方明细")
@RestController
@RequestMapping("/hospital/outpatient-prescription-item")
@Validated
public class OutpatientPrescriptionItemController {

    @Resource
    private OutpatientPrescriptionItemService outpatientPrescriptionItemService;

    @PostMapping("/create")
    @Operation(summary = "创建处方明细")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription-item:create')")
    public CommonResult<Long> createOutpatientPrescriptionItem(@Valid @RequestBody OutpatientPrescriptionItemSaveReqVO createReqVO) {
        return success(outpatientPrescriptionItemService.createOutpatientPrescriptionItem(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新处方明细")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription-item:update')")
    public CommonResult<Boolean> updateOutpatientPrescriptionItem(@Valid @RequestBody OutpatientPrescriptionItemSaveReqVO updateReqVO) {
        outpatientPrescriptionItemService.updateOutpatientPrescriptionItem(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除处方明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription-item:delete')")
    public CommonResult<Boolean> deleteOutpatientPrescriptionItem(@RequestParam("id") Long id) {
        outpatientPrescriptionItemService.deleteOutpatientPrescriptionItem(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除处方明细")
                @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription-item:delete')")
    public CommonResult<Boolean> deleteOutpatientPrescriptionItemList(@RequestParam("ids") List<Long> ids) {
        outpatientPrescriptionItemService.deleteOutpatientPrescriptionItemListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得处方明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription-item:query')")
    public CommonResult<OutpatientPrescriptionItemRespVO> getOutpatientPrescriptionItem(@RequestParam("id") Long id) {
        OutpatientPrescriptionItemDO outpatientPrescriptionItem = outpatientPrescriptionItemService.getOutpatientPrescriptionItem(id);
        return success(BeanUtils.toBean(outpatientPrescriptionItem, OutpatientPrescriptionItemRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得处方明细分页")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription-item:query')")
    public CommonResult<PageResult<OutpatientPrescriptionItemRespVO>> getOutpatientPrescriptionItemPage(@Valid OutpatientPrescriptionItemPageReqVO pageReqVO) {
        PageResult<OutpatientPrescriptionItemDO> pageResult = outpatientPrescriptionItemService.getOutpatientPrescriptionItemPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OutpatientPrescriptionItemRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出处方明细 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-prescription-item:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOutpatientPrescriptionItemExcel(@Valid OutpatientPrescriptionItemPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OutpatientPrescriptionItemDO> list = outpatientPrescriptionItemService.getOutpatientPrescriptionItemPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "处方明细.xls", "数据", OutpatientPrescriptionItemRespVO.class,
                        BeanUtils.toBean(list, OutpatientPrescriptionItemRespVO.class));
    }

}