package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InspectionApplyRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionApplyDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InspectionApplyDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InspectionApplyMapper;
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
public class InspectionApplyRpcServiceImpl implements InspectionApplyRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InspectionApplyRpcServiceImpl.class);

    @Resource
    private InspectionApplyMapper inspectionApplyMapper;

    @Override
    public InspectionApplyDTO getById(Long applyId) {
        InspectionApplyDO entity = inspectionApplyMapper.selectById(applyId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InspectionApplyDTO dto) {
        InspectionApplyDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "applyId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inspectionApplyMapper.insert(entity);
        logger.info("Create inspection apply: {}, rows: {}", dto.getApplyNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(InspectionApplyDTO dto) {
        if (dto.getApplyId() == null) {
            return false;
        }
        int rows = inspectionApplyMapper.updateById(convertToDO(dto));
        logger.info("Update inspection apply: {}, rows: {}", dto.getApplyId(), rows);
        return rows > 0;
    }

    @Override
    public boolean cancel(Long applyId, String reason) {
        InspectionApplyDO entity = inspectionApplyMapper.selectById(applyId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "status", "cancelled");
        FieldCopier.setFieldValue(entity, "remark", reason);
        int rows = inspectionApplyMapper.updateById(entity);
        logger.info("Cancel inspection apply: {}, rows: {}", applyId, rows);
        return rows > 0;
    }

    @Override
    public List<InspectionApplyDTO> listByPatientId(Long patientId) {
        QueryWrapper<InspectionApplyDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("apply_time");
        return inspectionApplyMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<InspectionApplyDTO> listByDoctorId(Long doctorId) {
        QueryWrapper<InspectionApplyDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("doctor_id", doctorId);
        wrapper.orderByDesc("apply_time");
        return inspectionApplyMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private InspectionApplyDTO convertToDTO(InspectionApplyDO entity) {
        return FieldCopier.mapByField(entity, new InspectionApplyDTO());
    }

    private InspectionApplyDO convertToDO(InspectionApplyDTO dto) {
        return FieldCopier.mapByField(dto, new InspectionApplyDO());
    }
}
