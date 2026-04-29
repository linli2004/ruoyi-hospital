package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.OutpatientRegistrationRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientRegistrationDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientRegistrationDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.OutpatientRegistrationMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@XxlRpcService
@Service
public class OutpatientRegistrationRpcServiceImpl implements OutpatientRegistrationRpcService {
    
    private static final Logger logger = LoggerFactory.getLogger(OutpatientRegistrationRpcServiceImpl.class);

    @Resource
    private OutpatientRegistrationMapper outpatientRegistrationMapper;

    @Override
    public OutpatientRegistrationDTO getById(Long registrationId) {
        OutpatientRegistrationDO entity = outpatientRegistrationMapper.selectById(registrationId);
        if (entity == null) { return null; }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(OutpatientRegistrationDTO dto) {
        OutpatientRegistrationDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "registrationId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = outpatientRegistrationMapper.insert(entity);
        logger.info("Create outpatient registration: {}, rows: {}", dto.getPatientName(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(OutpatientRegistrationDTO dto) {
        if (dto.getRegistrationId() == null) { return false; }
        OutpatientRegistrationDO entity = convertToDO(dto);
        int rows = outpatientRegistrationMapper.updateById(entity);
        logger.info("Update outpatient registration: {}, rows: {}", dto.getRegistrationId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long registrationId) {
        OutpatientRegistrationDO entity = outpatientRegistrationMapper.selectById(registrationId);
        if (entity == null) { return false; }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = outpatientRegistrationMapper.updateById(entity);
        logger.info("Delete outpatient registration: {}, rows: {}", registrationId, rows);
        return rows > 0;
    }

    @Override
    public List<OutpatientRegistrationDTO> list() {
        QueryWrapper<OutpatientRegistrationDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("registration_time");
        return outpatientRegistrationMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<OutpatientRegistrationDTO> listByDate(LocalDate date) {
        return outpatientRegistrationMapper.selectByDate(date).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<OutpatientRegistrationDTO> listByDeptId(Long deptId) {
        return outpatientRegistrationMapper.selectByDeptId(deptId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean cancel(Long registrationId, String reason) {
        OutpatientRegistrationDO entity = outpatientRegistrationMapper.selectById(registrationId);
        if (entity == null) { return false; }
        FieldCopier.setFieldValue(entity, "registrationStatus", "cancelled");
        FieldCopier.setFieldValue(entity, "remark", reason);
        int rows = outpatientRegistrationMapper.updateById(entity);
        logger.info("Cancel registration: {}, rows: {}", registrationId, rows);
        return rows > 0;
    }

    private OutpatientRegistrationDTO convertToDTO(OutpatientRegistrationDO entity) {
        return FieldCopier.mapByField(entity, new OutpatientRegistrationDTO());
    }

    private OutpatientRegistrationDO convertToDO(OutpatientRegistrationDTO dto) {
        return FieldCopier.mapByField(dto, new OutpatientRegistrationDO());
    }
}
