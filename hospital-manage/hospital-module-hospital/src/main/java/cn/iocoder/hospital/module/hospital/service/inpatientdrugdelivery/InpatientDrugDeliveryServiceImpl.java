package cn.iocoder.hospital.module.hospital.service.inpatientdrugdelivery;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientdrugdelivery.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientdrugdelivery.InpatientDrugDeliveryDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.inpatientdrugdelivery.InpatientDrugDeliveryMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 住院发药 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class InpatientDrugDeliveryServiceImpl implements InpatientDrugDeliveryService {

    @Resource
    private InpatientDrugDeliveryMapper inpatientDrugDeliveryMapper;

    @Override
    public Long createInpatientDrugDelivery(InpatientDrugDeliverySaveReqVO createReqVO) {
        // 插入
        InpatientDrugDeliveryDO inpatientDrugDelivery = BeanUtils.toBean(createReqVO, InpatientDrugDeliveryDO.class);
        inpatientDrugDeliveryMapper.insert(inpatientDrugDelivery);

        // 返回
        return inpatientDrugDelivery.getDeliveryId();
    }

    @Override
    public void updateInpatientDrugDelivery(InpatientDrugDeliverySaveReqVO updateReqVO) {
        // 校验存在
        validateInpatientDrugDeliveryExists(updateReqVO.getDeliveryId());
        // 更新
        InpatientDrugDeliveryDO updateObj = BeanUtils.toBean(updateReqVO, InpatientDrugDeliveryDO.class);
        inpatientDrugDeliveryMapper.updateById(updateObj);
    }

    @Override
    public void deleteInpatientDrugDelivery(Long id) {
        // 校验存在
        validateInpatientDrugDeliveryExists(id);
        // 删除
        inpatientDrugDeliveryMapper.deleteById(id);
    }

    @Override
        public void deleteInpatientDrugDeliveryListByIds(List<Long> ids) {
        // 删除
        inpatientDrugDeliveryMapper.deleteByIds(ids);
        }


    private void validateInpatientDrugDeliveryExists(Long id) {
        if (inpatientDrugDeliveryMapper.selectById(id) == null) {
            throw exception(INPATIENT_DRUG_DELIVERY_NOT_EXISTS);
        }
    }

    @Override
    public InpatientDrugDeliveryDO getInpatientDrugDelivery(Long id) {
        return inpatientDrugDeliveryMapper.selectById(id);
    }

    @Override
    public PageResult<InpatientDrugDeliveryDO> getInpatientDrugDeliveryPage(InpatientDrugDeliveryPageReqVO pageReqVO) {
        return inpatientDrugDeliveryMapper.selectPage(pageReqVO);
    }

}