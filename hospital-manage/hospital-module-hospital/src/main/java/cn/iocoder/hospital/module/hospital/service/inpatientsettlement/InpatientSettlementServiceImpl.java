package cn.iocoder.hospital.module.hospital.service.inpatientsettlement;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientsettlement.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientsettlement.InpatientSettlementDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inpatientsettlement.InpatientSettlementMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 住院结算 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InpatientSettlementServiceImpl implements InpatientSettlementService {

    @Resource
    private InpatientSettlementMapper inpatientSettlementMapper;

    @Override
    public Long createInpatientSettlement(InpatientSettlementSaveReqVO createReqVO) {
        // 插入
        InpatientSettlementDO inpatientSettlement = BeanUtils.toBean(createReqVO, InpatientSettlementDO.class);
        inpatientSettlementMapper.insert(inpatientSettlement);

        // 返回
        return inpatientSettlement.getSettlementId();
    }

    @Override
    public void updateInpatientSettlement(InpatientSettlementSaveReqVO updateReqVO) {
        // 校验存在
        validateInpatientSettlementExists(updateReqVO.getSettlementId());
        // 更新
        InpatientSettlementDO updateObj = BeanUtils.toBean(updateReqVO, InpatientSettlementDO.class);
        inpatientSettlementMapper.updateById(updateObj);
    }

    @Override
    public void deleteInpatientSettlement(Long id) {
        // 校验存在
        validateInpatientSettlementExists(id);
        // 删除
        inpatientSettlementMapper.deleteById(id);
    }

    @Override
        public void deleteInpatientSettlementListByIds(List<Long> ids) {
        // 删除
        inpatientSettlementMapper.deleteByIds(ids);
        }


    private void validateInpatientSettlementExists(Long id) {
        if (inpatientSettlementMapper.selectById(id) == null) {
            throw exception(INPATIENT_SETTLEMENT_NOT_EXISTS);
        }
    }

    @Override
    public InpatientSettlementDO getInpatientSettlement(Long id) {
        return inpatientSettlementMapper.selectById(id);
    }

    @Override
    public PageResult<InpatientSettlementDO> getInpatientSettlementPage(InpatientSettlementPageReqVO pageReqVO) {
        return inpatientSettlementMapper.selectPage(pageReqVO);
    }

}