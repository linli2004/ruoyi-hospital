package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InpatientNursingRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientNursingRecordDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InpatientNursingRecordDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InpatientNursingRecordMapper;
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
public class InpatientNursingRecordRpcServiceImpl implements InpatientNursingRecordRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InpatientNursingRecordRpcServiceImpl.class);

    @Resource
    private InpatientNursingRecordMapper inpatientNursingRecordMapper;

    @Override
    public InpatientNursingRecordDTO getById(Long recordId) {
        InpatientNursingRecordDO entity = inpatientNursingRecordMapper.selectById(recordId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InpatientNursingRecordDTO dto) {
        InpatientNursingRecordDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "recordId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inpatientNursingRecordMapper.insert(entity);
        logger.info("Create inpatient nursing record, rows: {}", rows);
        return rows > 0;
    }

    @Override
    public List<InpatientNursingRecordDTO> listByPatientId(Long patientId) {
        QueryWrapper<InpatientNursingRecordDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("record_time");
        return inpatientNursingRecordMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<InpatientNursingRecordDTO> listByNurseId(Long nurseId) {
        QueryWrapper<InpatientNursingRecordDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("nurse_id", nurseId);
        wrapper.orderByDesc("record_time");
        return inpatientNursingRecordMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private InpatientNursingRecordDTO convertToDTO(InpatientNursingRecordDO entity) {
        return FieldCopier.mapByField(entity, new InpatientNursingRecordDTO());
    }

    private InpatientNursingRecordDO convertToDO(InpatientNursingRecordDTO dto) {
        return FieldCopier.mapByField(dto, new InpatientNursingRecordDO());
    }
}
