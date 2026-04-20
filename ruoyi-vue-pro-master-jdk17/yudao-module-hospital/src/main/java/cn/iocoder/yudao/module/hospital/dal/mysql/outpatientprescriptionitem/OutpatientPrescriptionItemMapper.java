package cn.iocoder.yudao.module.hospital.dal.mysql.outpatientprescriptionitem;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientprescriptionitem.OutpatientPrescriptionItemDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.outpatientprescriptionitem.vo.*;

/**
 * 濠㈣泛瀚弻鐔煎及鎼达絿鐭?Mapper
 *
 * @author 闁哄顨嗙槐? */
@Mapper
public interface OutpatientPrescriptionItemMapper extends BaseMapperX<OutpatientPrescriptionItemDO> {

    default PageResult<OutpatientPrescriptionItemDO> selectPage(OutpatientPrescriptionItemPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OutpatientPrescriptionItemDO>()
                .eqIfPresent(OutpatientPrescriptionItemDO::getPrescriptionId, reqVO.getPrescriptionId())
                .eqIfPresent(OutpatientPrescriptionItemDO::getDrugId, reqVO.getDrugId())
                .likeIfPresent(OutpatientPrescriptionItemDO::getDrugName, reqVO.getDrugName())
                .eqIfPresent(OutpatientPrescriptionItemDO::getSpecification, reqVO.getSpecification())
                .eqIfPresent(OutpatientPrescriptionItemDO::getDosage, reqVO.getDosage())
                .eqIfPresent(OutpatientPrescriptionItemDO::getDosageUnit, reqVO.getDosageUnit())
                .eqIfPresent(OutpatientPrescriptionItemDO::getUsage, reqVO.getUsage())
                .eqIfPresent(OutpatientPrescriptionItemDO::getUsageFrequency, reqVO.getUsageFrequency())
                .eqIfPresent(OutpatientPrescriptionItemDO::getCourse, reqVO.getCourse())
                .eqIfPresent(OutpatientPrescriptionItemDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(OutpatientPrescriptionItemDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(OutpatientPrescriptionItemDO::getTotalPrice, reqVO.getTotalPrice())
                .eqIfPresent(OutpatientPrescriptionItemDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(OutpatientPrescriptionItemDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OutpatientPrescriptionItemDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(OutpatientPrescriptionItemDO::getRemark, reqVO.getRemark())
                .orderByDesc(OutpatientPrescriptionItemDO::getItemId));
    }

}
