package cn.iocoder.hospital.module.hospital.controller.admin.inpatientsettlement;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inpatientsettlement.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientsettlement.InpatientSettlementDO;
import cn.iocoder.hospital.module.hospital.service.inpatientsettlement.InpatientSettlementService;

@Tag(name = "管理后台 - 住院结算")
@RestController
@RequestMapping("/hospital/inpatient-settlement")
@Validated
public class InpatientSettlementController {

    @Resource
    private InpatientSettlementService inpatientSettlementService;

    @PostMapping("/create")
    @Operation(summary = "创建住院结算")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-settlement:create')")
    public CommonResult<Long> createInpatientSettlement(@Valid @RequestBody InpatientSettlementSaveReqVO createReqVO) {
        return success(inpatientSettlementService.createInpatientSettlement(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新住院结算")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-settlement:update')")
    public CommonResult<Boolean> updateInpatientSettlement(@Valid @RequestBody InpatientSettlementSaveReqVO updateReqVO) {
        inpatientSettlementService.updateInpatientSettlement(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除住院结算")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-settlement:delete')")
    public CommonResult<Boolean> deleteInpatientSettlement(@RequestParam("id") Long id) {
        inpatientSettlementService.deleteInpatientSettlement(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除住院结算")
                @PreAuthorize("@ss.hasPermission('hospital:inpatient-settlement:delete')")
    public CommonResult<Boolean> deleteInpatientSettlementList(@RequestParam("ids") List<Long> ids) {
        inpatientSettlementService.deleteInpatientSettlementListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得住院结算")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-settlement:query')")
    public CommonResult<InpatientSettlementRespVO> getInpatientSettlement(@RequestParam("id") Long id) {
        InpatientSettlementDO inpatientSettlement = inpatientSettlementService.getInpatientSettlement(id);
        return success(BeanUtils.toBean(inpatientSettlement, InpatientSettlementRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得住院结算分页")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-settlement:query')")
    public CommonResult<PageResult<InpatientSettlementRespVO>> getInpatientSettlementPage(@Valid InpatientSettlementPageReqVO pageReqVO) {
        PageResult<InpatientSettlementDO> pageResult = inpatientSettlementService.getInpatientSettlementPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InpatientSettlementRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出住院结算 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-settlement:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInpatientSettlementExcel(@Valid InpatientSettlementPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InpatientSettlementDO> list = inpatientSettlementService.getInpatientSettlementPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "住院结算.xls", "数据", InpatientSettlementRespVO.class,
                        BeanUtils.toBean(list, InpatientSettlementRespVO.class));
    }

}