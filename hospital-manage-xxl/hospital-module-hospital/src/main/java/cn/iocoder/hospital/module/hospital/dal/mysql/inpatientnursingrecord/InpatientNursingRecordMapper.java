package cn.iocoder.hospital.module.hospital.dal.mysql.inpatientnursingrecord;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientnursingrecord.InpatientNursingRecordDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientnursingrecord.vo.*;

/**
 * 濞达絽绻樺▍宀勫箮閵堝洦鍊為悹浣规緲缂?Mapper
 *
 * @author Linli
 */
@Mapper
public interface InpatientNursingRecordMapper extends BaseMapperX<InpatientNursingRecordDO> {

    default PageResult<InpatientNursingRecordDO> selectPage(InpatientNursingRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InpatientNursingRecordDO>()
                .eqIfPresent(InpatientNursingRecordDO::getInpatientId, reqVO.getInpatientId())
                .eqIfPresent(InpatientNursingRecordDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(InpatientNursingRecordDO::getNurseId, reqVO.getNurseId())
                .betweenIfPresent(InpatientNursingRecordDO::getRecordTime, reqVO.getRecordTime())
                .eqIfPresent(InpatientNursingRecordDO::getTemperature, reqVO.getTemperature())
                .eqIfPresent(InpatientNursingRecordDO::getBloodPressure, reqVO.getBloodPressure())
                .eqIfPresent(InpatientNursingRecordDO::getHeartRate, reqVO.getHeartRate())
                .eqIfPresent(InpatientNursingRecordDO::getRespiratoryRate, reqVO.getRespiratoryRate())
                .eqIfPresent(InpatientNursingRecordDO::getNursingContent, reqVO.getNursingContent())
                .eqIfPresent(InpatientNursingRecordDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(InpatientNursingRecordDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InpatientNursingRecordDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(InpatientNursingRecordDO::getRemark, reqVO.getRemark())
                .orderByDesc(InpatientNursingRecordDO::getNursingId));
    }

}
