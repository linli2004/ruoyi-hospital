package cn.iocoder.hospital.module.hospital.service.inspectionreport;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionreport.InspectionReportDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inspectionreport.InspectionReportMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 检验报告 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InspectionReportServiceImpl implements InspectionReportService {

    @Resource
    private InspectionReportMapper inspectionReportMapper;

    @Override
    public Long createInspectionReport(InspectionReportSaveReqVO createReqVO) {
        // 插入
        InspectionReportDO inspectionReport = BeanUtils.toBean(createReqVO, InspectionReportDO.class);
        inspectionReportMapper.insert(inspectionReport);

        // 返回
        return inspectionReport.getReportId();
    }

    @Override
    public void updateInspectionReport(InspectionReportSaveReqVO updateReqVO) {
        // 校验存在
        validateInspectionReportExists(updateReqVO.getReportId());
        // 更新
        InspectionReportDO updateObj = BeanUtils.toBean(updateReqVO, InspectionReportDO.class);
        inspectionReportMapper.updateById(updateObj);
    }

    @Override
    public void deleteInspectionReport(Long id) {
        // 校验存在
        validateInspectionReportExists(id);
        // 删除
        inspectionReportMapper.deleteById(id);
    }

    @Override
        public void deleteInspectionReportListByIds(List<Long> ids) {
        // 删除
        inspectionReportMapper.deleteByIds(ids);
        }


    private void validateInspectionReportExists(Long id) {
        if (inspectionReportMapper.selectById(id) == null) {
            throw exception(INSPECTION_REPORT_NOT_EXISTS);
        }
    }

    @Override
    public InspectionReportDO getInspectionReport(Long id) {
        return inspectionReportMapper.selectById(id);
    }

    @Override
    public PageResult<InspectionReportDO> getInspectionReportPage(InspectionReportPageReqVO pageReqVO) {
        return inspectionReportMapper.selectPage(pageReqVO);
    }

}