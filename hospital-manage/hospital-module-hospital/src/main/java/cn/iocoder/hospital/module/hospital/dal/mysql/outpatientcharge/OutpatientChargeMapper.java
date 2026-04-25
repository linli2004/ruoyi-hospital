package cn.iocoder.hospital.module.hospital.dal.mysql.outpatientcharge;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientcharge.OutpatientChargeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientcharge.vo.*;

/**
 * 闂傚倶鍔忛惁鏍绩閹澘鐎?Mapper
 *
 * @author Linli
 */
@Mapper
public interface OutpatientChargeMapper extends BaseMapperX<OutpatientChargeDO> {

    default PageResult<OutpatientChargeDO> selectPage(OutpatientChargePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OutpatientChargeDO>()
                .eqIfPresent(OutpatientChargeDO::getRegistrationId, reqVO.getRegistrationId())
                .eqIfPresent(OutpatientChargeDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(OutpatientChargeDO::getChargeNo, reqVO.getChargeNo())
                .eqIfPresent(OutpatientChargeDO::getRegistrationFee, reqVO.getRegistrationFee())
                .eqIfPresent(OutpatientChargeDO::getDrugFee, reqVO.getDrugFee())
                .eqIfPresent(OutpatientChargeDO::getCheckFee, reqVO.getCheckFee())
                .eqIfPresent(OutpatientChargeDO::getTotalFee, reqVO.getTotalFee())
                .eqIfPresent(OutpatientChargeDO::getPayType, reqVO.getPayType())
                .eqIfPresent(OutpatientChargeDO::getPayStatus, reqVO.getPayStatus())
                .betweenIfPresent(OutpatientChargeDO::getPayTime, reqVO.getPayTime())
                .betweenIfPresent(OutpatientChargeDO::getRefundTime, reqVO.getRefundTime())
                .eqIfPresent(OutpatientChargeDO::getRefundReason, reqVO.getRefundReason())
                .eqIfPresent(OutpatientChargeDO::getChargeUserId, reqVO.getChargeUserId())
                .eqIfPresent(OutpatientChargeDO::getInvoiceNo, reqVO.getInvoiceNo())
                .eqIfPresent(OutpatientChargeDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(OutpatientChargeDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OutpatientChargeDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(OutpatientChargeDO::getRemark, reqVO.getRemark())
                .orderByDesc(OutpatientChargeDO::getChargeId));
    }

}
