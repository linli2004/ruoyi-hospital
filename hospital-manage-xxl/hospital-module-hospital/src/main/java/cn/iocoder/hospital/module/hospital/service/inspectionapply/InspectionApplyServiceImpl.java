package cn.iocoder.hospital.module.hospital.service.inspectionapply;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionapply.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionapply.InspectionApplyDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inspectionapply.InspectionApplyMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 检验申请 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InspectionApplyServiceImpl implements InspectionApplyService {

    @Resource
    private InspectionApplyMapper inspectionApplyMapper;

    @Override
    public Long createInspectionApply(InspectionApplySaveReqVO createReqVO) {
        // 插入
        InspectionApplyDO inspectionApply = BeanUtils.toBean(createReqVO, InspectionApplyDO.class);
        inspectionApplyMapper.insert(inspectionApply);

        // 返回
        return inspectionApply.getApplyId();
    }

    @Override
    public void updateInspectionApply(InspectionApplySaveReqVO updateReqVO) {
        // 校验存在
        validateInspectionApplyExists(updateReqVO.getApplyId());
        // 更新
        InspectionApplyDO updateObj = BeanUtils.toBean(updateReqVO, InspectionApplyDO.class);
        inspectionApplyMapper.updateById(updateObj);
    }

    @Override
    public void deleteInspectionApply(Long id) {
        // 校验存在
        validateInspectionApplyExists(id);
        // 删除
        inspectionApplyMapper.deleteById(id);
    }

    @Override
        public void deleteInspectionApplyListByIds(List<Long> ids) {
        // 删除
        inspectionApplyMapper.deleteByIds(ids);
        }


    private void validateInspectionApplyExists(Long id) {
        if (inspectionApplyMapper.selectById(id) == null) {
            throw exception(INSPECTION_APPLY_NOT_EXISTS);
        }
    }

    @Override
    public InspectionApplyDO getInspectionApply(Long id) {
        return inspectionApplyMapper.selectById(id);
    }

    @Override
    public PageResult<InspectionApplyDO> getInspectionApplyPage(InspectionApplyPageReqVO pageReqVO) {
        return inspectionApplyMapper.selectPage(pageReqVO);
    }

}