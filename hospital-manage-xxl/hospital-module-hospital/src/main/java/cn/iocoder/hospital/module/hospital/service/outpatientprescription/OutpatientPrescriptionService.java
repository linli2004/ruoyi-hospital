package cn.iocoder.hospital.module.hospital.service.outpatientprescription;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescription.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescription.OutpatientPrescriptionDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 门诊处方 Service 接口
 *
 * @author Linli
 */
public interface OutpatientPrescriptionService {

    /**
     * 创建门诊处方
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOutpatientPrescription(@Valid OutpatientPrescriptionSaveReqVO createReqVO);

    /**
     * 更新门诊处方
     *
     * @param updateReqVO 更新信息
     */
    void updateOutpatientPrescription(@Valid OutpatientPrescriptionSaveReqVO updateReqVO);

    /**
     * 删除门诊处方
     *
     * @param id 编号
     */
    void deleteOutpatientPrescription(Long id);

    /**
    * 批量删除门诊处方
    *
    * @param ids 编号
    */
    void deleteOutpatientPrescriptionListByIds(List<Long> ids);

    /**
     * 获得门诊处方
     *
     * @param id 编号
     * @return 门诊处方
     */
    OutpatientPrescriptionDO getOutpatientPrescription(Long id);

    /**
     * 获得门诊处方分页
     *
     * @param pageReqVO 分页查询
     * @return 门诊处方分页
     */
    PageResult<OutpatientPrescriptionDO> getOutpatientPrescriptionPage(OutpatientPrescriptionPageReqVO pageReqVO);

}