package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.OutpatientPrescriptionRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientPrescriptionDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientPrescriptionDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.OutpatientPrescriptionMapper;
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
public class OutpatientPrescriptionRpcServiceImpl implements OutpatientPrescriptionRpcService {

    private static final Logger logger = LoggerFactory.getLogger(OutpatientPrescriptionRpcServiceImpl.class);

    @Resource
    private OutpatientPrescriptionMapper outpatientPrescriptionMapper;

    @Override
    public OutpatientPrescriptionDTO getById(Long prescriptionId) {
        OutpatientPrescriptionDO entity = outpatientPrescriptionMapper.selectById(prescriptionId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(OutpatientPrescriptionDTO dto) {
        OutpatientPrescriptionDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "prescriptionId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = outpatientPrescriptionMapper.insert(entity);
        logger.info("Create outpatient prescription: {}, rows: {}", dto.getPrescriptionNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(OutpatientPrescriptionDTO dto) {
        if (dto.getPrescriptionId() == null) {
            return false;
        }
        int rows = outpatientPrescriptionMapper.updateById(convertToDO(dto));
        logger.info("Update outpatient prescription: {}, rows: {}", dto.getPrescriptionId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long prescriptionId) {
        OutpatientPrescriptionDO entity = outpatientPrescriptionMapper.selectById(prescriptionId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = outpatientPrescriptionMapper.updateById(entity);
        logger.info("Delete outpatient prescription: {}, rows: {}", prescriptionId, rows);
        return rows > 0;
    }

    @Override
    public List<OutpatientPrescriptionDTO> listByPatientId(Long patientId) {
        QueryWrapper<OutpatientPrescriptionDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("prescription_date");
        return outpatientPrescriptionMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<OutpatientPrescriptionDTO> listByDoctorId(Long doctorId) {
        QueryWrapper<OutpatientPrescriptionDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("doctor_id", doctorId);
        wrapper.orderByDesc("prescription_date");
        return outpatientPrescriptionMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean dispense(Long prescriptionId) {
        OutpatientPrescriptionDO entity = outpatientPrescriptionMapper.selectById(prescriptionId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "status", "dispensed");
        int rows = outpatientPrescriptionMapper.updateById(entity);
        logger.info("Dispense outpatient prescription: {}, rows: {}", prescriptionId, rows);
        return rows > 0;
    }

    private OutpatientPrescriptionDTO convertToDTO(OutpatientPrescriptionDO entity) {
        return FieldCopier.mapByField(entity, new OutpatientPrescriptionDTO());
    }

    private OutpatientPrescriptionDO convertToDO(OutpatientPrescriptionDTO dto) {
        return FieldCopier.mapByField(dto, new OutpatientPrescriptionDO());
    }
}
