package cn.iocoder.hospital.module.hospital.service.outpatientprescriptionitem;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescriptionitem.OutpatientPrescriptionItemDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.outpatientprescriptionitem.OutpatientPrescriptionItemMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 处方明细 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class OutpatientPrescriptionItemServiceImpl implements OutpatientPrescriptionItemService {

    @Resource
    private OutpatientPrescriptionItemMapper outpatientPrescriptionItemMapper;

    @Override
    public Long createOutpatientPrescriptionItem(OutpatientPrescriptionItemSaveReqVO createReqVO) {
        // 插入
        OutpatientPrescriptionItemDO outpatientPrescriptionItem = BeanUtils.toBean(createReqVO, OutpatientPrescriptionItemDO.class);
        outpatientPrescriptionItemMapper.insert(outpatientPrescriptionItem);

        // 返回
        return outpatientPrescriptionItem.getItemId();
    }

    @Override
    public void updateOutpatientPrescriptionItem(OutpatientPrescriptionItemSaveReqVO updateReqVO) {
        // 校验存在
        validateOutpatientPrescriptionItemExists(updateReqVO.getItemId());
        // 更新
        OutpatientPrescriptionItemDO updateObj = BeanUtils.toBean(updateReqVO, OutpatientPrescriptionItemDO.class);
        outpatientPrescriptionItemMapper.updateById(updateObj);
    }

    @Override
    public void deleteOutpatientPrescriptionItem(Long id) {
        // 校验存在
        validateOutpatientPrescriptionItemExists(id);
        // 删除
        outpatientPrescriptionItemMapper.deleteById(id);
    }

    @Override
        public void deleteOutpatientPrescriptionItemListByIds(List<Long> ids) {
        // 删除
        outpatientPrescriptionItemMapper.deleteByIds(ids);
        }


    private void validateOutpatientPrescriptionItemExists(Long id) {
        if (outpatientPrescriptionItemMapper.selectById(id) == null) {
            throw exception(OUTPATIENT_PRESCRIPTION_ITEM_NOT_EXISTS);
        }
    }

    @Override
    public OutpatientPrescriptionItemDO getOutpatientPrescriptionItem(Long id) {
        return outpatientPrescriptionItemMapper.selectById(id);
    }

    @Override
    public PageResult<OutpatientPrescriptionItemDO> getOutpatientPrescriptionItemPage(OutpatientPrescriptionItemPageReqVO pageReqVO) {
        return outpatientPrescriptionItemMapper.selectPage(pageReqVO);
    }

}