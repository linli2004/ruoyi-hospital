package cn.iocoder.hospital.module.hospital.service.patientfollow;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.patientfollow.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.patientfollow.PatientFollowDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.patientfollow.PatientFollowMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 患者随访 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class PatientFollowServiceImpl implements PatientFollowService {

    @Resource
    private PatientFollowMapper patientFollowMapper;

    @Override
    public Long createPatientFollow(PatientFollowSaveReqVO createReqVO) {
        // 插入
        PatientFollowDO patientFollow = BeanUtils.toBean(createReqVO, PatientFollowDO.class);
        patientFollowMapper.insert(patientFollow);

        // 返回
        return patientFollow.getFollowId();
    }

    @Override
    public void updatePatientFollow(PatientFollowSaveReqVO updateReqVO) {
        // 校验存在
        validatePatientFollowExists(updateReqVO.getFollowId());
        // 更新
        PatientFollowDO updateObj = BeanUtils.toBean(updateReqVO, PatientFollowDO.class);
        patientFollowMapper.updateById(updateObj);
    }

    @Override
    public void deletePatientFollow(Long id) {
        // 校验存在
        validatePatientFollowExists(id);
        // 删除
        patientFollowMapper.deleteById(id);
    }

    @Override
        public void deletePatientFollowListByIds(List<Long> ids) {
        // 删除
        patientFollowMapper.deleteByIds(ids);
        }


    private void validatePatientFollowExists(Long id) {
        if (patientFollowMapper.selectById(id) == null) {
            throw exception(PATIENT_FOLLOW_NOT_EXISTS);
        }
    }

    @Override
    public PatientFollowDO getPatientFollow(Long id) {
        return patientFollowMapper.selectById(id);
    }

    @Override
    public PageResult<PatientFollowDO> getPatientFollowPage(PatientFollowPageReqVO pageReqVO) {
        return patientFollowMapper.selectPage(pageReqVO);
    }

}