package cn.iocoder.hospital.module.hospital.controller.admin.inpatientcourserecord;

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

import cn.iocoder.hospital.module.hospital.controller.admin.inpatientcourserecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientcourserecord.InpatientCourseRecordDO;
import cn.iocoder.hospital.module.hospital.service.inpatientcourserecord.InpatientCourseRecordService;

@Tag(name = "管理后台 - 病程记录")
@RestController
@RequestMapping("/hospital/inpatient-course-record")
@Validated
public class InpatientCourseRecordController {

    @Resource
    private InpatientCourseRecordService inpatientCourseRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建病程记录")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-course-record:create')")
    public CommonResult<Long> createInpatientCourseRecord(@Valid @RequestBody InpatientCourseRecordSaveReqVO createReqVO) {
        return success(inpatientCourseRecordService.createInpatientCourseRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新病程记录")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-course-record:update')")
    public CommonResult<Boolean> updateInpatientCourseRecord(@Valid @RequestBody InpatientCourseRecordSaveReqVO updateReqVO) {
        inpatientCourseRecordService.updateInpatientCourseRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除病程记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-course-record:delete')")
    public CommonResult<Boolean> deleteInpatientCourseRecord(@RequestParam("id") Long id) {
        inpatientCourseRecordService.deleteInpatientCourseRecord(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除病程记录")
                @PreAuthorize("@ss.hasPermission('hospital:inpatient-course-record:delete')")
    public CommonResult<Boolean> deleteInpatientCourseRecordList(@RequestParam("ids") List<Long> ids) {
        inpatientCourseRecordService.deleteInpatientCourseRecordListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得病程记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-course-record:query')")
    public CommonResult<InpatientCourseRecordRespVO> getInpatientCourseRecord(@RequestParam("id") Long id) {
        InpatientCourseRecordDO inpatientCourseRecord = inpatientCourseRecordService.getInpatientCourseRecord(id);
        return success(BeanUtils.toBean(inpatientCourseRecord, InpatientCourseRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得病程记录分页")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-course-record:query')")
    public CommonResult<PageResult<InpatientCourseRecordRespVO>> getInpatientCourseRecordPage(@Valid InpatientCourseRecordPageReqVO pageReqVO) {
        PageResult<InpatientCourseRecordDO> pageResult = inpatientCourseRecordService.getInpatientCourseRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InpatientCourseRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出病程记录 Excel")
    @PreAuthorize("@ss.hasPermission('hospital:inpatient-course-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInpatientCourseRecordExcel(@Valid InpatientCourseRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InpatientCourseRecordDO> list = inpatientCourseRecordService.getInpatientCourseRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "病程记录.xls", "数据", InpatientCourseRecordRespVO.class,
                        BeanUtils.toBean(list, InpatientCourseRecordRespVO.class));
    }

}