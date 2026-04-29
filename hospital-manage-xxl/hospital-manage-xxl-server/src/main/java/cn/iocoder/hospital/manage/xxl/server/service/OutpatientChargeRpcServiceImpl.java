package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.OutpatientChargeRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientChargeDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientChargeDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.OutpatientChargeMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@XxlRpcService
@Service
public class OutpatientChargeRpcServiceImpl implements OutpatientChargeRpcService {

    private static final Logger logger = LoggerFactory.getLogger(OutpatientChargeRpcServiceImpl.class);

    @Resource
    private OutpatientChargeMapper outpatientChargeMapper;

    @Override
    public OutpatientChargeDTO getById(Long chargeId) {
        OutpatientChargeDO entity = outpatientChargeMapper.selectById(chargeId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(OutpatientChargeDTO dto) {
        OutpatientChargeDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "chargeId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = outpatientChargeMapper.insert(entity);
        logger.info("Create outpatient charge: {}, rows: {}", dto.getChargeNo(), rows);
        return rows > 0;
    }

    @Override
    public List<OutpatientChargeDTO> listByPatientId(Long patientId) {
        QueryWrapper<OutpatientChargeDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("patient_id", patientId);
        wrapper.orderByDesc("charge_time");
        return outpatientChargeMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<OutpatientChargeDTO> listByDate(String startDate, String endDate) {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            QueryWrapper<OutpatientChargeDO> wrapper = new QueryWrapper<>();
            wrapper.eq("deleted", 0);
            wrapper.ge("charge_time", start.atStartOfDay());
            wrapper.lt("charge_time", end.plusDays(1).atStartOfDay());
            wrapper.orderByDesc("charge_time");
            return outpatientChargeMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
        } catch (Exception ex) {
            logger.warn("Invalid date range for outpatient charge list: {} - {}", startDate, endDate, ex);
            return Collections.emptyList();
        }
    }

    @Override
    public boolean refund(Long chargeId, String reason) {
        OutpatientChargeDO entity = outpatientChargeMapper.selectById(chargeId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "chargeStatus", "refunded");
        FieldCopier.setFieldValue(entity, "remark", reason);
        int rows = outpatientChargeMapper.updateById(entity);
        logger.info("Refund outpatient charge: {}, rows: {}", chargeId, rows);
        return rows > 0;
    }

    private OutpatientChargeDTO convertToDTO(OutpatientChargeDO entity) {
        return FieldCopier.mapByField(entity, new OutpatientChargeDTO());
    }

    private OutpatientChargeDO convertToDO(OutpatientChargeDTO dto) {
        return FieldCopier.mapByField(dto, new OutpatientChargeDO());
    }
}
