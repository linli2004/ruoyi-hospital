package cn.iocoder.yudao.module.hospital.service.outpatientmedicalrecord;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.hospital.controller.admin.outpatientmedicalrecord.vo.*;
import cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientmedicalrecord.OutpatientMedicalRecordDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.hospital.dal.mysql.outpatientmedicalrecord.OutpatientMedicalRecordMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 门诊病历 Service 实现类
 *
 * @author 林漓
 */
@Service
@Validated
public class OutpatientMedicalRecordServiceImpl implements OutpatientMedicalRecordService {

    @Resource
    private OutpatientMedicalRecordMapper outpatientMedicalRecordMapper;

    @Override
    public Long createOutpatientMedicalRecord(OutpatientMedicalRecordSaveReqVO createReqVO) {
        // 插入
        OutpatientMedicalRecordDO outpatientMedicalRecord = BeanUtils.toBean(createReqVO, OutpatientMedicalRecordDO.class);
        outpatientMedicalRecordMapper.insert(outpatientMedicalRecord);

        // 返回
        return outpatientMedicalRecord.getMedicalRecordId();
    }

    @Override
    public void updateOutpatientMedicalRecord(OutpatientMedicalRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateOutpatientMedicalRecordExists(updateReqVO.getMedicalRecordId());
        // 更新
        OutpatientMedicalRecordDO updateObj = BeanUtils.toBean(updateReqVO, OutpatientMedicalRecordDO.class);
        outpatientMedicalRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteOutpatientMedicalRecord(Long id) {
        // 校验存在
        validateOutpatientMedicalRecordExists(id);
        // 删除
        outpatientMedicalRecordMapper.deleteById(id);
    }

    @Override
        public void deleteOutpatientMedicalRecordListByIds(List<Long> ids) {
        // 删除
        outpatientMedicalRecordMapper.deleteByIds(ids);
        }


    private void validateOutpatientMedicalRecordExists(Long id) {
        if (outpatientMedicalRecordMapper.selectById(id) == null) {
            throw exception(OUTPATIENT_MEDICAL_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public OutpatientMedicalRecordDO getOutpatientMedicalRecord(Long id) {
        return outpatientMedicalRecordMapper.selectById(id);
    }

    @Override
    public PageResult<OutpatientMedicalRecordDO> getOutpatientMedicalRecordPage(OutpatientMedicalRecordPageReqVO pageReqVO) {
        return outpatientMedicalRecordMapper.selectPage(pageReqVO);
    }

}