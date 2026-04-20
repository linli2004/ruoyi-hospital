package cn.iocoder.yudao.module.hospital.dal.mysql.outpatientprescription;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientprescription.OutpatientPrescriptionDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.outpatientprescription.vo.*;

/**
 * 闂傚倶鍔忛惁鏍ㄥ緞閸曨剚鐓?Mapper
 *
 * @author 闁哄顨嗙槐? */
@Mapper
public interface OutpatientPrescriptionMapper extends BaseMapperX<OutpatientPrescriptionDO> {

    default PageResult<OutpatientPrescriptionDO> selectPage(OutpatientPrescriptionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OutpatientPrescriptionDO>()
                .eqIfPresent(OutpatientPrescriptionDO::getMedicalRecordId, reqVO.getMedicalRecordId())
                .eqIfPresent(OutpatientPrescriptionDO::getRegistrationId, reqVO.getRegistrationId())
                .eqIfPresent(OutpatientPrescriptionDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(OutpatientPrescriptionDO::getDoctorId, reqVO.getDoctorId())
                .eqIfPresent(OutpatientPrescriptionDO::getPrescriptionNo, reqVO.getPrescriptionNo())
                .eqIfPresent(OutpatientPrescriptionDO::getPrescriptionType, reqVO.getPrescriptionType())
                .betweenIfPresent(OutpatientPrescriptionDO::getPrescriptionTime, reqVO.getPrescriptionTime())
                .eqIfPresent(OutpatientPrescriptionDO::getTotalAmount, reqVO.getTotalAmount())
                .eqIfPresent(OutpatientPrescriptionDO::getStatus, reqVO.getStatus())
                .eqIfPresent(OutpatientPrescriptionDO::getCheckUserId, reqVO.getCheckUserId())
                .betweenIfPresent(OutpatientPrescriptionDO::getCheckTime, reqVO.getCheckTime())
                .betweenIfPresent(OutpatientPrescriptionDO::getTakeMedicineTime, reqVO.getTakeMedicineTime())
                .eqIfPresent(OutpatientPrescriptionDO::getTakeMedicineUserId, reqVO.getTakeMedicineUserId())
                .eqIfPresent(OutpatientPrescriptionDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(OutpatientPrescriptionDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OutpatientPrescriptionDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(OutpatientPrescriptionDO::getRemark, reqVO.getRemark())
                .orderByDesc(OutpatientPrescriptionDO::getPrescriptionId));
    }

}
