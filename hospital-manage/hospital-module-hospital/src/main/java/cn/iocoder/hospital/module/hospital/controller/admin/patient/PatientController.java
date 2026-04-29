package cn.iocoder.hospital.module.hospital.controller.admin.patient;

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

import cn.iocoder.hospital.module.hospital.controller.admin.patient.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.patient.PatientDO;
import cn.iocoder.hospital.module.hospital.service.patient.PatientService;

@Tag(name = "管理后台 - 患者信息")
@RestController
@RequestMapping("/hospital/patient")
@Validated
public class PatientController {

    @Resource
    private PatientService patientService;

    @PostMapping("/create")
    @Operation(summary = "创建患者信息")
    @PreAuthorize("@ss.hasPermission('hospital:patient:create')")
    public CommonResult<Long> createPatient(@Valid @RequestBody PatientSaveReqVO createReqVO) {
        return success(patientService.createPatient(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新患者信息")
    @PreAuthorize("@ss.hasPermission('hospital:patient:update')")
    public CommonResult<Boolean> updatePatient(@Valid @RequestBody PatientSaveReqVO updateReqVO) {
        patientService.updatePatient(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除患者信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:patient:delete')")
    public CommonResult<Boolean> deletePatient(@RequestParam("id") Long id) {
        patientService.deletePatient(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除患者信息")
                @PreAuthorize("@ss.hasPermission('hospital:patient:delete')")
    public CommonResult<Boolean> deletePatientList(@RequestParam("ids") List<Long> ids) {
        patientService.deletePatientListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得患者信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:patient:query')")
    public CommonResult<PatientRespVO> getPatient(@RequestParam("id") Long id) {
        PatientDO patient = patientService.getPatient(id);
        return success(BeanUtils.toBean(patient, PatientRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得患者信息分页")
    @PreAuthorize("@ss.hasPermission('hospital:patient:query')")
    public CommonResult<PageResult<PatientRespVO>> getPatientPage(@Valid PatientPageReqVO pageReqVO) {
        PageResult<PatientDO> pageResult = patientService.getPatientPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PatientRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出患者信息 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:patient:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPatientExcel(@Valid PatientPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PatientDO> list = patientService.getPatientPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "患者信息.xls", "数据", PatientRespVO.class,
                        BeanUtils.toBean(list, PatientRespVO.class));
    }

}