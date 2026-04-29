package cn.iocoder.hospital.module.hospital.service.drugscrap;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.hospital.module.hospital.controller.admin.drugscrap.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drugscrap.DrugScrapDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;
import cn.iocoder.hospital.framework.common.util.object.BeanUtils;

import cn.iocoder.hospital.module.hospital.dal.mysql.drugscrap.DrugScrapMapper;

import static cn.iocoder.hospital.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.hospital.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.hospital.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 药品报废 Service 实现类
 *
 * @author Linli
 */
@Service
@Validated
public class DrugScrapServiceImpl implements DrugScrapService {

    @Resource
    private DrugScrapMapper drugScrapMapper;

    @Override
    public Long createDrugScrap(DrugScrapSaveReqVO createReqVO) {
        // 插入
        DrugScrapDO drugScrap = BeanUtils.toBean(createReqVO, DrugScrapDO.class);
        drugScrapMapper.insert(drugScrap);

        // 返回
        return drugScrap.getScrapId();
    }

    @Override
    public void updateDrugScrap(DrugScrapSaveReqVO updateReqVO) {
        // 校验存在
        validateDrugScrapExists(updateReqVO.getScrapId());
        // 更新
        DrugScrapDO updateObj = BeanUtils.toBean(updateReqVO, DrugScrapDO.class);
        drugScrapMapper.updateById(updateObj);
    }

    @Override
    public void deleteDrugScrap(Long id) {
        // 校验存在
        validateDrugScrapExists(id);
        // 删除
        drugScrapMapper.deleteById(id);
    }

    @Override
        public void deleteDrugScrapListByIds(List<Long> ids) {
        // 删除
        drugScrapMapper.deleteByIds(ids);
        }


    private void validateDrugScrapExists(Long id) {
        if (drugScrapMapper.selectById(id) == null) {
            throw exception(DRUG_SCRAP_NOT_EXISTS);
        }
    }

    @Override
    public DrugScrapDO getDrugScrap(Long id) {
        return drugScrapMapper.selectById(id);
    }

    @Override
    public PageResult<DrugScrapDO> getDrugScrapPage(DrugScrapPageReqVO pageReqVO) {
        return drugScrapMapper.selectPage(pageReqVO);
    }

}