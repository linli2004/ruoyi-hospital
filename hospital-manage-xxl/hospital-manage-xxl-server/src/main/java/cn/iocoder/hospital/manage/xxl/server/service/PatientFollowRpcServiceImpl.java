package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.PatientFollowRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientFollowDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.PatientFollowDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.PatientFollowMapper;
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
public class PatientFollowRpcServiceImpl implements PatientFollowRpcService {

    private static final Logger logger = LoggerFactory.getLogger(PatientFollowRpcServiceImpl.class);

    @Resource
    private PatientFollowMapper patientFollowMapper;

    @Override
    public PatientFollowDTO getById(Long followId) {
        PatientFollowDO entity = patientFollowMapper.selectById(followId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(PatientFollowDTO dto) {
        PatientFollowDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "followId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        if (FieldCopier.getFieldValue(entity, "followStatus") == null) {
            FieldCopier.setFieldValue(entity, "followStatus", "pending");
        }
        int rows = patientFollowMapper.insert(entity);
        logger.info("Create patient follow, rows: {}", rows);
        return rows > 0;
    }

    @Override
    public boolean update(PatientFollowDTO dto) {
        if (dto.getFollowId() == null) {
            return false;
        }
        int rows = patientFollowMapper.updateById(convertToDO(dto));
        logger.info("Update patient follow: {}, rows: {}", dto.getFollowId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long followId) {
        PatientFollowDO entity = patientFollowMapper.selectById(followId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = patientFollowMapper.updateById(entity);
        logger.info("Delete patient follow: {}, rows: {}", followId, rows);
        return rows > 0;
    }

    @Override
    public List<PatientFollowDTO> listByPatientId(Long patientId) {
        QueryWrapper<PatientFollowDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("follow_time");
        return patientFollowMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PatientFollowDTO> listByDoctorId(Long doctorId) {
        QueryWrapper<PatientFollowDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("doctor_id", doctorId);
        wrapper.orderByDesc("follow_time");
        return patientFollowMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PatientFollowDTO> listPendingFollows() {
        QueryWrapper<PatientFollowDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("follow_status", "pending");
        wrapper.orderByAsc("next_follow_time");
        return patientFollowMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean completeFollow(Long followId, String result) {
        PatientFollowDO entity = patientFollowMapper.selectById(followId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "followStatus", "completed");
        FieldCopier.setFieldValue(entity, "followResult", result);
        int rows = patientFollowMapper.updateById(entity);
        logger.info("Complete patient follow: {}, rows: {}", followId, rows);
        return rows > 0;
    }

    private PatientFollowDTO convertToDTO(PatientFollowDO entity) {
        return FieldCopier.mapByField(entity, new PatientFollowDTO());
    }

    private PatientFollowDO convertToDO(PatientFollowDTO dto) {
        return FieldCopier.mapByField(dto, new PatientFollowDO());
    }
}
