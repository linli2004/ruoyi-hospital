package cn.iocoder.hospital.module.hospital.service.drugscrap;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.drugscrap.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drugscrap.DrugScrapDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 药品报废 Service 接口
 *
 * @author Linli
 */
public interface DrugScrapService {

    /**
     * 创建药品报废
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDrugScrap(@Valid DrugScrapSaveReqVO createReqVO);

    /**
     * 更新药品报废
     *
     * @param updateReqVO 更新信息
     */
    void updateDrugScrap(@Valid DrugScrapSaveReqVO updateReqVO);

    /**
     * 删除药品报废
     *
     * @param id 编号
     */
    void deleteDrugScrap(Long id);

    /**
    * 批量删除药品报废
    *
    * @param ids 编号
    */
    void deleteDrugScrapListByIds(List<Long> ids);

    /**
     * 获得药品报废
     *
     * @param id 编号
     * @return 药品报废
     */
    DrugScrapDO getDrugScrap(Long id);

    /**
     * 获得药品报废分页
     *
     * @param pageReqVO 分页查询
     * @return 药品报废分页
     */
    PageResult<DrugScrapDO> getDrugScrapPage(DrugScrapPageReqVO pageReqVO);

}