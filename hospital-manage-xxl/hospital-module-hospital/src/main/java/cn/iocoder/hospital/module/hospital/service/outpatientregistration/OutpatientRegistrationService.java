package cn.iocoder.hospital.module.hospital.service.outpatientregistration;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientregistration.OutpatientRegistrationDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 门诊挂号 Service 接口
 *
 * @author Linli
 */
public interface OutpatientRegistrationService {

    /**
     * 创建门诊挂号
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOutpatientRegistration(@Valid OutpatientRegistrationSaveReqVO createReqVO);

    /**
     * 更新门诊挂号
     *
     * @param updateReqVO 更新信息
     */
    void updateOutpatientRegistration(@Valid OutpatientRegistrationSaveReqVO updateReqVO);

    /**
     * 删除门诊挂号
     *
     * @param id 编号
     */
    void deleteOutpatientRegistration(Long id);

    /**
    * 批量删除门诊挂号
    *
    * @param ids 编号
    */
    void deleteOutpatientRegistrationListByIds(List<Long> ids);

    /**
     * 获得门诊挂号
     *
     * @param id 编号
     * @return 门诊挂号
     */
    OutpatientRegistrationDO getOutpatientRegistration(Long id);

    /**
     * 获得门诊挂号分页
     *
     * @param pageReqVO 分页查询
     * @return 门诊挂号分页
     */
    PageResult<OutpatientRegistrationDO> getOutpatientRegistrationPage(OutpatientRegistrationPageReqVO pageReqVO);

}