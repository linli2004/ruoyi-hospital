package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InpatientRegistrationRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientRegistrationDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InpatientRegistrationDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InpatientRegistrationMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@XxlRpcService
@Service
public class InpatientRegistrationRpcServiceImpl implements InpatientRegistrationRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InpatientRegistrationRpcServiceImpl.class);

    @Resource
    private InpatientRegistrationMapper inpatientRegistrationMapper;

    @Override
    public InpatientRegistrationDTO getById(Long registrationId) {
        InpatientRegistrationDO entity = inpatientRegistrationMapper.selectById(registrationId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InpatientRegistrationDTO dto) {
        InpatientRegistrationDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "registrationId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inpatientRegistrationMapper.insert(entity);
        logger.info("Create inpatient registration: {}, rows: {}", dto.getRegistrationNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(InpatientRegistrationDTO dto) {
        if (dto.getRegistrationId() == null) {
            return false;
        }
        int rows = inpatientRegistrationMapper.updateById(convertToDO(dto));
        logger.info("Update inpatient registration: {}, rows: {}", dto.getRegistrationId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long registrationId) {
        InpatientRegistrationDO entity = inpatientRegistrationMapper.selectById(registrationId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = inpatientRegistrationMapper.updateById(entity);
        logger.info("Delete inpatient registration: {}, rows: {}", registrationId, rows);
        return rows > 0;
    }

    @Override
    public List<InpatientRegistrationDTO> listByPatientId(Long patientId) {
        QueryWrapper<InpatientRegistrationDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("admission_time");
        return inpatientRegistrationMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<InpatientRegistrationDTO> listByStatus(String status) {
        QueryWrapper<InpatientRegistrationDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("status", status);
        wrapper.orderByDesc("admission_time");
        return inpatientRegistrationMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean discharge(Long registrationId) {
        InpatientRegistrationDO entity = inpatientRegistrationMapper.selectById(registrationId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "status", "discharged");
        int rows = inpatientRegistrationMapper.updateById(entity);
        logger.info("Discharge inpatient registration: {}, rows: {}", registrationId, rows);
        return rows > 0;
    }

    private InpatientRegistrationDTO convertToDTO(InpatientRegistrationDO entity) {
        return FieldCopier.mapByField(entity, new InpatientRegistrationDTO());
    }

    private InpatientRegistrationDO convertToDO(InpatientRegistrationDTO dto) {
        return FieldCopier.mapByField(dto, new InpatientRegistrationDO());
    }
}
