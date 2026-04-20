package cn.iocoder.yudao.module.hospital.service.outpatientprescription;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.hospital.controller.admin.outpatientprescription.vo.*;
import cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientprescription.OutpatientPrescriptionDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.hospital.dal.mysql.outpatientprescription.OutpatientPrescriptionMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 门诊处方 Service 实现类
 *
 * @author 林漓
 */
@Service
@Validated
public class OutpatientPrescriptionServiceImpl implements OutpatientPrescriptionService {

    @Resource
    private OutpatientPrescriptionMapper outpatientPrescriptionMapper;

    @Override
    public Long createOutpatientPrescription(OutpatientPrescriptionSaveReqVO createReqVO) {
        // 插入
        OutpatientPrescriptionDO outpatientPrescription = BeanUtils.toBean(createReqVO, OutpatientPrescriptionDO.class);
        outpatientPrescriptionMapper.insert(outpatientPrescription);

        // 返回
        return outpatientPrescription.getPrescriptionId();
    }

    @Override
    public void updateOutpatientPrescription(OutpatientPrescriptionSaveReqVO updateReqVO) {
        // 校验存在
        validateOutpatientPrescriptionExists(updateReqVO.getPrescriptionId());
        // 更新
        OutpatientPrescriptionDO updateObj = BeanUtils.toBean(updateReqVO, OutpatientPrescriptionDO.class);
        outpatientPrescriptionMapper.updateById(updateObj);
    }

    @Override
    public void deleteOutpatientPrescription(Long id) {
        // 校验存在
        validateOutpatientPrescriptionExists(id);
        // 删除
        outpatientPrescriptionMapper.deleteById(id);
    }

    @Override
        public void deleteOutpatientPrescriptionListByIds(List<Long> ids) {
        // 删除
        outpatientPrescriptionMapper.deleteByIds(ids);
        }


    private void validateOutpatientPrescriptionExists(Long id) {
        if (outpatientPrescriptionMapper.selectById(id) == null) {
            throw exception(OUTPATIENT_PRESCRIPTION_NOT_EXISTS);
        }
    }

    @Override
    public OutpatientPrescriptionDO getOutpatientPrescription(Long id) {
        return outpatientPrescriptionMapper.selectById(id);
    }

    @Override
    public PageResult<OutpatientPrescriptionDO> getOutpatientPrescriptionPage(OutpatientPrescriptionPageReqVO pageReqVO) {
        return outpatientPrescriptionMapper.selectPage(pageReqVO);
    }

}