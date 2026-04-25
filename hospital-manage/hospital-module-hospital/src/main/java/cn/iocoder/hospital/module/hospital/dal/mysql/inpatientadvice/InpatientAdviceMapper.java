package cn.iocoder.hospital.module.hospital.dal.mysql.inpatientadvice;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientadvice.InpatientAdviceDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientadvice.vo.*;

/**
 * 濞达絽绻樺▍宀勫礌鐠囧弶楔 Mapper
 *
 * @author Linli
 */
@Mapper
public interface InpatientAdviceMapper extends BaseMapperX<InpatientAdviceDO> {

    default PageResult<InpatientAdviceDO> selectPage(InpatientAdvicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InpatientAdviceDO>()
                .eqIfPresent(InpatientAdviceDO::getInpatientId, reqVO.getInpatientId())
                .eqIfPresent(InpatientAdviceDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(InpatientAdviceDO::getDoctorId, reqVO.getDoctorId())
                .eqIfPresent(InpatientAdviceDO::getAdviceNo, reqVO.getAdviceNo())
                .eqIfPresent(InpatientAdviceDO::getAdviceType, reqVO.getAdviceType())
                .eqIfPresent(InpatientAdviceDO::getAdviceContent, reqVO.getAdviceContent())
                .betweenIfPresent(InpatientAdviceDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(InpatientAdviceDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(InpatientAdviceDO::getStatus, reqVO.getStatus())
                .eqIfPresent(InpatientAdviceDO::getExecuteUserId, reqVO.getExecuteUserId())
                .betweenIfPresent(InpatientAdviceDO::getExecuteTime, reqVO.getExecuteTime())
                .eqIfPresent(InpatientAdviceDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(InpatientAdviceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InpatientAdviceDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(InpatientAdviceDO::getRemark, reqVO.getRemark())
                .orderByDesc(InpatientAdviceDO::getAdviceId));
    }

}
