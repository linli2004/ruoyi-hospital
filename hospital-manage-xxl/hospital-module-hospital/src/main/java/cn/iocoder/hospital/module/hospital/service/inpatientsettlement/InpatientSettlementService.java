package cn.iocoder.hospital.module.hospital.service.inpatientsettlement;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientsettlement.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientsettlement.InpatientSettlementDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 住院结算 Service 接口
 *
 * @author Linli
 */
public interface InpatientSettlementService {

    /**
     * 创建住院结算
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInpatientSettlement(@Valid InpatientSettlementSaveReqVO createReqVO);

    /**
     * 更新住院结算
     *
     * @param updateReqVO 更新信息
     */
    void updateInpatientSettlement(@Valid InpatientSettlementSaveReqVO updateReqVO);

    /**
     * 删除住院结算
     *
     * @param id 编号
     */
    void deleteInpatientSettlement(Long id);

    /**
    * 批量删除住院结算
    *
    * @param ids 编号
    */
    void deleteInpatientSettlementListByIds(List<Long> ids);

    /**
     * 获得住院结算
     *
     * @param id 编号
     * @return 住院结算
     */
    InpatientSettlementDO getInpatientSettlement(Long id);

    /**
     * 获得住院结算分页
     *
     * @param pageReqVO 分页查询
     * @return 住院结算分页
     */
    PageResult<InpatientSettlementDO> getInpatientSettlementPage(InpatientSettlementPageReqVO pageReqVO);

}