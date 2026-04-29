package cn.iocoder.hospital.module.hospital.service.inpatientregistration;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientregistration.InpatientRegistrationDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 住院登记 Service 接口
 *
 * @author Linli
 */
public interface InpatientRegistrationService {

    /**
     * 创建住院登记
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInpatientRegistration(@Valid InpatientRegistrationSaveReqVO createReqVO);

    /**
     * 更新住院登记
     *
     * @param updateReqVO 更新信息
     */
    void updateInpatientRegistration(@Valid InpatientRegistrationSaveReqVO updateReqVO);

    /**
     * 删除住院登记
     *
     * @param id 编号
     */
    void deleteInpatientRegistration(Long id);

    /**
    * 批量删除住院登记
    *
    * @param ids 编号
    */
    void deleteInpatientRegistrationListByIds(List<Long> ids);

    /**
     * 获得住院登记
     *
     * @param id 编号
     * @return 住院登记
     */
    InpatientRegistrationDO getInpatientRegistration(Long id);

    /**
     * 获得住院登记分页
     *
     * @param pageReqVO 分页查询
     * @return 住院登记分页
     */
    PageResult<InpatientRegistrationDO> getInpatientRegistrationPage(InpatientRegistrationPageReqVO pageReqVO);

}