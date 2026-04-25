package cn.iocoder.hospital.module.hospital.dal.mysql.inpatientsettlement;

import java.util.*;

import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.hospital.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientsettlement.InpatientSettlementDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientsettlement.vo.*;

/**
 * 濞达絽绻樺▍宀€绱掗幘鍓佹毈 Mapper
 *
 * @author Linli
 */
@Mapper
public interface InpatientSettlementMapper extends BaseMapperX<InpatientSettlementDO> {

    default PageResult<InpatientSettlementDO> selectPage(InpatientSettlementPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InpatientSettlementDO>()
                .eqIfPresent(InpatientSettlementDO::getInpatientId, reqVO.getInpatientId())
                .eqIfPresent(InpatientSettlementDO::getPatientId, reqVO.getPatientId())
                .eqIfPresent(InpatientSettlementDO::getSettlementNo, reqVO.getSettlementNo())
                .eqIfPresent(InpatientSettlementDO::getBedFee, reqVO.getBedFee())
                .eqIfPresent(InpatientSettlementDO::getDrugFee, reqVO.getDrugFee())
                .eqIfPresent(InpatientSettlementDO::getCheckFee, reqVO.getCheckFee())
                .eqIfPresent(InpatientSettlementDO::getTreatmentFee, reqVO.getTreatmentFee())
                .eqIfPresent(InpatientSettlementDO::getNursingFee, reqVO.getNursingFee())
                .eqIfPresent(InpatientSettlementDO::getOtherFee, reqVO.getOtherFee())
                .eqIfPresent(InpatientSettlementDO::getTotalFee, reqVO.getTotalFee())
                .eqIfPresent(InpatientSettlementDO::getDeposit, reqVO.getDeposit())
                .eqIfPresent(InpatientSettlementDO::getPayableFee, reqVO.getPayableFee())
                .eqIfPresent(InpatientSettlementDO::getPaidFee, reqVO.getPaidFee())
                .eqIfPresent(InpatientSettlementDO::getRefundFee, reqVO.getRefundFee())
                .eqIfPresent(InpatientSettlementDO::getPayType, reqVO.getPayType())
                .betweenIfPresent(InpatientSettlementDO::getSettlementTime, reqVO.getSettlementTime())
                .eqIfPresent(InpatientSettlementDO::getSettlementUserId, reqVO.getSettlementUserId())
                .eqIfPresent(InpatientSettlementDO::getInvoiceNo, reqVO.getInvoiceNo())
                .eqIfPresent(InpatientSettlementDO::getCreateBy, reqVO.getCreateBy())
                .betweenIfPresent(InpatientSettlementDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InpatientSettlementDO::getUpdateBy, reqVO.getUpdateBy())
                .eqIfPresent(InpatientSettlementDO::getRemark, reqVO.getRemark())
                .orderByDesc(InpatientSettlementDO::getSettlementId));
    }

}
