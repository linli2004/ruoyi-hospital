package cn.iocoder.hospital.module.hospital.service.outpatientprescriptionitem;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescriptionitem.OutpatientPrescriptionItemDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 处方明细 Service 接口
 *
 * @author Linli
 */
public interface OutpatientPrescriptionItemService {

    /**
     * 创建处方明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOutpatientPrescriptionItem(@Valid OutpatientPrescriptionItemSaveReqVO createReqVO);

    /**
     * 更新处方明细
     *
     * @param updateReqVO 更新信息
     */
    void updateOutpatientPrescriptionItem(@Valid OutpatientPrescriptionItemSaveReqVO updateReqVO);

    /**
     * 删除处方明细
     *
     * @param id 编号
     */
    void deleteOutpatientPrescriptionItem(Long id);

    /**
    * 批量删除处方明细
    *
    * @param ids 编号
    */
    void deleteOutpatientPrescriptionItemListByIds(List<Long> ids);

    /**
     * 获得处方明细
     *
     * @param id 编号
     * @return 处方明细
     */
    OutpatientPrescriptionItemDO getOutpatientPrescriptionItem(Long id);

    /**
     * 获得处方明细分页
     *
     * @param pageReqVO 分页查询
     * @return 处方明细分页
     */
    PageResult<OutpatientPrescriptionItemDO> getOutpatientPrescriptionItemPage(OutpatientPrescriptionItemPageReqVO pageReqVO);

}