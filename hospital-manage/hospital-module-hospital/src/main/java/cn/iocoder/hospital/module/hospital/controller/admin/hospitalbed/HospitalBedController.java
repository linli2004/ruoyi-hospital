package cn.iocoder.hospital.module.hospital.controller.admin.hospitalbed;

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

import cn.iocoder.hospital.module.hospital.controller.admin.hospitalbed.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.hospitalbed.HospitalBedDO;
import cn.iocoder.hospital.module.hospital.service.hospitalbed.HospitalBedService;

@Tag(name = "管理后台 - 病床")
@RestController
@RequestMapping("/hospital/bed")
@Validated
public class HospitalBedController {

    @Resource
    private HospitalBedService bedService;

    @PostMapping("/create")
    @Operation(summary = "创建病床")
    @PreAuthorize("@ss.hasPermission('hospital:bed:create')")
    public CommonResult<Long> createBed(@Valid @RequestBody HospitalBedSaveReqVO createReqVO) {
        return success(bedService.createBed(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新病床")
    @PreAuthorize("@ss.hasPermission('hospital:bed:update')")
    public CommonResult<Boolean> updateBed(@Valid @RequestBody HospitalBedSaveReqVO updateReqVO) {
        bedService.updateBed(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除病床")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:bed:delete')")
    public CommonResult<Boolean> deleteBed(@RequestParam("id") Long id) {
        bedService.deleteBed(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除病床")
                @PreAuthorize("@ss.hasPermission('hospital:bed:delete')")
    public CommonResult<Boolean> deleteBedList(@RequestParam("ids") List<Long> ids) {
        bedService.deleteBedListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得病床")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:bed:query')")
    public CommonResult<HospitalBedRespVO> getBed(@RequestParam("id") Long id) {
        HospitalBedDO bed = bedService.getBed(id);
        return success(BeanUtils.toBean(bed, HospitalBedRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得病床分页")
    @PreAuthorize("@ss.hasPermission('hospital:bed:query')")
    public CommonResult<PageResult<HospitalBedRespVO>> getBedPage(@Valid HospitalBedPageReqVO pageReqVO) {
        PageResult<HospitalBedDO> pageResult = bedService.getBedPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, HospitalBedRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出病床 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:bed:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBedExcel(@Valid HospitalBedPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HospitalBedDO> list = bedService.getBedPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "病床.xls", "数据", HospitalBedRespVO.class,
                        BeanUtils.toBean(list, HospitalBedRespVO.class));
    }

}