package cn.iocoder.hospital.module.hospital.dal.mysql.outpatientregistration;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientregistration.OutpatientRegistrationDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientregistration.vo.*;

/**
 * 闂傚倶鍔忛惁鏍箰閸屾艾濞?Mapper
 *
 * @author Linli
 */
@Mapper
public interface OutpatientRegistrationMapper extends BaseMapperX<OutpatientRegistrationDO> {

    default PageResult<OutpatientRegistrationDO> selectPage(OutpatientRegistrationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OutpatientRegistrationDO>()
                .eqIfPresent(OutpatientRegistrationDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(OutpatientRegistrationDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(OutpatientRegistrationDO::getDoctorId, reqVO.getDoctorId())
                .eqIfPresent(OutpatientRegistrationDO::getRegistrationType, reqVO.getRegistrationType())
                .eqIfPresent(OutpatientRegistrationDO::getRegistrationFee, reqVO.getRegistrationFee())
                .betweenIfPresent(OutpatientRegistrationDO::getRegistrationDate, reqVO.getRegistrationDate())
                .betweenIfPresent(OutpatientRegistrationDO::getRegistrationTime, reqVO.getRegistrationTime())
                .eqIfPresent(OutpatientRegistrationDO::getSerialNumber, reqVO.getSerialNumber())
                .eqIfPresent(OutpatientRegistrationDO::getStatus, reqVO.getStatus())
                .eqIfPresent(OutpatientRegistrationDO::getCancelReason, reqVO.getCancelReason())
                .eqIfPresent(OutpatientRegistrationDO::getRegistrationUserId, reqVO.getRegistrationUserId())
                .eqIfPresent(OutpatientRegistrationDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(OutpatientRegistrationDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OutpatientRegistrationDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(OutpatientRegistrationDO::getRemark, reqVO.getRemark())
                .orderByDesc(OutpatientRegistrationDO::getRegistrationId));
    }

}
