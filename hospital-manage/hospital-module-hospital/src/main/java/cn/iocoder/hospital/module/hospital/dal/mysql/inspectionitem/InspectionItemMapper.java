package cn.iocoder.hospital.module.hospital.dal.mysql.inspectionitem;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionitem.InspectionItemDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem.vo.*;

/**
 * 婵☆偀鍋撳Δ鐘茬焸閵嗗秹鎯?Mapper
 *
 * @author Linli
 */
@Mapper
public interface InspectionItemMapper extends BaseMapperX<InspectionItemDO> {

    default PageResult<InspectionItemDO> selectPage(InspectionItemPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectionItemDO>()
                .eqIfPresent(InspectionItemDO::getItemNo, reqVO.getItemNo())
                .likeIfPresent(InspectionItemDO::getItemName, reqVO.getItemName())
                .eqIfPresent(InspectionItemDO::getItemType, reqVO.getItemType())
                .eqIfPresent(InspectionItemDO::getItemPrice, reqVO.getItemPrice())
                .eqIfPresent(InspectionItemDO::getItemDesc, reqVO.getItemDesc())
                .eqIfPresent(InspectionItemDO::getStatus, reqVO.getStatus())
                .eqIfPresent(InspectionItemDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(InspectionItemDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectionItemDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(InspectionItemDO::getRemark, reqVO.getRemark())
                .orderByDesc(InspectionItemDO::getItemId));
    }

}
