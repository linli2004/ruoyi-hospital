package cn.iocoder.hospital.module.hospital.service.inpatientadvice;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientadvice.InpatientAdviceDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 住院医嘱 Service 接口
 *
 * @author Linli
 */
public interface InpatientAdviceService {

    /**
     * 创建住院医嘱
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInpatientAdvice(@Valid InpatientAdviceSaveReqVO createReqVO);

    /**
     * 更新住院医嘱
     *
     * @param updateReqVO 更新信息
     */
    void updateInpatientAdvice(@Valid InpatientAdviceSaveReqVO updateReqVO);

    /**
     * 删除住院医嘱
     *
     * @param id 编号
     */
    void deleteInpatientAdvice(Long id);

    /**
    * 批量删除住院医嘱
    *
    * @param ids 编号
    */
    void deleteInpatientAdviceListByIds(List<Long> ids);

    /**
     * 获得住院医嘱
     *
     * @param id 编号
     * @return 住院医嘱
     */
    InpatientAdviceDO getInpatientAdvice(Long id);

    /**
     * 获得住院医嘱分页
     *
     * @param pageReqVO 分页查询
     * @return 住院医嘱分页
     */
    PageResult<InpatientAdviceDO> getInpatientAdvicePage(InpatientAdvicePageReqVO pageReqVO);

}