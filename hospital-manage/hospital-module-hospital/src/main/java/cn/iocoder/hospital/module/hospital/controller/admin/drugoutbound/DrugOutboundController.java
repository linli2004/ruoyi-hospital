package cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound;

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

import cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drugoutbound.DrugOutboundDO;
import cn.iocoder.hospital.module.hospital.service.drugoutbound.DrugOutboundService;

@Tag(name = "管理后台 - 药品出库")
@RestController
@RequestMapping("/hospital/drug-outbound")
@Validated
public class DrugOutboundController {

    @Resource
    private DrugOutboundService drugOutboundService;

    @PostMapping("/create")
    @Operation(summary = "创建药品出库")
    @PreAuthorize("@ss.hasPermission('hospital:drug-outbound:create')")
    public CommonResult<Long> createDrugOutbound(@Valid @RequestBody DrugOutboundSaveReqVO createReqVO) {
        return success(drugOutboundService.createDrugOutbound(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新药品出库")
    @PreAuthorize("@ss.hasPermission('hospital:drug-outbound:update')")
    public CommonResult<Boolean> updateDrugOutbound(@Valid @RequestBody DrugOutboundSaveReqVO updateReqVO) {
        drugOutboundService.updateDrugOutbound(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除药品出库")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:drug-outbound:delete')")
    public CommonResult<Boolean> deleteDrugOutbound(@RequestParam("id") Long id) {
        drugOutboundService.deleteDrugOutbound(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除药品出库")
                @PreAuthorize("@ss.hasPermission('hospital:drug-outbound:delete')")
    public CommonResult<Boolean> deleteDrugOutboundList(@RequestParam("ids") List<Long> ids) {
        drugOutboundService.deleteDrugOutboundListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得药品出库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:drug-outbound:query')")
    public CommonResult<DrugOutboundRespVO> getDrugOutbound(@RequestParam("id") Long id) {
        DrugOutboundDO drugOutbound = drugOutboundService.getDrugOutbound(id);
        return success(BeanUtils.toBean(drugOutbound, DrugOutboundRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得药品出库分页")
    @PreAuthorize("@ss.hasPermission('hospital:drug-outbound:query')")
    public CommonResult<PageResult<DrugOutboundRespVO>> getDrugOutboundPage(@Valid DrugOutboundPageReqVO pageReqVO) {
        PageResult<DrugOutboundDO> pageResult = drugOutboundService.getDrugOutboundPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DrugOutboundRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出药品出库 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:drug-outbound:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDrugOutboundExcel(@Valid DrugOutboundPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DrugOutboundDO> list = drugOutboundService.getDrugOutboundPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "药品出库.xls", "数据", DrugOutboundRespVO.class,
                        BeanUtils.toBean(list, DrugOutboundRespVO.class));
    }

}