package cn.iocoder.hospital.module.hospital.controller.admin.druginbound;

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

import cn.iocoder.hospital.module.hospital.controller.admin.druginbound.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.druginbound.DrugInboundDO;
import cn.iocoder.hospital.module.hospital.service.druginbound.DrugInboundService;

@Tag(name = "管理后台 - 药品入库")
@RestController
@RequestMapping("/hospital/drug-inbound")
@Validated
public class DrugInboundController {

    @Resource
    private DrugInboundService drugInboundService;

    @PostMapping("/create")
    @Operation(summary = "创建药品入库")
    @PreAuthorize("@ss.hasPermission('hospital:drug-inbound:create')")
    public CommonResult<Long> createDrugInbound(@Valid @RequestBody DrugInboundSaveReqVO createReqVO) {
        return success(drugInboundService.createDrugInbound(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新药品入库")
    @PreAuthorize("@ss.hasPermission('hospital:drug-inbound:update')")
    public CommonResult<Boolean> updateDrugInbound(@Valid @RequestBody DrugInboundSaveReqVO updateReqVO) {
        drugInboundService.updateDrugInbound(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除药品入库")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:drug-inbound:delete')")
    public CommonResult<Boolean> deleteDrugInbound(@RequestParam("id") Long id) {
        drugInboundService.deleteDrugInbound(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除药品入库")
                @PreAuthorize("@ss.hasPermission('hospital:drug-inbound:delete')")
    public CommonResult<Boolean> deleteDrugInboundList(@RequestParam("ids") List<Long> ids) {
        drugInboundService.deleteDrugInboundListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得药品入库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:drug-inbound:query')")
    public CommonResult<DrugInboundRespVO> getDrugInbound(@RequestParam("id") Long id) {
        DrugInboundDO drugInbound = drugInboundService.getDrugInbound(id);
        return success(BeanUtils.toBean(drugInbound, DrugInboundRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得药品入库分页")
    @PreAuthorize("@ss.hasPermission('hospital:drug-inbound:query')")
    public CommonResult<PageResult<DrugInboundRespVO>> getDrugInboundPage(@Valid DrugInboundPageReqVO pageReqVO) {
        PageResult<DrugInboundDO> pageResult = drugInboundService.getDrugInboundPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DrugInboundRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出药品入库 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:drug-inbound:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDrugInboundExcel(@Valid DrugInboundPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DrugInboundDO> list = drugInboundService.getDrugInboundPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "药品入库.xls", "数据", DrugInboundRespVO.class,
                        BeanUtils.toBean(list, DrugInboundRespVO.class));
    }

}