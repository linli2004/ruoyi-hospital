package cn.iocoder.hospital.module.hospital.dal.mysql.drug;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.drug.DrugDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.drug.vo.*;

/**
 * 鑽搧 Mapper
 *
 * @author Linli
 */
@Mapper
public interface DrugMapper extends BaseMapperX<DrugDO> {

    default PageResult<DrugDO> selectPage(DrugPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DrugDO>()
                .eqIfPresent(DrugDO::getDrugNo, reqVO.getDrugNo())
                .likeIfPresent(DrugDO::getDrugName, reqVO.getDrugName())
                .eqIfPresent(DrugDO::getSpecification, reqVO.getSpecification())
                .eqIfPresent(DrugDO::getManufacturer, reqVO.getManufacturer())
                .eqIfPresent(DrugDO::getDosageForm, reqVO.getDosageForm())
                .eqIfPresent(DrugDO::getDrugType, reqVO.getDrugType())
                .eqIfPresent(DrugDO::getUnit, reqVO.getUnit())
                .eqIfPresent(DrugDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(DrugDO::getStock, reqVO.getStock())
                .eqIfPresent(DrugDO::getWarningStock, reqVO.getWarningStock())
                .betweenIfPresent(DrugDO::getExpireDate, reqVO.getExpireDate())
                .eqIfPresent(DrugDO::getAllergyTips, reqVO.getAllergyTips())
                .eqIfPresent(DrugDO::getStatus, reqVO.getStatus())
                .eqIfPresent(DrugDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(DrugDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DrugDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(DrugDO::getRemark, reqVO.getRemark())
                .orderByDesc(DrugDO::getDrugId));
    }

}
