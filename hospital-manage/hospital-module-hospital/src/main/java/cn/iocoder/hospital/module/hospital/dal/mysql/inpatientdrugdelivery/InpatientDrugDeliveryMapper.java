package cn.iocoder.hospital.module.hospital.dal.mysql.inpatientdrugdelivery;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientdrugdelivery.InpatientDrugDeliveryDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientdrugdelivery.vo.*;

/**
 * 濞达絽绻樺▍宀勫矗閹达絽绁?Mapper
 *
 * @author Linli
 */
@Mapper
public interface InpatientDrugDeliveryMapper extends BaseMapperX<InpatientDrugDeliveryDO> {

    default PageResult<InpatientDrugDeliveryDO> selectPage(InpatientDrugDeliveryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InpatientDrugDeliveryDO>()
                .eqIfPresent(InpatientDrugDeliveryDO::getInpatientId, reqVO.getInpatientId())
                .eqIfPresent(InpatientDrugDeliveryDO::getAdviceId, reqVO.getAdviceId())
                .eqIfPresent(InpatientDrugDeliveryDO::getDrugId, reqVO.getDrugId())
                .likeIfPresent(InpatientDrugDeliveryDO::getDrugName, reqVO.getDrugName())
                .eqIfPresent(InpatientDrugDeliveryDO::getSpecification, reqVO.getSpecification())
                .eqIfPresent(InpatientDrugDeliveryDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(InpatientDrugDeliveryDO::getDosage, reqVO.getDosage())
                .eqIfPresent(InpatientDrugDeliveryDO::getDosageUnit, reqVO.getDosageUnit())
                .eqIfPresent(InpatientDrugDeliveryDO::getUsage, reqVO.getUsage())
                .betweenIfPresent(InpatientDrugDeliveryDO::getDeliveryTime, reqVO.getDeliveryTime())
                .eqIfPresent(InpatientDrugDeliveryDO::getPharmacistId, reqVO.getPharmacistId())
                .eqIfPresent(InpatientDrugDeliveryDO::getNurseId, reqVO.getNurseId())
                .eqIfPresent(InpatientDrugDeliveryDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(InpatientDrugDeliveryDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InpatientDrugDeliveryDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(InpatientDrugDeliveryDO::getRemark, reqVO.getRemark())
                .orderByDesc(InpatientDrugDeliveryDO::getDeliveryId));
    }

}
