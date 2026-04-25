package cn.iocoder.hospital.module.hospital.dal.mysql.inpatientregistration;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientregistration.InpatientRegistrationDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientregistration.vo.*;

/**
 * 濞达絽绻樺▍宀勬儌閺勫浚鍞?Mapper
 *
 * @author Linli
 */
@Mapper
public interface InpatientRegistrationMapper extends BaseMapperX<InpatientRegistrationDO> {

    default PageResult<InpatientRegistrationDO> selectPage(InpatientRegistrationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InpatientRegistrationDO>()
                .eqIfPresent(InpatientRegistrationDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(InpatientRegistrationDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(InpatientRegistrationDO::getBedId, reqVO.getBedId())
                .eqIfPresent(InpatientRegistrationDO::getDoctorId, reqVO.getDoctorId())
                .eqIfPresent(InpatientRegistrationDO::getNurseId, reqVO.getNurseId())
                .betweenIfPresent(InpatientRegistrationDO::getAdmissionTime, reqVO.getAdmissionTime())
                .eqIfPresent(InpatientRegistrationDO::getAdmissionDiagnosis, reqVO.getAdmissionDiagnosis())
                .eqIfPresent(InpatientRegistrationDO::getAdmissionType, reqVO.getAdmissionType())
                .eqIfPresent(InpatientRegistrationDO::getDeposit, reqVO.getDeposit())
                .eqIfPresent(InpatientRegistrationDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(InpatientRegistrationDO::getDischargeTime, reqVO.getDischargeTime())
                .eqIfPresent(InpatientRegistrationDO::getDischargeDiagnosis, reqVO.getDischargeDiagnosis())
                .eqIfPresent(InpatientRegistrationDO::getDischargeSuggest, reqVO.getDischargeSuggest())
                .eqIfPresent(InpatientRegistrationDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(InpatientRegistrationDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InpatientRegistrationDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(InpatientRegistrationDO::getRemark, reqVO.getRemark())
                .orderByDesc(InpatientRegistrationDO::getInpatientId));
    }

}
