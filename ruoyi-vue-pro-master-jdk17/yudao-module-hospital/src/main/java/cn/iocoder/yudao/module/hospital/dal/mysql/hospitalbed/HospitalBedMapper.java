package cn.iocoder.yudao.module.hospital.dal.mysql.hospitalbed;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.hospitalbed.HospitalBedDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.hospitalbed.vo.*;

/**
 * 闁汇儱鎳庣花?Mapper
 *
 * @author 闁哄顨嗙槐? */
@Mapper
public interface HospitalBedMapper extends BaseMapperX<HospitalBedDO> {

    default PageResult<HospitalBedDO> selectPage(HospitalBedPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HospitalBedDO>()
                .eqIfPresent(HospitalBedDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(HospitalBedDO::getBedNo, reqVO.getBedNo())
                .eqIfPresent(HospitalBedDO::getBedType, reqVO.getBedType())
                .eqIfPresent(HospitalBedDO::getBedPrice, reqVO.getBedPrice())
                .eqIfPresent(HospitalBedDO::getStatus, reqVO.getStatus())
                .eqIfPresent(HospitalBedDO::getCurrentPatientId, reqVO.getCurrentPatientId())
                .eqIfPresent(HospitalBedDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(HospitalBedDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(HospitalBedDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(HospitalBedDO::getRemark, reqVO.getRemark())
                .orderByDesc(HospitalBedDO::getBedId));
    }

}
