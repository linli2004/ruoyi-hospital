package cn.iocoder.hospital.module.hospital.service.outpatientregistration;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientregistration.OutpatientRegistrationDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.outpatientregistration.OutpatientRegistrationMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 门诊挂号 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class OutpatientRegistrationServiceImpl implements OutpatientRegistrationService {

    @Resource
    private OutpatientRegistrationMapper outpatientRegistrationMapper;

    @Override
    public Long createOutpatientRegistration(OutpatientRegistrationSaveReqVO createReqVO) {
        // 插入
        OutpatientRegistrationDO outpatientRegistration = BeanUtils.toBean(createReqVO, OutpatientRegistrationDO.class);
        outpatientRegistrationMapper.insert(outpatientRegistration);

        // 返回
        return outpatientRegistration.getRegistrationId();
    }

    @Override
    public void updateOutpatientRegistration(OutpatientRegistrationSaveReqVO updateReqVO) {
        // 校验存在
        validateOutpatientRegistrationExists(updateReqVO.getRegistrationId());
        // 更新
        OutpatientRegistrationDO updateObj = BeanUtils.toBean(updateReqVO, OutpatientRegistrationDO.class);
        outpatientRegistrationMapper.updateById(updateObj);
    }

    @Override
    public void deleteOutpatientRegistration(Long id) {
        // 校验存在
        validateOutpatientRegistrationExists(id);
        // 删除
        outpatientRegistrationMapper.deleteById(id);
    }

    @Override
        public void deleteOutpatientRegistrationListByIds(List<Long> ids) {
        // 删除
        outpatientRegistrationMapper.deleteByIds(ids);
        }


    private void validateOutpatientRegistrationExists(Long id) {
        if (outpatientRegistrationMapper.selectById(id) == null) {
            throw exception(OUTPATIENT_REGISTRATION_NOT_EXISTS);
        }
    }

    @Override
    public OutpatientRegistrationDO getOutpatientRegistration(Long id) {
        return outpatientRegistrationMapper.selectById(id);
    }

    @Override
    public PageResult<OutpatientRegistrationDO> getOutpatientRegistrationPage(OutpatientRegistrationPageReqVO pageReqVO) {
        return outpatientRegistrationMapper.selectPage(pageReqVO);
    }

}