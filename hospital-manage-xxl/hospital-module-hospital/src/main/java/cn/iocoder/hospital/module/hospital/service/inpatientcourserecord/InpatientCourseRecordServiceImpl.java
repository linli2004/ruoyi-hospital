package cn.iocoder.hospital.module.hospital.service.inpatientcourserecord;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientcourserecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientcourserecord.InpatientCourseRecordDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inpatientcourserecord.InpatientCourseRecordMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 病程记录 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InpatientCourseRecordServiceImpl implements InpatientCourseRecordService {

    @Resource
    private InpatientCourseRecordMapper inpatientCourseRecordMapper;

    @Override
    public Long createInpatientCourseRecord(InpatientCourseRecordSaveReqVO createReqVO) {
        // 插入
        InpatientCourseRecordDO inpatientCourseRecord = BeanUtils.toBean(createReqVO, InpatientCourseRecordDO.class);
        inpatientCourseRecordMapper.insert(inpatientCourseRecord);

        // 返回
        return inpatientCourseRecord.getCourseId();
    }

    @Override
    public void updateInpatientCourseRecord(InpatientCourseRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateInpatientCourseRecordExists(updateReqVO.getCourseId());
        // 更新
        InpatientCourseRecordDO updateObj = BeanUtils.toBean(updateReqVO, InpatientCourseRecordDO.class);
        inpatientCourseRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteInpatientCourseRecord(Long id) {
        // 校验存在
        validateInpatientCourseRecordExists(id);
        // 删除
        inpatientCourseRecordMapper.deleteById(id);
    }

    @Override
        public void deleteInpatientCourseRecordListByIds(List<Long> ids) {
        // 删除
        inpatientCourseRecordMapper.deleteByIds(ids);
        }


    private void validateInpatientCourseRecordExists(Long id) {
        if (inpatientCourseRecordMapper.selectById(id) == null) {
            throw exception(INPATIENT_COURSE_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public InpatientCourseRecordDO getInpatientCourseRecord(Long id) {
        return inpatientCourseRecordMapper.selectById(id);
    }

    @Override
    public PageResult<InpatientCourseRecordDO> getInpatientCourseRecordPage(InpatientCourseRecordPageReqVO pageReqVO) {
        return inpatientCourseRecordMapper.selectPage(pageReqVO);
    }

}