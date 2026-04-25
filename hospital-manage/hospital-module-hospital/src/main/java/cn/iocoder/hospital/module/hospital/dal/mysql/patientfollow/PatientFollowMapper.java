package cn.iocoder.hospital.module.hospital.dal.mysql.patientfollow;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.patientfollow.PatientFollowDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.patientfollow.vo.*;

/**
 * 闁诡噯缍€閳ь剙鎳樺▓銏㈡媼?Mapper
 *
 * @author Linli
 */
@Mapper
public interface PatientFollowMapper extends BaseMapperX<PatientFollowDO> {

    default PageResult<PatientFollowDO> selectPage(PatientFollowPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatientFollowDO>()
                .eqIfPresent(PatientFollowDO::getPatientId, reqVO.getPatientId())
                .betweenIfPresent(PatientFollowDO::getFollowTime, reqVO.getFollowTime())
                .eqIfPresent(PatientFollowDO::getFollowType, reqVO.getFollowType())
                .eqIfPresent(PatientFollowDO::getFollowContent, reqVO.getFollowContent())
                .betweenIfPresent(PatientFollowDO::getNextFollowTime, reqVO.getNextFollowTime())
                .eqIfPresent(PatientFollowDO::getFollowUserId, reqVO.getFollowUserId())
                .eqIfPresent(PatientFollowDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(PatientFollowDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(PatientFollowDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(PatientFollowDO::getRemark, reqVO.getRemark())
                .orderByDesc(PatientFollowDO::getFollowId));
    }

}
