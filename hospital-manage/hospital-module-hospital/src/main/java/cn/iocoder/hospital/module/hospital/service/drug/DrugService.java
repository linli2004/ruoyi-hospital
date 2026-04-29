package cn.iocoder.hospital.module.hospital.service.drug;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.drug.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drug.DrugDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 药品 Service 接口
 *
 * @author Linli
 */
public interface DrugService {

    /**
     * 创建药品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDrug(@Valid DrugSaveReqVO createReqVO);

    /**
     * 更新药品
     *
     * @param updateReqVO 更新信息
     */
    void updateDrug(@Valid DrugSaveReqVO updateReqVO);

    /**
     * 删除药品
     *
     * @param id 编号
     */
    void deleteDrug(Long id);

    /**
    * 批量删除药品
    *
    * @param ids 编号
    */
    void deleteDrugListByIds(List<Long> ids);

    /**
     * 获得药品
     *
     * @param id 编号
     * @return 药品
     */
    DrugDO getDrug(Long id);

    /**
     * 获得药品分页
     *
     * @param pageReqVO 分页查询
     * @return 药品分页
     */
    PageResult<DrugDO> getDrugPage(DrugPageReqVO pageReqVO);

}