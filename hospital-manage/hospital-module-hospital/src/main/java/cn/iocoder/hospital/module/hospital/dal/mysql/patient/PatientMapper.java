package cn.iocoder.hospital.module.hospital.dal.mysql.patient;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.patient.PatientDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.patient.vo.*;

/**
 * 鎮ｈ€呬俊鎭?Mapper
 *
 * @author Linli
 */
@Mapper
public interface PatientMapper extends BaseMapperX<PatientDO> {

    default PageResult<PatientDO> selectPage(PatientPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatientDO>()
                .likeIfPresent(PatientDO::getPatientName, reqVO.getPatientName())
                .eqIfPresent(PatientDO::getGender, reqVO.getGender())
                .eqIfPresent(PatientDO::getAge, reqVO.getAge())
                .eqIfPresent(PatientDO::getIdCard, reqVO.getIdCard())
                .eqIfPresent(PatientDO::getPhone, reqVO.getPhone())
                .eqIfPresent(PatientDO::getAddress, reqVO.getAddress())
                .eqIfPresent(PatientDO::getAllergyHistory, reqVO.getAllergyHistory())
                .eqIfPresent(PatientDO::getPastMedicalHistory, reqVO.getPastMedicalHistory())
                .eqIfPresent(PatientDO::getPatientType, reqVO.getPatientType())
                .eqIfPresent(PatientDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PatientDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(PatientDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(PatientDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(PatientDO::getRemark, reqVO.getRemark())
                .orderByDesc(PatientDO::getPatientId));
    }

}
