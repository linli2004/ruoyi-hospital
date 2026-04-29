package cn.iocoder.hospital.module.hospital.dal.mysql.outpatientprescriptionitem;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescriptionitem.OutpatientPrescriptionItemDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientprescriptionitem.vo.*;

/**
 * 濠㈣泛瀚弻鐔煎及鎼达絿鐭?Mapper
 *
 * @author Linli
 */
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
                .eqIfPresent(OutpatientPrescriptionItemDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(OutpatientPrescriptionItemDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OutpatientPrescriptionItemDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(OutpatientPrescriptionItemDO::getRemark, reqVO.getRemark())
                .orderByDesc(OutpatientPrescriptionItemDO::getItemId));
    }

}
