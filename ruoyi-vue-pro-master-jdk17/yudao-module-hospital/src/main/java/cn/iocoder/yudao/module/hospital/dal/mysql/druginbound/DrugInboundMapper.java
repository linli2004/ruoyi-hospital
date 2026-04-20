package cn.iocoder.yudao.module.hospital.dal.mysql.druginbound;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.druginbound.DrugInboundDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.druginbound.vo.*;

/**
 * 鑽搧鍏ュ簱 Mapper
 *
 * @author 鏋楁紦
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
                .betweenIfPresent(DrugInboundDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DrugInboundDO::getRemark, reqVO.getRemark())
                .orderByDesc(DrugInboundDO::getInboundId));
    }

}