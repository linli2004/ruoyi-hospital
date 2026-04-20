package cn.iocoder.yudao.module.hospital.dal.mysql.inpatientregistration;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientregistration.InpatientRegistrationDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.inpatientregistration.vo.*;

/**
 * 濞达絽绻樺▍宀勬儌閺勫浚鍞?Mapper
 *
 * @author 闁哄顨嗙槐? */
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
                .eqIfPresent(InpatientRegistrationDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(InpatientRegistrationDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InpatientRegistrationDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(InpatientRegistrationDO::getRemark, reqVO.getRemark())
                .orderByDesc(InpatientRegistrationDO::getInpatientId));
    }

}
