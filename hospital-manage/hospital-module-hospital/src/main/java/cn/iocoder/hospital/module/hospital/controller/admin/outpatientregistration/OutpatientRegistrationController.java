package cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration;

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

import cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientregistration.OutpatientRegistrationDO;
import cn.iocoder.hospital.module.hospital.service.outpatientregistration.OutpatientRegistrationService;

@Tag(name = "管理后台 - 门诊挂号")
@RestController
@RequestMapping("/hospital/outpatient-registration")
@Validated
public class OutpatientRegistrationController {

    @Resource
    private OutpatientRegistrationService outpatientRegistrationService;

    @PostMapping("/create")
    @Operation(summary = "创建门诊挂号")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-registration:create')")
    public CommonResult<Long> createOutpatientRegistration(@Valid @RequestBody OutpatientRegistrationSaveReqVO createReqVO) {
        return success(outpatientRegistrationService.createOutpatientRegistration(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新门诊挂号")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-registration:update')")
    public CommonResult<Boolean> updateOutpatientRegistration(@Valid @RequestBody OutpatientRegistrationSaveReqVO updateReqVO) {
        outpatientRegistrationService.updateOutpatientRegistration(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除门诊挂号")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-registration:delete')")
    public CommonResult<Boolean> deleteOutpatientRegistration(@RequestParam("id") Long id) {
        outpatientRegistrationService.deleteOutpatientRegistration(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除门诊挂号")
                @PreAuthorize("@ss.hasPermission('hospital:outpatient-registration:delete')")
    public CommonResult<Boolean> deleteOutpatientRegistrationList(@RequestParam("ids") List<Long> ids) {
        outpatientRegistrationService.deleteOutpatientRegistrationListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得门诊挂号")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-registration:query')")
    public CommonResult<OutpatientRegistrationRespVO> getOutpatientRegistration(@RequestParam("id") Long id) {
        OutpatientRegistrationDO outpatientRegistration = outpatientRegistrationService.getOutpatientRegistration(id);
        return success(BeanUtils.toBean(outpatientRegistration, OutpatientRegistrationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得门诊挂号分页")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-registration:query')")
    public CommonResult<PageResult<OutpatientRegistrationRespVO>> getOutpatientRegistrationPage(@Valid OutpatientRegistrationPageReqVO pageReqVO) {
        PageResult<OutpatientRegistrationDO> pageResult = outpatientRegistrationService.getOutpatientRegistrationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OutpatientRegistrationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出门诊挂号 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-registration:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOutpatientRegistrationExcel(@Valid OutpatientRegistrationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OutpatientRegistrationDO> list = outpatientRegistrationService.getOutpatientRegistrationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "门诊挂号.xls", "数据", OutpatientRegistrationRespVO.class,
                        BeanUtils.toBean(list, OutpatientRegistrationRespVO.class));
    }

}