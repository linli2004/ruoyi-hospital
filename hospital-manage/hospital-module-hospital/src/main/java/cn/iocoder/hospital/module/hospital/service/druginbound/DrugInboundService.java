package cn.iocoder.hospital.module.hospital.service.druginbound;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.druginbound.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.druginbound.DrugInboundDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 药品入库 Service 接口
 *
 * @author Linli
 */
public interface DrugInboundService {

    /**
     * 创建药品入库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDrugInbound(@Valid DrugInboundSaveReqVO createReqVO);

    /**
     * 更新药品入库
     *
     * @param updateReqVO 更新信息
     */
    void updateDrugInbound(@Valid DrugInboundSaveReqVO updateReqVO);

    /**
     * 删除药品入库
     *
     * @param id 编号
     */
    void deleteDrugInbound(Long id);

    /**
    * 批量删除药品入库
    *
    * @param ids 编号
    */
    void deleteDrugInboundListByIds(List<Long> ids);

    /**
     * 获得药品入库
     *
     * @param id 编号
     * @return 药品入库
     */
    DrugInboundDO getDrugInbound(Long id);

    /**
     * 获得药品入库分页
     *
     * @param pageReqVO 分页查询
     * @return 药品入库分页
     */
    PageResult<DrugInboundDO> getDrugInboundPage(DrugInboundPageReqVO pageReqVO);

}