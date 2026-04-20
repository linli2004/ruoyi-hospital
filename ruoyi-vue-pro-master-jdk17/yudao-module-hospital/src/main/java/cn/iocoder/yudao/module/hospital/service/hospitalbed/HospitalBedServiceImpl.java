package cn.iocoder.yudao.module.hospital.service.hospitalbed;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.hospital.controller.admin.hospitalbed.vo.*;
import cn.iocoder.yudao.module.hospital.dal.dataobject.hospitalbed.HospitalBedDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.hospital.dal.mysql.hospitalbed.HospitalBedMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.hospital.enums.ErrorCodeConstants.*;

/**
 * 病床 Service 实现类
 *
 * @author 林漓
 */
@Service
@Validated
public class HospitalBedServiceImpl implements HospitalBedService {

    @Resource
    private HospitalBedMapper bedMapper;

    @Override
    public Long createBed(HospitalBedSaveReqVO createReqVO) {
        // 插入
        HospitalBedDO bed = BeanUtils.toBean(createReqVO, HospitalBedDO.class);
        bedMapper.insert(bed);

        // 返回
        return bed.getBedId();
    }

    @Override
    public void updateBed(HospitalBedSaveReqVO updateReqVO) {
        // 校验存在
        validateBedExists(updateReqVO.getBedId());
        // 更新
        HospitalBedDO updateObj = BeanUtils.toBean(updateReqVO, HospitalBedDO.class);
        bedMapper.updateById(updateObj);
    }

    @Override
    public void deleteBed(Long id) {
        // 校验存在
        validateBedExists(id);
        // 删除
        bedMapper.deleteById(id);
    }

    @Override
        public void deleteBedListByIds(List<Long> ids) {
        // 删除
        bedMapper.deleteByIds(ids);
        }


    private void validateBedExists(Long id) {
        if (bedMapper.selectById(id) == null) {
            throw exception(HOSPITAL_BED_NOT_EXISTS);
        }
    }

    @Override
    public HospitalBedDO getBed(Long id) {
        return bedMapper.selectById(id);
    }

    @Override
    public PageResult<HospitalBedDO> getBedPage(HospitalBedPageReqVO pageReqVO) {
        return bedMapper.selectPage(pageReqVO);
    }

}