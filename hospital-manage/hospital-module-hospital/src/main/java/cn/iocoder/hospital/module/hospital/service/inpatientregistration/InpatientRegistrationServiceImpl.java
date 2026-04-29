package cn.iocoder.hospital.module.hospital.service.inpatientregistration;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientregistration.InpatientRegistrationDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inpatientregistration.InpatientRegistrationMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 住院登记 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InpatientRegistrationServiceImpl implements InpatientRegistrationService {

    @Resource
    private InpatientRegistrationMapper inpatientRegistrationMapper;

    @Override
    public Long createInpatientRegistration(InpatientRegistrationSaveReqVO createReqVO) {
        // 插入
        InpatientRegistrationDO inpatientRegistration = BeanUtils.toBean(createReqVO, InpatientRegistrationDO.class);
        inpatientRegistrationMapper.insert(inpatientRegistration);

        // 返回
        return inpatientRegistration.getInpatientId();
    }

    @Override
    public void updateInpatientRegistration(InpatientRegistrationSaveReqVO updateReqVO) {
        // 校验存在
        validateInpatientRegistrationExists(updateReqVO.getInpatientId());
        // 更新
        InpatientRegistrationDO updateObj = BeanUtils.toBean(updateReqVO, InpatientRegistrationDO.class);
        inpatientRegistrationMapper.updateById(updateObj);
    }

    @Override
    public void deleteInpatientRegistration(Long id) {
        // 校验存在
        validateInpatientRegistrationExists(id);
        // 删除
        inpatientRegistrationMapper.deleteById(id);
    }

    @Override
        public void deleteInpatientRegistrationListByIds(List<Long> ids) {
        // 删除
        inpatientRegistrationMapper.deleteByIds(ids);
        }


    private void validateInpatientRegistrationExists(Long id) {
        if (inpatientRegistrationMapper.selectById(id) == null) {
            throw exception(INPATIENT_REGISTRATION_NOT_EXISTS);
        }
    }

    @Override
    public InpatientRegistrationDO getInpatientRegistration(Long id) {
        return inpatientRegistrationMapper.selectById(id);
    }

    @Override
    public PageResult<InpatientRegistrationDO> getInpatientRegistrationPage(InpatientRegistrationPageReqVO pageReqVO) {
        return inpatientRegistrationMapper.selectPage(pageReqVO);
    }

}