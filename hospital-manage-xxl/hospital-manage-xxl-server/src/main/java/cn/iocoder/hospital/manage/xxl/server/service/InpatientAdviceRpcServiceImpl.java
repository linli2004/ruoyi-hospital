package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InpatientAdviceRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientAdviceDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InpatientAdviceDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InpatientAdviceMapper;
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
public class InpatientAdviceRpcServiceImpl implements InpatientAdviceRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InpatientAdviceRpcServiceImpl.class);

    @Resource
    private InpatientAdviceMapper inpatientAdviceMapper;

    @Override
    public InpatientAdviceDTO getById(Long adviceId) {
        InpatientAdviceDO entity = inpatientAdviceMapper.selectById(adviceId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InpatientAdviceDTO dto) {
        InpatientAdviceDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "adviceId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inpatientAdviceMapper.insert(entity);
        logger.info("Create inpatient advice: {}, rows: {}", dto.getAdviceNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(InpatientAdviceDTO dto) {
        if (dto.getAdviceId() == null) {
            return false;
        }
        int rows = inpatientAdviceMapper.updateById(convertToDO(dto));
        logger.info("Update inpatient advice: {}, rows: {}", dto.getAdviceId(), rows);
        return rows > 0;
    }

    @Override
    public boolean stopAdvice(Long adviceId, String reason) {
        InpatientAdviceDO entity = inpatientAdviceMapper.selectById(adviceId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "status", "stopped");
        FieldCopier.setFieldValue(entity, "stopTime", LocalDateTime.now());
        FieldCopier.setFieldValue(entity, "remark", reason);
        int rows = inpatientAdviceMapper.updateById(entity);
        logger.info("Stop inpatient advice: {}, rows: {}", adviceId, rows);
        return rows > 0;
    }

    @Override
    public List<InpatientAdviceDTO> listByPatientId(Long patientId) {
        QueryWrapper<InpatientAdviceDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("start_time");
        return inpatientAdviceMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<InpatientAdviceDTO> listByStatus(String status) {
        QueryWrapper<InpatientAdviceDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("status", status);
        wrapper.orderByDesc("start_time");
        return inpatientAdviceMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private InpatientAdviceDTO convertToDTO(InpatientAdviceDO entity) {
        return FieldCopier.mapByField(entity, new InpatientAdviceDTO());
    }

    private InpatientAdviceDO convertToDO(InpatientAdviceDTO dto) {
        return FieldCopier.mapByField(dto, new InpatientAdviceDO());
    }
}
