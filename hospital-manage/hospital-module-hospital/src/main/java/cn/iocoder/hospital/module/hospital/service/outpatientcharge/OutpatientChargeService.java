package cn.iocoder.hospital.module.hospital.service.outpatientcharge;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientcharge.OutpatientChargeDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 门诊收费 Service 接口
 *
 * @author Linli
 */
public interface OutpatientChargeService {

    /**
     * 创建门诊收费
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOutpatientCharge(@Valid OutpatientChargeSaveReqVO createReqVO);

    /**
     * 更新门诊收费
     *
     * @param updateReqVO 更新信息
     */
    void updateOutpatientCharge(@Valid OutpatientChargeSaveReqVO updateReqVO);

    /**
     * 删除门诊收费
     *
     * @param id 编号
     */
    void deleteOutpatientCharge(Long id);

    /**
    * 批量删除门诊收费
    *
    * @param ids 编号
    */
    void deleteOutpatientChargeListByIds(List<Long> ids);

    /**
     * 获得门诊收费
     *
     * @param id 编号
     * @return 门诊收费
     */
    OutpatientChargeDO getOutpatientCharge(Long id);

    /**
     * 获得门诊收费分页
     *
     * @param pageReqVO 分页查询
     * @return 门诊收费分页
     */
    PageResult<OutpatientChargeDO> getOutpatientChargePage(OutpatientChargePageReqVO pageReqVO);

}