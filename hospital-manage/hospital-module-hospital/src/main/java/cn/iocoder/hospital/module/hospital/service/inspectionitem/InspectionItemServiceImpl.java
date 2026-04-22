package cn.iocoder.hospital.module.hospital.service.inspectionitem;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionitem.InspectionItemDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inspectionitem.InspectionItemMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 检验项目 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InspectionItemServiceImpl implements InspectionItemService {

    @Resource
    private InspectionItemMapper inspectionItemMapper;

    @Override
    public Long createInspectionItem(InspectionItemSaveReqVO createReqVO) {
        // 插入
        InspectionItemDO inspectionItem = BeanUtils.toBean(createReqVO, InspectionItemDO.class);
        inspectionItemMapper.insert(inspectionItem);

        // 返回
        return inspectionItem.getItemId();
    }

    @Override
    public void updateInspectionItem(InspectionItemSaveReqVO updateReqVO) {
        // 校验存在
        validateInspectionItemExists(updateReqVO.getItemId());
        // 更新
        InspectionItemDO updateObj = BeanUtils.toBean(updateReqVO, InspectionItemDO.class);
        inspectionItemMapper.updateById(updateObj);
    }

    @Override
    public void deleteInspectionItem(Long id) {
        // 校验存在
        validateInspectionItemExists(id);
        // 删除
        inspectionItemMapper.deleteById(id);
    }

    @Override
        public void deleteInspectionItemListByIds(List<Long> ids) {
        // 删除
        inspectionItemMapper.deleteByIds(ids);
        }


    private void validateInspectionItemExists(Long id) {
        if (inspectionItemMapper.selectById(id) == null) {
            throw exception(INSPECTION_ITEM_NOT_EXISTS);
        }
    }

    @Override
    public InspectionItemDO getInspectionItem(Long id) {
        return inspectionItemMapper.selectById(id);
    }

    @Override
    public PageResult<InspectionItemDO> getInspectionItemPage(InspectionItemPageReqVO pageReqVO) {
        return inspectionItemMapper.selectPage(pageReqVO);
    }

}