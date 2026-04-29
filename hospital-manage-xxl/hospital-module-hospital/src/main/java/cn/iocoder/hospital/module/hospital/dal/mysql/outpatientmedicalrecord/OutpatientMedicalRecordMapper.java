package cn.iocoder.hospital.module.hospital.dal.mysql.outpatientmedicalrecord;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientmedicalrecord.OutpatientMedicalRecordDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientmedicalrecord.vo.*;

/**
 * 闂傚倶鍔忛惁鏍儉閸涱厼鍧?Mapper
 *
 * @author Linli
 */
@Mapper
public interface OutpatientMedicalRecordMapper extends BaseMapperX<OutpatientMedicalRecordDO> {

    default PageResult<OutpatientMedicalRecordDO> selectPage(OutpatientMedicalRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OutpatientMedicalRecordDO>()
                .eqIfPresent(OutpatientMedicalRecordDO::getRegistrationId, reqVO.getRegistrationId())
                .eqIfPresent(OutpatientMedicalRecordDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(OutpatientMedicalRecordDO::getDoctorId, reqVO.getDoctorId())
                .eqIfPresent(OutpatientMedicalRecordDO::getMainComplaint, reqVO.getMainComplaint())
                .eqIfPresent(OutpatientMedicalRecordDO::getPresentIllness, reqVO.getPresentIllness())
                .eqIfPresent(OutpatientMedicalRecordDO::getPastIllness, reqVO.getPastIllness())
                .eqIfPresent(OutpatientMedicalRecordDO::getPhysicalExamination, reqVO.getPhysicalExamination())
                .eqIfPresent(OutpatientMedicalRecordDO::getDiagnosisResult, reqVO.getDiagnosisResult())
                .eqIfPresent(OutpatientMedicalRecordDO::getDiagnosisCode, reqVO.getDiagnosisCode())
                .eqIfPresent(OutpatientMedicalRecordDO::getTreatmentSuggest, reqVO.getTreatmentSuggest())
                .betweenIfPresent(OutpatientMedicalRecordDO::getRevisitTime, reqVO.getRevisitTime())
                .eqIfPresent(OutpatientMedicalRecordDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(OutpatientMedicalRecordDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OutpatientMedicalRecordDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(OutpatientMedicalRecordDO::getRemark, reqVO.getRemark())
                .orderByDesc(OutpatientMedicalRecordDO::getMedicalRecordId));
    }

}
