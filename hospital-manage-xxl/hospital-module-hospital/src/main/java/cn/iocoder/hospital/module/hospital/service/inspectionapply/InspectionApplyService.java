package cn.iocoder.hospital.module.hospital.service.inspectionapply;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionapply.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionapply.InspectionApplyDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 检验申请 Service 接口
 *
 * @author Linli
 */
public interface InspectionApplyService {

    /**
     * 创建检验申请
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectionApply(@Valid InspectionApplySaveReqVO createReqVO);

    /**
     * 更新检验申请
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectionApply(@Valid InspectionApplySaveReqVO updateReqVO);

    /**
     * 删除检验申请
     *
     * @param id 编号
     */
    void deleteInspectionApply(Long id);

    /**
    * 批量删除检验申请
    *
    * @param ids 编号
    */
    void deleteInspectionApplyListByIds(List<Long> ids);

    /**
     * 获得检验申请
     *
     * @param id 编号
     * @return 检验申请
     */
    InspectionApplyDO getInspectionApply(Long id);

    /**
     * 获得检验申请分页
     *
     * @param pageReqVO 分页查询
     * @return 检验申请分页
     */
    PageResult<InspectionApplyDO> getInspectionApplyPage(InspectionApplyPageReqVO pageReqVO);

}