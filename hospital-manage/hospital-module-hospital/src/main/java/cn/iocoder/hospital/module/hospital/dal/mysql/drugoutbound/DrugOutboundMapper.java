package cn.iocoder.hospital.module.hospital.dal.mysql.drugoutbound;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drugoutbound.DrugOutboundDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.drugoutbound.vo.*;

/**
 * 闁肩瓔鍨伴幖褔宕欓崫鍕皑 Mapper
 *
 * @author Linli
 */
@Mapper
public interface DrugOutboundMapper extends BaseMapperX<DrugOutboundDO> {

    default PageResult<DrugOutboundDO> selectPage(DrugOutboundPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DrugOutboundDO>()
                .eqIfPresent(DrugOutboundDO::getOutboundNo, reqVO.getOutboundNo())
                .eqIfPresent(DrugOutboundDO::getDrugId, reqVO.getDrugId())
                .eqIfPresent(DrugOutboundDO::getOutboundType, reqVO.getOutboundType())
                .eqIfPresent(DrugOutboundDO::getRelatedId, reqVO.getRelatedId())
                .eqIfPresent(DrugOutboundDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(DrugOutboundDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(DrugOutboundDO::getTotalPrice, reqVO.getTotalPrice())
                .betweenIfPresent(DrugOutboundDO::getOutboundTime, reqVO.getOutboundTime())
                .eqIfPresent(DrugOutboundDO::getOutboundUserId, reqVO.getOutboundUserId())
                .eqIfPresent(DrugOutboundDO::getReceiveUserId, reqVO.getReceiveUserId())
                .eqIfPresent(DrugOutboundDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(DrugOutboundDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DrugOutboundDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(DrugOutboundDO::getRemark, reqVO.getRemark())
                .orderByDesc(DrugOutboundDO::getOutboundId));
    }

}
