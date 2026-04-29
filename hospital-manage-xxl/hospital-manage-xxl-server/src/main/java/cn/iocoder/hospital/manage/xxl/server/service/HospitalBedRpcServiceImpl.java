package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.HospitalBedRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.HospitalBedDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.HospitalBedDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.HospitalBedMapper;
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
public class HospitalBedRpcServiceImpl implements HospitalBedRpcService {

    private static final Logger logger = LoggerFactory.getLogger(HospitalBedRpcServiceImpl.class);

    @Resource
    private HospitalBedMapper hospitalBedMapper;

    @Override
    public HospitalBedDTO getById(Long bedId) {
        HospitalBedDO entity = hospitalBedMapper.selectById(bedId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(HospitalBedDTO dto) {
        HospitalBedDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "bedId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = hospitalBedMapper.insert(entity);
        logger.info("Create hospital bed: {}, rows: {}", dto.getBedNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(HospitalBedDTO dto) {
        if (dto.getBedId() == null) {
            return false;
        }
        int rows = hospitalBedMapper.updateById(convertToDO(dto));
        logger.info("Update hospital bed: {}, rows: {}", dto.getBedId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long bedId) {
        HospitalBedDO entity = hospitalBedMapper.selectById(bedId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = hospitalBedMapper.updateById(entity);
        logger.info("Delete hospital bed: {}, rows: {}", bedId, rows);
        return rows > 0;
    }

    @Override
    public List<HospitalBedDTO> list() {
        QueryWrapper<HospitalBedDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByAsc("bed_no");
        return hospitalBedMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<HospitalBedDTO> listByDeptId(Long deptId) {
        QueryWrapper<HospitalBedDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("dept_id", deptId);
        wrapper.orderByAsc("bed_no");
        return hospitalBedMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<HospitalBedDTO> listByStatus(String status) {
        QueryWrapper<HospitalBedDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("status", status);
        wrapper.orderByAsc("bed_no");
        return hospitalBedMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean assignBed(Long bedId, Long patientId) {
        HospitalBedDO entity = hospitalBedMapper.selectById(bedId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "patientId", patientId);
        FieldCopier.setFieldValue(entity, "status", "occupied");
        FieldCopier.setFieldValue(entity, "occupyTime", LocalDateTime.now());
        int rows = hospitalBedMapper.updateById(entity);
        logger.info("Assign bed: {}, patient: {}, rows: {}", bedId, patientId, rows);
        return rows > 0;
    }

    @Override
    public boolean freeBed(Long bedId) {
        HospitalBedDO entity = hospitalBedMapper.selectById(bedId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "patientId", null);
        FieldCopier.setFieldValue(entity, "doctorId", null);
        FieldCopier.setFieldValue(entity, "status", "free");
        FieldCopier.setFieldValue(entity, "occupyTime", null);
        FieldCopier.setFieldValue(entity, "expectedDischargeTime", null);
        int rows = hospitalBedMapper.updateById(entity);
        logger.info("Free bed: {}, rows: {}", bedId, rows);
        return rows > 0;
    }

    private HospitalBedDTO convertToDTO(HospitalBedDO entity) {
        return FieldCopier.mapByField(entity, new HospitalBedDTO());
    }

    private HospitalBedDO convertToDO(HospitalBedDTO dto) {
        return FieldCopier.mapByField(dto, new HospitalBedDO());
    }
}
