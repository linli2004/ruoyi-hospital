package cn.iocoder.yudao.module.hospital.dal.mysql.drugscrap;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.drugscrap.DrugScrapDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.drugscrap.vo.*;

/**
 * 闁肩瓔鍨伴幖褔骞庨妷銉х啲 Mapper
 *
 * @author 闁哄顨嗙槐? */
@Mapper
public interface DrugScrapMapper extends BaseMapperX<DrugScrapDO> {

    default PageResult<DrugScrapDO> selectPage(DrugScrapPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DrugScrapDO>()
                .eqIfPresent(DrugScrapDO::getScrapNo, reqVO.getScrapNo())
                .eqIfPresent(DrugScrapDO::getDrugId, reqVO.getDrugId())
                .eqIfPresent(DrugScrapDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(DrugScrapDO::getScrapReason, reqVO.getScrapReason())
                .betweenIfPresent(DrugScrapDO::getScrapTime, reqVO.getScrapTime())
                .eqIfPresent(DrugScrapDO::getScrapUserId, reqVO.getScrapUserId())
                .eqIfPresent(DrugScrapDO::getApproveUserId, reqVO.getApproveUserId())
                .betweenIfPresent(DrugScrapDO::getApproveTime, reqVO.getApproveTime())
                .eqIfPresent(DrugScrapDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(DrugScrapDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DrugScrapDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(DrugScrapDO::getRemark, reqVO.getRemark())
                .orderByDesc(DrugScrapDO::getScrapId));
    }

}
