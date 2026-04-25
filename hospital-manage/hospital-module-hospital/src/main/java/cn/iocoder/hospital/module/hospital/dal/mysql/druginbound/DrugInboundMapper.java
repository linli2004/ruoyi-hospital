package cn.iocoder.hospital.module.hospital.dal.mysql.druginbound;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.druginbound.DrugInboundDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.druginbound.vo.*;

/**
 * 鑽搧鍏ュ簱 Mapper
 *
 * @author Linli
 */
@Mapper
public interface DrugInboundMapper extends BaseMapperX<DrugInboundDO> {

    default PageResult<DrugInboundDO> selectPage(DrugInboundPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DrugInboundDO>()
                .eqIfPresent(DrugInboundDO::getInboundNo, reqVO.getInboundNo())
                .eqIfPresent(DrugInboundDO::getDrugId, reqVO.getDrugId())
                .eqIfPresent(DrugInboundDO::getSupplierId, reqVO.getSupplierId())
                .eqIfPresent(DrugInboundDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(DrugInboundDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(DrugInboundDO::getTotalPrice, reqVO.getTotalPrice())
                .betweenIfPresent(DrugInboundDO::getInboundTime, reqVO.getInboundTime())
                .betweenIfPresent(DrugInboundDO::getExpireDate, reqVO.getExpireDate())
                .eqIfPresent(DrugInboundDO::getInboundUserId, reqVO.getInboundUserId())
                .eqIfPresent(DrugInboundDO::getCheckUserId, reqVO.getCheckUserId())
                .betweenIfPresent(DrugInboundDO::getCheckTime, reqVO.getCheckTime())
                .eqIfPresent(DrugInboundDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(DrugInboundDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DrugInboundDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(DrugInboundDO::getRemark, reqVO.getRemark())
                .orderByDesc(DrugInboundDO::getInboundId));
    }

}
