package cn.iocoder.hospital.module.hospital.controller.admin.inpatientnursingrecord;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inpatientnursingrecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientnursingrecord.InpatientNursingRecordDO;
import cn.iocoder.hospital.module.hospital.service.inpatientnursingrecord.InpatientNursingRecordService;

@Tag(name = "管理后台 - 住院护理记录")
@RestController
@RequestMapping("/hospital/inpatient-nursing-record")
@Validated
public class InpatientNursingRecordController {

    @Resource
    private InpatientNursingRecordService inpatientNursingRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建住院护理记录")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-nursing-record:create')")
    public CommonResult<Long> createInpatientNursingRecord(@Valid @RequestBody InpatientNursingRecordSaveReqVO createReqVO) {
        return success(inpatientNursingRecordService.createInpatientNursingRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新住院护理记录")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-nursing-record:update')")
    public CommonResult<Boolean> updateInpatientNursingRecord(@Valid @RequestBody InpatientNursingRecordSaveReqVO updateReqVO) {
        inpatientNursingRecordService.updateInpatientNursingRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除住院护理记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-nursing-record:delete')")
    public CommonResult<Boolean> deleteInpatientNursingRecord(@RequestParam("id") Long id) {
        inpatientNursingRecordService.deleteInpatientNursingRecord(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除住院护理记录")
                @PreAuthorize("@ss.hasPermission('hospital:inpatient-nursing-record:delete')")
    public CommonResult<Boolean> deleteInpatientNursingRecordList(@RequestParam("ids") List<Long> ids) {
        inpatientNursingRecordService.deleteInpatientNursingRecordListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得住院护理记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-nursing-record:query')")
    public CommonResult<InpatientNursingRecordRespVO> getInpatientNursingRecord(@RequestParam("id") Long id) {
        InpatientNursingRecordDO inpatientNursingRecord = inpatientNursingRecordService.getInpatientNursingRecord(id);
        return success(BeanUtils.toBean(inpatientNursingRecord, InpatientNursingRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得住院护理记录分页")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-nursing-record:query')")
    public CommonResult<PageResult<InpatientNursingRecordRespVO>> getInpatientNursingRecordPage(@Valid InpatientNursingRecordPageReqVO pageReqVO) {
        PageResult<InpatientNursingRecordDO> pageResult = inpatientNursingRecordService.getInpatientNursingRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InpatientNursingRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出住院护理记录 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-nursing-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInpatientNursingRecordExcel(@Valid InpatientNursingRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InpatientNursingRecordDO> list = inpatientNursingRecordService.getInpatientNursingRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "住院护理记录.xls", "数据", InpatientNursingRecordRespVO.class,
                        BeanUtils.toBean(list, InpatientNursingRecordRespVO.class));
    }

}