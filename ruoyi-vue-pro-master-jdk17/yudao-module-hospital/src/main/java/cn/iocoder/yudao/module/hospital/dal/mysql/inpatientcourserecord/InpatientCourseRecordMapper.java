package cn.iocoder.yudao.module.hospital.dal.mysql.inpatientcourserecord;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientcourserecord.InpatientCourseRecordDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.inpatientcourserecord.vo.*;

/**
 * 闁汇儱鎳愰埢鑲╂媼閺夎法绉?Mapper
 *
 * @author 闁哄顨嗙槐? */
@Mapper
public interface InpatientCourseRecordMapper extends BaseMapperX<InpatientCourseRecordDO> {

    default PageResult<InpatientCourseRecordDO> selectPage(InpatientCourseRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InpatientCourseRecordDO>()
                .eqIfPresent(InpatientCourseRecordDO::getInpatientId, reqVO.getInpatientId())
                .eqIfPresent(InpatientCourseRecordDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(InpatientCourseRecordDO::getDoctorId, reqVO.getDoctorId())
                .betweenIfPresent(InpatientCourseRecordDO::getRecordTime, reqVO.getRecordTime())
                .eqIfPresent(InpatientCourseRecordDO::getCourseContent, reqVO.getCourseContent())
                .eqIfPresent(InpatientCourseRecordDO::getTemperature, reqVO.getTemperature())
                .eqIfPresent(InpatientCourseRecordDO::getBloodPressure, reqVO.getBloodPressure())
                .eqIfPresent(InpatientCourseRecordDO::getHeartRate, reqVO.getHeartRate())
                .eqIfPresent(InpatientCourseRecordDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(InpatientCourseRecordDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InpatientCourseRecordDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(InpatientCourseRecordDO::getRemark, reqVO.getRemark())
                .orderByDesc(InpatientCourseRecordDO::getCourseId));
    }

}
