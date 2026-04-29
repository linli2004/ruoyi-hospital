package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InpatientCourseRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientCourseRecordDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InpatientCourseRecordDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InpatientCourseRecordMapper;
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
public class InpatientCourseRecordRpcServiceImpl implements InpatientCourseRecordRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InpatientCourseRecordRpcServiceImpl.class);

    @Resource
    private InpatientCourseRecordMapper inpatientCourseRecordMapper;

    @Override
    public InpatientCourseRecordDTO getById(Long recordId) {
        InpatientCourseRecordDO entity = inpatientCourseRecordMapper.selectById(recordId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InpatientCourseRecordDTO dto) {
        InpatientCourseRecordDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "recordId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inpatientCourseRecordMapper.insert(entity);
        logger.info("Create inpatient course record, rows: {}", rows);
        return rows > 0;
    }

    @Override
    public boolean update(InpatientCourseRecordDTO dto) {
        if (dto.getRecordId() == null) {
            return false;
        }
        int rows = inpatientCourseRecordMapper.updateById(convertToDO(dto));
        logger.info("Update inpatient course record: {}, rows: {}", dto.getRecordId(), rows);
        return rows > 0;
    }

    @Override
    public List<InpatientCourseRecordDTO> listByPatientId(Long patientId) {
        QueryWrapper<InpatientCourseRecordDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("record_time");
        return inpatientCourseRecordMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private InpatientCourseRecordDTO convertToDTO(InpatientCourseRecordDO entity) {
        return FieldCopier.mapByField(entity, new InpatientCourseRecordDTO());
    }

    private InpatientCourseRecordDO convertToDO(InpatientCourseRecordDTO dto) {
        return FieldCopier.mapByField(dto, new InpatientCourseRecordDO());
    }
}
