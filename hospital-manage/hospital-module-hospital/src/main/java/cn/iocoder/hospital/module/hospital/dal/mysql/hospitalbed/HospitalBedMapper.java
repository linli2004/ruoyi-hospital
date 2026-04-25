package cn.iocoder.hospital.module.hospital.dal.mysql.hospitalbed;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.hospitalbed.HospitalBedDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.hospitalbed.vo.*;

/**
 * 闁汇儱鎳庣花?Mapper
 *
 * @author Linli
 */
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
                .eqIfPresent(HospitalBedDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(HospitalBedDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(HospitalBedDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(HospitalBedDO::getRemark, reqVO.getRemark())
                .orderByDesc(HospitalBedDO::getBedId));
    }

}
