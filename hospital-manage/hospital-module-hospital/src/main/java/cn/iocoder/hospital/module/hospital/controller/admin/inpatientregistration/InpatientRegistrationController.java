package cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientregistration.InpatientRegistrationDO;
import cn.iocoder.hospital.module.hospital.service.inpatientregistration.InpatientRegistrationService;

@Tag(name = "管理后台 - 住院登记")
@RestController
@RequestMapping("/hospital/inpatient-registration")
@Validated
public class InpatientRegistrationController {

    @Resource
    private InpatientRegistrationService inpatientRegistrationService;

    @PostMapping("/create")
    @Operation(summary = "创建住院登记")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-registration:create')")
    public CommonResult<Long> createInpatientRegistration(@Valid @RequestBody InpatientRegistrationSaveReqVO createReqVO) {
        return success(inpatientRegistrationService.createInpatientRegistration(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新住院登记")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-registration:update')")
    public CommonResult<Boolean> updateInpatientRegistration(@Valid @RequestBody InpatientRegistrationSaveReqVO updateReqVO) {
        inpatientRegistrationService.updateInpatientRegistration(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除住院登记")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-registration:delete')")
    public CommonResult<Boolean> deleteInpatientRegistration(@RequestParam("id") Long id) {
        inpatientRegistrationService.deleteInpatientRegistration(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除住院登记")
                @PreAuthorize("@ss.hasPermission('hospital:inpatient-registration:delete')")
    public CommonResult<Boolean> deleteInpatientRegistrationList(@RequestParam("ids") List<Long> ids) {
        inpatientRegistrationService.deleteInpatientRegistrationListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得住院登记")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-registration:query')")
    public CommonResult<InpatientRegistrationRespVO> getInpatientRegistration(@RequestParam("id") Long id) {
        InpatientRegistrationDO inpatientRegistration = inpatientRegistrationService.getInpatientRegistration(id);
        return success(BeanUtils.toBean(inpatientRegistration, InpatientRegistrationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得住院登记分页")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-registration:query')")
    public CommonResult<PageResult<InpatientRegistrationRespVO>> getInpatientRegistrationPage(@Valid InpatientRegistrationPageReqVO pageReqVO) {
        PageResult<InpatientRegistrationDO> pageResult = inpatientRegistrationService.getInpatientRegistrationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InpatientRegistrationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出住院登记 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-registration:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInpatientRegistrationExcel(@Valid InpatientRegistrationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InpatientRegistrationDO> list = inpatientRegistrationService.getInpatientRegistrationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "住院登记.xls", "数据", InpatientRegistrationRespVO.class,
                        BeanUtils.toBean(list, InpatientRegistrationRespVO.class));
    }

}