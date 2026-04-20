package cn.iocoder.yudao.module.hospital.dal.mysql.inspectionapply;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.inspectionapply.InspectionApplyDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.inspectionapply.vo.*;

/**
 * 婵☆偀鍋撳Δ鐘茬灱閺佺數鎷?Mapper
 *
 * @author 闁哄顨嗙槐? */
@Mapper
public interface InspectionApplyMapper extends BaseMapperX<InspectionApplyDO> {

    default PageResult<InspectionApplyDO> selectPage(InspectionApplyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectionApplyDO>()
                .eqIfPresent(InspectionApplyDO::getApplyNo, reqVO.getApplyNo())
                .eqIfPresent(InspectionApplyDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(InspectionApplyDO::getRelatedId, reqVO.getRelatedId())
                .eqIfPresent(InspectionApplyDO::getApplyType, reqVO.getApplyType())
                .eqIfPresent(InspectionApplyDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(InspectionApplyDO::getDoctorId, reqVO.getDoctorId())
                .betweenIfPresent(InspectionApplyDO::getApplyTime, reqVO.getApplyTime())
                .eqIfPresent(InspectionApplyDO::getInspectionItems, reqVO.getInspectionItems())
                .eqIfPresent(InspectionApplyDO::getTotalPrice, reqVO.getTotalPrice())
                .eqIfPresent(InspectionApplyDO::getStatus, reqVO.getStatus())
                .eqIfPresent(InspectionApplyDO::getInspectionUserId, reqVO.getInspectionUserId())
                .betweenIfPresent(InspectionApplyDO::getCompleteTime, reqVO.getCompleteTime())
                .eqIfPresent(InspectionApplyDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(InspectionApplyDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectionApplyDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(InspectionApplyDO::getRemark, reqVO.getRemark())
                .orderByDesc(InspectionApplyDO::getApplyId));
    }

}
