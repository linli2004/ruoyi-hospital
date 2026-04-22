package cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientadvice.InpatientAdviceDO;
import cn.iocoder.hospital.module.hospital.service.inpatientadvice.InpatientAdviceService;

@Tag(name = "管理后台 - 住院医嘱")
@RestController
@RequestMapping("/hospital/inpatient-advice")
@Validated
public class InpatientAdviceController {

    @Resource
    private InpatientAdviceService inpatientAdviceService;

    @PostMapping("/create")
    @Operation(summary = "创建住院医嘱")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-advice:create')")
    public CommonResult<Long> createInpatientAdvice(@Valid @RequestBody InpatientAdviceSaveReqVO createReqVO) {
        return success(inpatientAdviceService.createInpatientAdvice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新住院医嘱")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-advice:update')")
    public CommonResult<Boolean> updateInpatientAdvice(@Valid @RequestBody InpatientAdviceSaveReqVO updateReqVO) {
        inpatientAdviceService.updateInpatientAdvice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除住院医嘱")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-advice:delete')")
    public CommonResult<Boolean> deleteInpatientAdvice(@RequestParam("id") Long id) {
        inpatientAdviceService.deleteInpatientAdvice(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除住院医嘱")
                @PreAuthorize("@ss.hasPermission('hospital:inpatient-advice:delete')")
    public CommonResult<Boolean> deleteInpatientAdviceList(@RequestParam("ids") List<Long> ids) {
        inpatientAdviceService.deleteInpatientAdviceListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得住院医嘱")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-advice:query')")
    public CommonResult<InpatientAdviceRespVO> getInpatientAdvice(@RequestParam("id") Long id) {
        InpatientAdviceDO inpatientAdvice = inpatientAdviceService.getInpatientAdvice(id);
        return success(BeanUtils.toBean(inpatientAdvice, InpatientAdviceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得住院医嘱分页")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-advice:query')")
    public CommonResult<PageResult<InpatientAdviceRespVO>> getInpatientAdvicePage(@Valid InpatientAdvicePageReqVO pageReqVO) {
        PageResult<InpatientAdviceDO> pageResult = inpatientAdviceService.getInpatientAdvicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InpatientAdviceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出住院医嘱 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-advice:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInpatientAdviceExcel(@Valid InpatientAdvicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InpatientAdviceDO> list = inpatientAdviceService.getInpatientAdvicePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "住院医嘱.xls", "数据", InpatientAdviceRespVO.class,
                        BeanUtils.toBean(list, InpatientAdviceRespVO.class));
    }

}