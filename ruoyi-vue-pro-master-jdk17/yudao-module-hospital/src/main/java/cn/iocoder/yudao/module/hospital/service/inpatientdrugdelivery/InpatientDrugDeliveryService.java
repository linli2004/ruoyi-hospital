package cn.iocoder.yudao.module.hospital.service.inpatientdrugdelivery;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.hospital.controller.admin.inpatientdrugdelivery.vo.*;
import cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientdrugdelivery.InpatientDrugDeliveryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 住院发药 Service 接口
 *
 * @author 林漓
 */
public interface InpatientDrugDeliveryService {

    /**
     * 创建住院发药
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInpatientDrugDelivery(@Valid InpatientDrugDeliverySaveReqVO createReqVO);

    /**
     * 更新住院发药
     *
     * @param updateReqVO 更新信息
     */
    void updateInpatientDrugDelivery(@Valid InpatientDrugDeliverySaveReqVO updateReqVO);

    /**
     * 删除住院发药
     *
     * @param id 编号
     */
    void deleteInpatientDrugDelivery(Long id);

    /**
    * 批量删除住院发药
    *
    * @param ids 编号
    */
    void deleteInpatientDrugDeliveryListByIds(List<Long> ids);

    /**
     * 获得住院发药
     *
     * @param id 编号
     * @return 住院发药
     */
    InpatientDrugDeliveryDO getInpatientDrugDelivery(Long id);

    /**
     * 获得住院发药分页
     *
     * @param pageReqVO 分页查询
     * @return 住院发药分页
     */
    PageResult<InpatientDrugDeliveryDO> getInpatientDrugDeliveryPage(InpatientDrugDeliveryPageReqVO pageReqVO);

}