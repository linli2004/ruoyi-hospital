package cn.iocoder.hospital.module.hospital.controller.admin.patientfollow;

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

import cn.iocoder.hospital.module.hospital.controller.admin.patientfollow.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.patientfollow.PatientFollowDO;
import cn.iocoder.hospital.module.hospital.service.patientfollow.PatientFollowService;

@Tag(name = "管理后台 - 患者随访")
@RestController
@RequestMapping("/hospital/patient-follow")
@Validated
public class PatientFollowController {

    @Resource
    private PatientFollowService patientFollowService;

    @PostMapping("/create")
    @Operation(summary = "创建患者随访")
    @PreAuthorize("@ss.hasPermission('hospital:patient-follow:create')")
    public CommonResult<Long> createPatientFollow(@Valid @RequestBody PatientFollowSaveReqVO createReqVO) {
        return success(patientFollowService.createPatientFollow(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新患者随访")
    @PreAuthorize("@ss.hasPermission('hospital:patient-follow:update')")
    public CommonResult<Boolean> updatePatientFollow(@Valid @RequestBody PatientFollowSaveReqVO updateReqVO) {
        patientFollowService.updatePatientFollow(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除患者随访")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:patient-follow:delete')")
    public CommonResult<Boolean> deletePatientFollow(@RequestParam("id") Long id) {
        patientFollowService.deletePatientFollow(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除患者随访")
                @PreAuthorize("@ss.hasPermission('hospital:patient-follow:delete')")
    public CommonResult<Boolean> deletePatientFollowList(@RequestParam("ids") List<Long> ids) {
        patientFollowService.deletePatientFollowListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得患者随访")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:patient-follow:query')")
    public CommonResult<PatientFollowRespVO> getPatientFollow(@RequestParam("id") Long id) {
        PatientFollowDO patientFollow = patientFollowService.getPatientFollow(id);
        return success(BeanUtils.toBean(patientFollow, PatientFollowRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得患者随访分页")
    @PreAuthorize("@ss.hasPermission('hospital:patient-follow:query')")
    public CommonResult<PageResult<PatientFollowRespVO>> getPatientFollowPage(@Valid PatientFollowPageReqVO pageReqVO) {
        PageResult<PatientFollowDO> pageResult = patientFollowService.getPatientFollowPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PatientFollowRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出患者随访 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:patient-follow:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPatientFollowExcel(@Valid PatientFollowPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PatientFollowDO> list = patientFollowService.getPatientFollowPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "患者随访.xls", "数据", PatientFollowRespVO.class,
                        BeanUtils.toBean(list, PatientFollowRespVO.class));
    }

}