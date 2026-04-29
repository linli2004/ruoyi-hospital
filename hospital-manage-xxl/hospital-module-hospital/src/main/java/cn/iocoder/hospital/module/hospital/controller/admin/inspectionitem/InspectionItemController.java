package cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionitem.InspectionItemDO;
import cn.iocoder.hospital.module.hospital.service.inspectionitem.InspectionItemService;

@Tag(name = "管理后台 - 检验项目")
@RestController
@RequestMapping("/hospital/inspection-item")
@Validated
public class InspectionItemController {

    @Resource
    private InspectionItemService inspectionItemService;

    @PostMapping("/create")
    @Operation(summary = "创建检验项目")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-item:create')")
    public CommonResult<Long> createInspectionItem(@Valid @RequestBody InspectionItemSaveReqVO createReqVO) {
        return success(inspectionItemService.createInspectionItem(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新检验项目")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-item:update')")
    public CommonResult<Boolean> updateInspectionItem(@Valid @RequestBody InspectionItemSaveReqVO updateReqVO) {
        inspectionItemService.updateInspectionItem(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除检验项目")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inspection-item:delete')")
    public CommonResult<Boolean> deleteInspectionItem(@RequestParam("id") Long id) {
        inspectionItemService.deleteInspectionItem(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除检验项目")
                @PreAuthorize("@ss.hasPermission('hospital:inspection-item:delete')")
    public CommonResult<Boolean> deleteInspectionItemList(@RequestParam("ids") List<Long> ids) {
        inspectionItemService.deleteInspectionItemListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得检验项目")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-item:query')")
    public CommonResult<InspectionItemRespVO> getInspectionItem(@RequestParam("id") Long id) {
        InspectionItemDO inspectionItem = inspectionItemService.getInspectionItem(id);
        return success(BeanUtils.toBean(inspectionItem, InspectionItemRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得检验项目分页")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-item:query')")
    public CommonResult<PageResult<InspectionItemRespVO>> getInspectionItemPage(@Valid InspectionItemPageReqVO pageReqVO) {
        PageResult<InspectionItemDO> pageResult = inspectionItemService.getInspectionItemPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InspectionItemRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出检验项目 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inspection-item:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInspectionItemExcel(@Valid InspectionItemPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InspectionItemDO> list = inspectionItemService.getInspectionItemPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "检验项目.xls", "数据", InspectionItemRespVO.class,
                        BeanUtils.toBean(list, InspectionItemRespVO.class));
    }

}