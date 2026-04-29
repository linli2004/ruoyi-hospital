package cn.iocoder.hospital.module.hospital.service.druginbound;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.druginbound.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.druginbound.DrugInboundDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.druginbound.DrugInboundMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 药品入库 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class DrugInboundServiceImpl implements DrugInboundService {

    @Resource
    private DrugInboundMapper drugInboundMapper;

    @Override
    public Long createDrugInbound(DrugInboundSaveReqVO createReqVO) {
        // 插入
        DrugInboundDO drugInbound = BeanUtils.toBean(createReqVO, DrugInboundDO.class);
        drugInboundMapper.insert(drugInbound);

        // 返回
        return drugInbound.getInboundId();
    }

    @Override
    public void updateDrugInbound(DrugInboundSaveReqVO updateReqVO) {
        // 校验存在
        validateDrugInboundExists(updateReqVO.getInboundId());
        // 更新
        DrugInboundDO updateObj = BeanUtils.toBean(updateReqVO, DrugInboundDO.class);
        drugInboundMapper.updateById(updateObj);
    }

    @Override
    public void deleteDrugInbound(Long id) {
        // 校验存在
        validateDrugInboundExists(id);
        // 删除
        drugInboundMapper.deleteById(id);
    }

    @Override
        public void deleteDrugInboundListByIds(List<Long> ids) {
        // 删除
        drugInboundMapper.deleteByIds(ids);
        }


    private void validateDrugInboundExists(Long id) {
        if (drugInboundMapper.selectById(id) == null) {
            throw exception(DRUG_INBOUND_NOT_EXISTS);
        }
    }

    @Override
    public DrugInboundDO getDrugInbound(Long id) {
        return drugInboundMapper.selectById(id);
    }

    @Override
    public PageResult<DrugInboundDO> getDrugInboundPage(DrugInboundPageReqVO pageReqVO) {
        return drugInboundMapper.selectPage(pageReqVO);
    }

}