package cn.iocoder.hospital.module.hospital.dal.mysql.inspectionreport;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionreport.InspectionReportDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionreport.vo.*;

/**
 * 婵☆偀鍋撳Δ鐘叉湰婵倝宕?Mapper
 *
 * @author Linli
 */
@Mapper
public interface InspectionReportMapper extends BaseMapperX<InspectionReportDO> {

    default PageResult<InspectionReportDO> selectPage(InspectionReportPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectionReportDO>()
                .eqIfPresent(InspectionReportDO::getApplyId, reqVO.getApplyId())
                .eqIfPresent(InspectionReportDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(InspectionReportDO::getItemId, reqVO.getItemId())
                .likeIfPresent(InspectionReportDO::getItemName, reqVO.getItemName())
                .eqIfPresent(InspectionReportDO::getInspectionResult, reqVO.getInspectionResult())
                .eqIfPresent(InspectionReportDO::getReferenceRange, reqVO.getReferenceRange())
                .eqIfPresent(InspectionReportDO::getResultDesc, reqVO.getResultDesc())
                .betweenIfPresent(InspectionReportDO::getReportTime, reqVO.getReportTime())
                .eqIfPresent(InspectionReportDO::getCheckUserId, reqVO.getCheckUserId())
                .eqIfPresent(InspectionReportDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(InspectionReportDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectionReportDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(InspectionReportDO::getRemark, reqVO.getRemark())
                .orderByDesc(InspectionReportDO::getReportId));
    }

}
