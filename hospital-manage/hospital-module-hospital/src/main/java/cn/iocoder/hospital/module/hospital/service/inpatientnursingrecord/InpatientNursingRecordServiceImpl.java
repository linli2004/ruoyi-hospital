package cn.iocoder.hospital.module.hospital.service.inpatientnursingrecord;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientnursingrecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientnursingrecord.InpatientNursingRecordDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inpatientnursingrecord.InpatientNursingRecordMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 住院护理记录 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InpatientNursingRecordServiceImpl implements InpatientNursingRecordService {

    @Resource
    private InpatientNursingRecordMapper inpatientNursingRecordMapper;

    @Override
    public Long createInpatientNursingRecord(InpatientNursingRecordSaveReqVO createReqVO) {
        // 插入
        InpatientNursingRecordDO inpatientNursingRecord = BeanUtils.toBean(createReqVO, InpatientNursingRecordDO.class);
        inpatientNursingRecordMapper.insert(inpatientNursingRecord);

        // 返回
        return inpatientNursingRecord.getNursingId();
    }

    @Override
    public void updateInpatientNursingRecord(InpatientNursingRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateInpatientNursingRecordExists(updateReqVO.getNursingId());
        // 更新
        InpatientNursingRecordDO updateObj = BeanUtils.toBean(updateReqVO, InpatientNursingRecordDO.class);
        inpatientNursingRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteInpatientNursingRecord(Long id) {
        // 校验存在
        validateInpatientNursingRecordExists(id);
        // 删除
        inpatientNursingRecordMapper.deleteById(id);
    }

    @Override
        public void deleteInpatientNursingRecordListByIds(List<Long> ids) {
        // 删除
        inpatientNursingRecordMapper.deleteByIds(ids);
        }


    private void validateInpatientNursingRecordExists(Long id) {
        if (inpatientNursingRecordMapper.selectById(id) == null) {
            throw exception(INPATIENT_NURSING_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public InpatientNursingRecordDO getInpatientNursingRecord(Long id) {
        return inpatientNursingRecordMapper.selectById(id);
    }

    @Override
    public PageResult<InpatientNursingRecordDO> getInpatientNursingRecordPage(InpatientNursingRecordPageReqVO pageReqVO) {
        return inpatientNursingRecordMapper.selectPage(pageReqVO);
    }

}