package cn.iocoder.hospital.module.hospital.service.outpatientcharge;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientcharge.OutpatientChargeDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.outpatientcharge.OutpatientChargeMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 门诊收费 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class OutpatientChargeServiceImpl implements OutpatientChargeService {

    @Resource
    private OutpatientChargeMapper outpatientChargeMapper;

    @Override
    public Long createOutpatientCharge(OutpatientChargeSaveReqVO createReqVO) {
        // 插入
        OutpatientChargeDO outpatientCharge = BeanUtils.toBean(createReqVO, OutpatientChargeDO.class);
        outpatientChargeMapper.insert(outpatientCharge);

        // 返回
        return outpatientCharge.getChargeId();
    }

    @Override
    public void updateOutpatientCharge(OutpatientChargeSaveReqVO updateReqVO) {
        // 校验存在
        validateOutpatientChargeExists(updateReqVO.getChargeId());
        // 更新
        OutpatientChargeDO updateObj = BeanUtils.toBean(updateReqVO, OutpatientChargeDO.class);
        outpatientChargeMapper.updateById(updateObj);
    }

    @Override
    public void deleteOutpatientCharge(Long id) {
        // 校验存在
        validateOutpatientChargeExists(id);
        // 删除
        outpatientChargeMapper.deleteById(id);
    }

    @Override
        public void deleteOutpatientChargeListByIds(List<Long> ids) {
        // 删除
        outpatientChargeMapper.deleteByIds(ids);
        }


    private void validateOutpatientChargeExists(Long id) {
        if (outpatientChargeMapper.selectById(id) == null) {
            throw exception(OUTPATIENT_CHARGE_NOT_EXISTS);
        }
    }

    @Override
    public OutpatientChargeDO getOutpatientCharge(Long id) {
        return outpatientChargeMapper.selectById(id);
    }

    @Override
    public PageResult<OutpatientChargeDO> getOutpatientChargePage(OutpatientChargePageReqVO pageReqVO) {
        return outpatientChargeMapper.selectPage(pageReqVO);
    }

}