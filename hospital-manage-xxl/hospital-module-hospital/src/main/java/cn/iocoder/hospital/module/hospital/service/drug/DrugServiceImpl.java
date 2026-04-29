package cn.iocoder.hospital.module.hospital.service.drug;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.drug.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drug.DrugDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.drug.DrugMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 药品 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class DrugServiceImpl implements DrugService {

    @Resource
    private DrugMapper drugMapper;

    @Override
    public Long createDrug(DrugSaveReqVO createReqVO) {
        // 插入
        DrugDO drug = BeanUtils.toBean(createReqVO, DrugDO.class);
        drugMapper.insert(drug);

        // 返回
        return drug.getDrugId();
    }

    @Override
    public void updateDrug(DrugSaveReqVO updateReqVO) {
        // 校验存在
        validateDrugExists(updateReqVO.getDrugId());
        // 更新
        DrugDO updateObj = BeanUtils.toBean(updateReqVO, DrugDO.class);
        drugMapper.updateById(updateObj);
    }

    @Override
    public void deleteDrug(Long id) {
        // 校验存在
        validateDrugExists(id);
        // 删除
        drugMapper.deleteById(id);
    }

    @Override
        public void deleteDrugListByIds(List<Long> ids) {
        // 删除
        drugMapper.deleteByIds(ids);
        }


    private void validateDrugExists(Long id) {
        if (drugMapper.selectById(id) == null) {
            throw exception(DRUG_NOT_EXISTS);
        }
    }

    @Override
    public DrugDO getDrug(Long id) {
        return drugMapper.selectById(id);
    }

    @Override
    public PageResult<DrugDO> getDrugPage(DrugPageReqVO pageReqVO) {
        return drugMapper.selectPage(pageReqVO);
    }

}