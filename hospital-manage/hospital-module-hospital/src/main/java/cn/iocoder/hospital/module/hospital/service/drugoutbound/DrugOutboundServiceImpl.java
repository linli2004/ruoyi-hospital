package cn.iocoder.hospital.module.hospital.service.drugoutbound;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drugoutbound.DrugOutboundDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.drugoutbound.DrugOutboundMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 药品出库 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class DrugOutboundServiceImpl implements DrugOutboundService {

    @Resource
    private DrugOutboundMapper drugOutboundMapper;

    @Override
    public Long createDrugOutbound(DrugOutboundSaveReqVO createReqVO) {
        // 插入
        DrugOutboundDO drugOutbound = BeanUtils.toBean(createReqVO, DrugOutboundDO.class);
        drugOutboundMapper.insert(drugOutbound);

        // 返回
        return drugOutbound.getOutboundId();
    }

    @Override
    public void updateDrugOutbound(DrugOutboundSaveReqVO updateReqVO) {
        // 校验存在
        validateDrugOutboundExists(updateReqVO.getOutboundId());
        // 更新
        DrugOutboundDO updateObj = BeanUtils.toBean(updateReqVO, DrugOutboundDO.class);
        drugOutboundMapper.updateById(updateObj);
    }

    @Override
    public void deleteDrugOutbound(Long id) {
        // 校验存在
        validateDrugOutboundExists(id);
        // 删除
        drugOutboundMapper.deleteById(id);
    }

    @Override
        public void deleteDrugOutboundListByIds(List<Long> ids) {
        // 删除
        drugOutboundMapper.deleteByIds(ids);
        }


    private void validateDrugOutboundExists(Long id) {
        if (drugOutboundMapper.selectById(id) == null) {
            throw exception(DRUG_OUTBOUND_NOT_EXISTS);
        }
    }

    @Override
    public DrugOutboundDO getDrugOutbound(Long id) {
        return drugOutboundMapper.selectById(id);
    }

    @Override
    public PageResult<DrugOutboundDO> getDrugOutboundPage(DrugOutboundPageReqVO pageReqVO) {
        return drugOutboundMapper.selectPage(pageReqVO);
    }

}