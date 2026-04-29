package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InspectionReportRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionReportDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InspectionReportDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InspectionReportMapper;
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
public class InspectionReportRpcServiceImpl implements InspectionReportRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InspectionReportRpcServiceImpl.class);

    @Resource
    private InspectionReportMapper inspectionReportMapper;

    @Override
    public InspectionReportDTO getById(Long reportId) {
        InspectionReportDO entity = inspectionReportMapper.selectById(reportId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InspectionReportDTO dto) {
        InspectionReportDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "reportId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inspectionReportMapper.insert(entity);
        logger.info("Create inspection report: {}, rows: {}", dto.getReportNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(InspectionReportDTO dto) {
        if (dto.getReportId() == null) {
            return false;
        }
        int rows = inspectionReportMapper.updateById(convertToDO(dto));
        logger.info("Update inspection report: {}, rows: {}", dto.getReportId(), rows);
        return rows > 0;
    }

    @Override
    public List<InspectionReportDTO> listByPatientId(Long patientId) {
        QueryWrapper<InspectionReportDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("create_time");
        return inspectionReportMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<InspectionReportDTO> listByApplyId(Long applyId) {
        QueryWrapper<InspectionReportDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("apply_id", applyId);
        wrapper.orderByDesc("create_time");
        return inspectionReportMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean review(Long reportId, Long reviewerId) {
        InspectionReportDO entity = inspectionReportMapper.selectById(reportId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "reportStatus", "reviewed");
        FieldCopier.setFieldValue(entity, "reviewerId", reviewerId);
        FieldCopier.setFieldValue(entity, "reviewTime", LocalDateTime.now());
        int rows = inspectionReportMapper.updateById(entity);
        logger.info("Review inspection report: {}, rows: {}", reportId, rows);
        return rows > 0;
    }

    private InspectionReportDTO convertToDTO(InspectionReportDO entity) {
        return FieldCopier.mapByField(entity, new InspectionReportDTO());
    }

    private InspectionReportDO convertToDO(InspectionReportDTO dto) {
        return FieldCopier.mapByField(dto, new InspectionReportDO());
    }
}
