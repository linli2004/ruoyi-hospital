package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.PatientRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.PatientDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.PatientMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@XxlRpcService
@Service
public class PatientRpcServiceImpl implements PatientRpcService {
    
    private static final Logger logger = LoggerFactory.getLogger(PatientRpcServiceImpl.class);

    @Resource
    private PatientMapper patientMapper;

    @Override
    public PatientDTO getById(Long patientId) {
        PatientDO patientDO = patientMapper.selectById(patientId);
        if (patientDO == null) {
            return null;
        }
        return convertToDTO(patientDO);
    }

    @Override
    public boolean create(PatientDTO patientDTO) {
        PatientDO patientDO = convertToDO(patientDTO);
        FieldCopier.setFieldValue(patientDO, "patientId", null);
        FieldCopier.setFieldValue(patientDO, "deleted", 0);
        int rows = patientMapper.insert(patientDO);
        logger.info("Create patient: {}, rows: {}", patientDTO.getPatientName(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(PatientDTO patientDTO) {
        if (patientDTO.getPatientId() == null) {
            return false;
        }
        PatientDO patientDO = convertToDO(patientDTO);
        int rows = patientMapper.updateById(patientDO);
        logger.info("Update patient: {}, rows: {}", patientDTO.getPatientId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long patientId) {
        PatientDO patientDO = patientMapper.selectById(patientId);
        if (patientDO == null) {
            return false;
        }
        FieldCopier.setFieldValue(patientDO, "deleted", 1);
        int rows = patientMapper.updateById(patientDO);
        logger.info("Delete patient: {}, rows: {}", patientId, rows);
        return rows > 0;
    }

    @Override
    public List<PatientDTO> list() {
        QueryWrapper<PatientDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("create_time");
        List<PatientDO> list = patientMapper.selectList(wrapper);
        return list.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PatientDTO> listByPatientType(String patientType) {
        List<PatientDO> list = patientMapper.selectByPatientType(patientType);
        return list.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private PatientDTO convertToDTO(PatientDO patientDO) {
        return FieldCopier.mapByField(patientDO, new PatientDTO());
    }

    private PatientDO convertToDO(PatientDTO patientDTO) {
        return FieldCopier.mapByField(patientDTO, new PatientDO());
    }
}
