package cn.iocoder.hospital.module.hospital.controller.admin.inpatientdrugdelivery;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inpatientdrugdelivery.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientdrugdelivery.InpatientDrugDeliveryDO;
import cn.iocoder.hospital.module.hospital.service.inpatientdrugdelivery.InpatientDrugDeliveryService;

@Tag(name = "管理后台 - 住院发药")
@RestController
@RequestMapping("/hospital/inpatient-drug-delivery")
@Validated
public class InpatientDrugDeliveryController {

    @Resource
    private InpatientDrugDeliveryService inpatientDrugDeliveryService;

    @PostMapping("/create")
    @Operation(summary = "创建住院发药")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-drug-delivery:create')")
    public CommonResult<Long> createInpatientDrugDelivery(@Valid @RequestBody InpatientDrugDeliverySaveReqVO createReqVO) {
        return success(inpatientDrugDeliveryService.createInpatientDrugDelivery(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新住院发药")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-drug-delivery:update')")
    public CommonResult<Boolean> updateInpatientDrugDelivery(@Valid @RequestBody InpatientDrugDeliverySaveReqVO updateReqVO) {
        inpatientDrugDeliveryService.updateInpatientDrugDelivery(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除住院发药")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-drug-delivery:delete')")
    public CommonResult<Boolean> deleteInpatientDrugDelivery(@RequestParam("id") Long id) {
        inpatientDrugDeliveryService.deleteInpatientDrugDelivery(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除住院发药")
                @PreAuthorize("@ss.hasPermission('hospital:inpatient-drug-delivery:delete')")
    public CommonResult<Boolean> deleteInpatientDrugDeliveryList(@RequestParam("ids") List<Long> ids) {
        inpatientDrugDeliveryService.deleteInpatientDrugDeliveryListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得住院发药")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-drug-delivery:query')")
    public CommonResult<InpatientDrugDeliveryRespVO> getInpatientDrugDelivery(@RequestParam("id") Long id) {
        InpatientDrugDeliveryDO inpatientDrugDelivery = inpatientDrugDeliveryService.getInpatientDrugDelivery(id);
        return success(BeanUtils.toBean(inpatientDrugDelivery, InpatientDrugDeliveryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得住院发药分页")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-drug-delivery:query')")
    public CommonResult<PageResult<InpatientDrugDeliveryRespVO>> getInpatientDrugDeliveryPage(@Valid InpatientDrugDeliveryPageReqVO pageReqVO) {
        PageResult<InpatientDrugDeliveryDO> pageResult = inpatientDrugDeliveryService.getInpatientDrugDeliveryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InpatientDrugDeliveryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出住院发药 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-drug-delivery:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInpatientDrugDeliveryExcel(@Valid InpatientDrugDeliveryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InpatientDrugDeliveryDO> list = inpatientDrugDeliveryService.getInpatientDrugDeliveryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "住院发药.xls", "数据", InpatientDrugDeliveryRespVO.class,
                        BeanUtils.toBean(list, InpatientDrugDeliveryRespVO.class));
    }

}