package cn.iocoder.hospital.module.hospital.controller.admin.outpatientmedicalrecord;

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

import cn.iocoder.hospital.module.hospital.controller.admin.outpatientmedicalrecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientmedicalrecord.OutpatientMedicalRecordDO;
import cn.iocoder.hospital.module.hospital.service.outpatientmedicalrecord.OutpatientMedicalRecordService;

@Tag(name = "管理后台 - 门诊病历")
@RestController
@RequestMapping("/hospital/outpatient-medical-record")
@Validated
public class OutpatientMedicalRecordController {

    @Resource
    private OutpatientMedicalRecordService outpatientMedicalRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建门诊病历")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-medical-record:create')")
    public CommonResult<Long> createOutpatientMedicalRecord(@Valid @RequestBody OutpatientMedicalRecordSaveReqVO createReqVO) {
        return success(outpatientMedicalRecordService.createOutpatientMedicalRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新门诊病历")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-medical-record:update')")
    public CommonResult<Boolean> updateOutpatientMedicalRecord(@Valid @RequestBody OutpatientMedicalRecordSaveReqVO updateReqVO) {
        outpatientMedicalRecordService.updateOutpatientMedicalRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除门诊病历")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-medical-record:delete')")
    public CommonResult<Boolean> deleteOutpatientMedicalRecord(@RequestParam("id") Long id) {
        outpatientMedicalRecordService.deleteOutpatientMedicalRecord(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除门诊病历")
                @PreAuthorize("@ss.hasPermission('hospital:outpatient-medical-record:delete')")
    public CommonResult<Boolean> deleteOutpatientMedicalRecordList(@RequestParam("ids") List<Long> ids) {
        outpatientMedicalRecordService.deleteOutpatientMedicalRecordListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得门诊病历")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-medical-record:query')")
    public CommonResult<OutpatientMedicalRecordRespVO> getOutpatientMedicalRecord(@RequestParam("id") Long id) {
        OutpatientMedicalRecordDO outpatientMedicalRecord = outpatientMedicalRecordService.getOutpatientMedicalRecord(id);
        return success(BeanUtils.toBean(outpatientMedicalRecord, OutpatientMedicalRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得门诊病历分页")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-medical-record:query')")
    public CommonResult<PageResult<OutpatientMedicalRecordRespVO>> getOutpatientMedicalRecordPage(@Valid OutpatientMedicalRecordPageReqVO pageReqVO) {
        PageResult<OutpatientMedicalRecordDO> pageResult = outpatientMedicalRecordService.getOutpatientMedicalRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OutpatientMedicalRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出门诊病历 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:outpatient-medical-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOutpatientMedicalRecordExcel(@Valid OutpatientMedicalRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OutpatientMedicalRecordDO> list = outpatientMedicalRecordService.getOutpatientMedicalRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "门诊病历.xls", "数据", OutpatientMedicalRecordRespVO.class,
                        BeanUtils.toBean(list, OutpatientMedicalRecordRespVO.class));
    }

}