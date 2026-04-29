package cn.iocoder.hospital.module.hospital.controller.admin.drugscrap;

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

import cn.iocoder.hospital.module.hospital.controller.admin.drugscrap.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drugscrap.DrugScrapDO;
import cn.iocoder.hospital.module.hospital.service.drugscrap.DrugScrapService;

@Tag(name = "管理后台 - 药品报废")
@RestController
@RequestMapping("/hospital/drug-scrap")
@Validated
public class DrugScrapController {

    @Resource
    private DrugScrapService drugScrapService;

    @PostMapping("/create")
    @Operation(summary = "创建药品报废")
    @PreAuthorize("@ss.hasPermission('hospital:drug-scrap:create')")
    public CommonResult<Long> createDrugScrap(@Valid @RequestBody DrugScrapSaveReqVO createReqVO) {
        return success(drugScrapService.createDrugScrap(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新药品报废")
    @PreAuthorize("@ss.hasPermission('hospital:drug-scrap:update')")
    public CommonResult<Boolean> updateDrugScrap(@Valid @RequestBody DrugScrapSaveReqVO updateReqVO) {
        drugScrapService.updateDrugScrap(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除药品报废")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:drug-scrap:delete')")
    public CommonResult<Boolean> deleteDrugScrap(@RequestParam("id") Long id) {
        drugScrapService.deleteDrugScrap(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除药品报废")
                @PreAuthorize("@ss.hasPermission('hospital:drug-scrap:delete')")
    public CommonResult<Boolean> deleteDrugScrapList(@RequestParam("ids") List<Long> ids) {
        drugScrapService.deleteDrugScrapListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得药品报废")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:drug-scrap:query')")
    public CommonResult<DrugScrapRespVO> getDrugScrap(@RequestParam("id") Long id) {
        DrugScrapDO drugScrap = drugScrapService.getDrugScrap(id);
        return success(BeanUtils.toBean(drugScrap, DrugScrapRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得药品报废分页")
    @PreAuthorize("@ss.hasPermission('hospital:drug-scrap:query')")
    public CommonResult<PageResult<DrugScrapRespVO>> getDrugScrapPage(@Valid DrugScrapPageReqVO pageReqVO) {
        PageResult<DrugScrapDO> pageResult = drugScrapService.getDrugScrapPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DrugScrapRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出药品报废 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:drug-scrap:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDrugScrapExcel(@Valid DrugScrapPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DrugScrapDO> list = drugScrapService.getDrugScrapPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "药品报废.xls", "数据", DrugScrapRespVO.class,
                        BeanUtils.toBean(list, DrugScrapRespVO.class));
    }

}