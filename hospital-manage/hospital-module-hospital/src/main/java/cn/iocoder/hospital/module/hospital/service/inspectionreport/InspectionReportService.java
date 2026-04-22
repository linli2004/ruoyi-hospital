package cn.iocoder.hospital.module.hospital.service.inspectionreport;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionreport.InspectionReportDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 检验报告 Service 接口
 *
 * @author Linli
 */
public interface InspectionReportService {

    /**
     * 创建检验报告
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectionReport(@Valid InspectionReportSaveReqVO createReqVO);

    /**
     * 更新检验报告
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectionReport(@Valid InspectionReportSaveReqVO updateReqVO);

    /**
     * 删除检验报告
     *
     * @param id 编号
     */
    void deleteInspectionReport(Long id);

    /**
    * 批量删除检验报告
    *
    * @param ids 编号
    */
    void deleteInspectionReportListByIds(List<Long> ids);

    /**
     * 获得检验报告
     *
     * @param id 编号
     * @return 检验报告
     */
    InspectionReportDO getInspectionReport(Long id);

    /**
     * 获得检验报告分页
     *
     * @param pageReqVO 分页查询
     * @return 检验报告分页
     */
    PageResult<InspectionReportDO> getInspectionReportPage(InspectionReportPageReqVO pageReqVO);

}