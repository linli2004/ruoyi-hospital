package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InpatientDrugDeliveryRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientDrugDeliveryDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InpatientDrugDeliveryDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InpatientDrugDeliveryMapper;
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
public class InpatientDrugDeliveryRpcServiceImpl implements InpatientDrugDeliveryRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InpatientDrugDeliveryRpcServiceImpl.class);

    @Resource
    private InpatientDrugDeliveryMapper inpatientDrugDeliveryMapper;

    @Override
    public InpatientDrugDeliveryDTO getById(Long deliveryId) {
        InpatientDrugDeliveryDO entity = inpatientDrugDeliveryMapper.selectById(deliveryId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InpatientDrugDeliveryDTO dto) {
        InpatientDrugDeliveryDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "deliveryId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inpatientDrugDeliveryMapper.insert(entity);
        logger.info("Create inpatient drug delivery, rows: {}", rows);
        return rows > 0;
    }

    @Override
    public boolean update(InpatientDrugDeliveryDTO dto) {
        if (dto.getDeliveryId() == null) {
            return false;
        }
        int rows = inpatientDrugDeliveryMapper.updateById(convertToDO(dto));
        logger.info("Update inpatient drug delivery: {}, rows: {}", dto.getDeliveryId(), rows);
        return rows > 0;
    }

    @Override
    public List<InpatientDrugDeliveryDTO> listByPatientId(Long patientId) {
        QueryWrapper<InpatientDrugDeliveryDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("delivery_time");
        return inpatientDrugDeliveryMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean confirmDelivery(Long deliveryId) {
        InpatientDrugDeliveryDO entity = inpatientDrugDeliveryMapper.selectById(deliveryId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "status", "completed");
        if (FieldCopier.getFieldValue(entity, "deliveryTime") == null) {
            FieldCopier.setFieldValue(entity, "deliveryTime", LocalDateTime.now());
        }
        int rows = inpatientDrugDeliveryMapper.updateById(entity);
        logger.info("Confirm drug delivery: {}, rows: {}", deliveryId, rows);
        return rows > 0;
    }

    private InpatientDrugDeliveryDTO convertToDTO(InpatientDrugDeliveryDO entity) {
        return FieldCopier.mapByField(entity, new InpatientDrugDeliveryDTO());
    }

    private InpatientDrugDeliveryDO convertToDO(InpatientDrugDeliveryDTO dto) {
        return FieldCopier.mapByField(dto, new InpatientDrugDeliveryDO());
    }
}
