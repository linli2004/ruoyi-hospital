package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InpatientSettlementRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientSettlementDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InpatientSettlementDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InpatientSettlementMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@XxlRpcService
@Service
public class InpatientSettlementRpcServiceImpl implements InpatientSettlementRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InpatientSettlementRpcServiceImpl.class);

    @Resource
    private InpatientSettlementMapper inpatientSettlementMapper;

    @Override
    public InpatientSettlementDTO getById(Long settlementId) {
        InpatientSettlementDO entity = inpatientSettlementMapper.selectById(settlementId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InpatientSettlementDTO dto) {
        InpatientSettlementDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "settlementId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inpatientSettlementMapper.insert(entity);
        logger.info("Create inpatient settlement: {}, rows: {}", dto.getSettlementNo(), rows);
        return rows > 0;
    }

    @Override
    public List<InpatientSettlementDTO> listByPatientId(Long patientId) {
        QueryWrapper<InpatientSettlementDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("settlement_time");
        return inpatientSettlementMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean settle(InpatientSettlementDTO dto) {
        if (dto.getSettlementId() == null) {
            return false;
        }
        InpatientSettlementDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "settlementStatus", "settled");
        if (FieldCopier.getFieldValue(entity, "settlementTime") == null) {
            FieldCopier.setFieldValue(entity, "settlementTime", LocalDateTime.now());
        }
        int rows = inpatientSettlementMapper.updateById(entity);
        logger.info("Settle inpatient settlement: {}, rows: {}", dto.getSettlementId(), rows);
        return rows > 0;
    }

    private InpatientSettlementDTO convertToDTO(InpatientSettlementDO entity) {
        return FieldCopier.mapByField(entity, new InpatientSettlementDTO());
    }

    private InpatientSettlementDO convertToDO(InpatientSettlementDTO dto) {
        return FieldCopier.mapByField(dto, new InpatientSettlementDO());
    }
}
