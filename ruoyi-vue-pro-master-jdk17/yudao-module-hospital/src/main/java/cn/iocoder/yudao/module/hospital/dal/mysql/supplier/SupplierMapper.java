package cn.iocoder.yudao.module.hospital.dal.mysql.supplier;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.hospital.dal.dataobject.supplier.SupplierDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.hospital.controller.admin.supplier.vo.*;

/**
 * 濞撴碍绋戠花鏌ュ疮?Mapper
 *
 * @author 闁哄顨嗙槐? */
@Mapper
public interface SupplierMapper extends BaseMapperX<SupplierDO> {

    default PageResult<SupplierDO> selectPage(SupplierPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SupplierDO>()
                .likeIfPresent(SupplierDO::getSupplierName, reqVO.getSupplierName())
                .eqIfPresent(SupplierDO::getContactPerson, reqVO.getContactPerson())
                .eqIfPresent(SupplierDO::getPhone, reqVO.getPhone())
                .eqIfPresent(SupplierDO::getAddress, reqVO.getAddress())
                .eqIfPresent(SupplierDO::getQualification, reqVO.getQualification())
                .eqIfPresent(SupplierDO::getQualificationExpire, reqVO.getQualificationExpire())
                .eqIfPresent(SupplierDO::getCreditRating, reqVO.getCreditRating())
                .eqIfPresent(SupplierDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SupplierDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(SupplierDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SupplierDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(SupplierDO::getRemark, reqVO.getRemark())
                .orderByDesc(SupplierDO::getSupplierId));
    }

}
