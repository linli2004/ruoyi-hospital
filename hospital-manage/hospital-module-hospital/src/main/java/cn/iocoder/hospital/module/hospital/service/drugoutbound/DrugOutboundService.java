package cn.iocoder.hospital.module.hospital.service.drugoutbound;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drugoutbound.DrugOutboundDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 药品出库 Service 接口
 *
 * @author Linli
 */
public interface DrugOutboundService {

    /**
     * 创建药品出库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDrugOutbound(@Valid DrugOutboundSaveReqVO createReqVO);

    /**
     * 更新药品出库
     *
     * @param updateReqVO 更新信息
     */
    void updateDrugOutbound(@Valid DrugOutboundSaveReqVO updateReqVO);

    /**
     * 删除药品出库
     *
     * @param id 编号
     */
    void deleteDrugOutbound(Long id);

    /**
    * 批量删除药品出库
    *
    * @param ids 编号
    */
    void deleteDrugOutboundListByIds(List<Long> ids);

    /**
     * 获得药品出库
     *
     * @param id 编号
     * @return 药品出库
     */
    DrugOutboundDO getDrugOutbound(Long id);

    /**
     * 获得药品出库分页
     *
     * @param pageReqVO 分页查询
     * @return 药品出库分页
     */
    PageResult<DrugOutboundDO> getDrugOutboundPage(DrugOutboundPageReqVO pageReqVO);

}