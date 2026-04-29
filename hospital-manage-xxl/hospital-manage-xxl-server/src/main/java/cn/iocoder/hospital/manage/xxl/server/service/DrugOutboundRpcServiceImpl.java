package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.DrugOutboundRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugOutboundDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.DrugOutboundDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.DrugOutboundMapper;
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
public class DrugOutboundRpcServiceImpl implements DrugOutboundRpcService {

    private static final Logger logger = LoggerFactory.getLogger(DrugOutboundRpcServiceImpl.class);

    @Resource
    private DrugOutboundMapper drugOutboundMapper;

    @Override
    public DrugOutboundDTO getById(Long outboundId) {
        DrugOutboundDO entity = drugOutboundMapper.selectById(outboundId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(DrugOutboundDTO dto) {
        DrugOutboundDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "outboundId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = drugOutboundMapper.insert(entity);
        logger.info("Create drug outbound: {}, rows: {}", dto.getOutboundNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean confirm(Long outboundId) {
        DrugOutboundDO entity = drugOutboundMapper.selectById(outboundId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "outboundStatus", "confirmed");
        if (FieldCopier.getFieldValue(entity, "outboundTime") == null) {
            FieldCopier.setFieldValue(entity, "outboundTime", LocalDateTime.now());
        }
        int rows = drugOutboundMapper.updateById(entity);
        logger.info("Confirm drug outbound: {}, rows: {}", outboundId, rows);
        return rows > 0;
    }

    @Override
    public List<DrugOutboundDTO> listByDrugId(Long drugId) {
        QueryWrapper<DrugOutboundDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("drug_id", drugId);
        wrapper.orderByDesc("outbound_time");
        return drugOutboundMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<DrugOutboundDTO> listByOutboundType(String outboundType) {
        QueryWrapper<DrugOutboundDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("outbound_type", outboundType);
        wrapper.orderByDesc("outbound_time");
        return drugOutboundMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private DrugOutboundDTO convertToDTO(DrugOutboundDO entity) {
        return FieldCopier.mapByField(entity, new DrugOutboundDTO());
    }

    private DrugOutboundDO convertToDO(DrugOutboundDTO dto) {
        return FieldCopier.mapByField(dto, new DrugOutboundDO());
    }
}
