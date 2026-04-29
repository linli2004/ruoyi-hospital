package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.OutpatientMedicalRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientMedicalRecordDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientMedicalRecordDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.OutpatientMedicalRecordMapper;
import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@XxlRpcService
@Service
public class OutpatientMedicalRecordRpcServiceImpl implements OutpatientMedicalRecordRpcService {
    private static final Logger logger = LoggerFactory.getLogger(OutpatientMedicalRecordRpcServiceImpl.class);
    @Resource private OutpatientMedicalRecordMapper mapper;

    @Override public OutpatientMedicalRecordDTO getById(Long recordId) {
        OutpatientMedicalRecordDO entity = mapper.selectById(recordId);
        if (entity == null) return null;
        return convertToDTO(entity);
    }
    @Override public boolean create(OutpatientMedicalRecordDTO dto) {
        OutpatientMedicalRecordDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "recordId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = mapper.insert(entity);
        logger.info("Create medical record, rows: {}", rows);
        return rows > 0;
    }
    @Override public boolean update(OutpatientMedicalRecordDTO dto) {
        if (dto.getRecordId() == null) return false;
        int rows = mapper.updateById(convertToDO(dto));
        logger.info("Update medical record, rows: {}", rows);
        return rows > 0;
    }
    @Override public boolean delete(Long recordId) {
        OutpatientMedicalRecordDO entity = mapper.selectById(recordId);
        if (entity == null) return false;
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = mapper.updateById(entity);
        return rows > 0;
    }
    @Override public List<OutpatientMedicalRecordDTO> listByPatientId(Long patientId) {
        return mapper.selectByPatientId(patientId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    @Override public List<OutpatientMedicalRecordDTO> listByDoctorId(Long doctorId) {
        return mapper.selectByDoctorId(doctorId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    private OutpatientMedicalRecordDTO convertToDTO(OutpatientMedicalRecordDO e) {
        return FieldCopier.mapByField(e, new OutpatientMedicalRecordDTO());
    }
    private OutpatientMedicalRecordDO convertToDO(OutpatientMedicalRecordDTO d) {
        return FieldCopier.mapByField(d, new OutpatientMedicalRecordDO());
    }
}
