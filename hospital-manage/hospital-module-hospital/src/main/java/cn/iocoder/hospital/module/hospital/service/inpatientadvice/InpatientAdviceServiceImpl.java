package cn.iocoder.hospital.module.hospital.service.inpatientadvice;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientadvice.InpatientAdviceDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inpatientadvice.InpatientAdviceMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 住院医嘱 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InpatientAdviceServiceImpl implements InpatientAdviceService {

    @Resource
    private InpatientAdviceMapper inpatientAdviceMapper;

    @Override
    public Long createInpatientAdvice(InpatientAdviceSaveReqVO createReqVO) {
        // 插入
        InpatientAdviceDO inpatientAdvice = BeanUtils.toBean(createReqVO, InpatientAdviceDO.class);
        inpatientAdviceMapper.insert(inpatientAdvice);

        // 返回
        return inpatientAdvice.getAdviceId();
    }

    @Override
    public void updateInpatientAdvice(InpatientAdviceSaveReqVO updateReqVO) {
        // 校验存在
        validateInpatientAdviceExists(updateReqVO.getAdviceId());
        // 更新
        InpatientAdviceDO updateObj = BeanUtils.toBean(updateReqVO, InpatientAdviceDO.class);
        inpatientAdviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteInpatientAdvice(Long id) {
        // 校验存在
        validateInpatientAdviceExists(id);
        // 删除
        inpatientAdviceMapper.deleteById(id);
    }

    @Override
        public void deleteInpatientAdviceListByIds(List<Long> ids) {
        // 删除
        inpatientAdviceMapper.deleteByIds(ids);
        }


    private void validateInpatientAdviceExists(Long id) {
        if (inpatientAdviceMapper.selectById(id) == null) {
            throw exception(INPATIENT_ADVICE_NOT_EXISTS);
        }
    }

    @Override
    public InpatientAdviceDO getInpatientAdvice(Long id) {
        return inpatientAdviceMapper.selectById(id);
    }

    @Override
    public PageResult<InpatientAdviceDO> getInpatientAdvicePage(InpatientAdvicePageReqVO pageReqVO) {
        return inpatientAdviceMapper.selectPage(pageReqVO);
    }

}