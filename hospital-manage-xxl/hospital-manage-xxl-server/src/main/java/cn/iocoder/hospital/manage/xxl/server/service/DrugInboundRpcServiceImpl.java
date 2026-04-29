package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.DrugInboundRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugInboundDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.DrugInboundDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.DrugInboundMapper;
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
public class DrugInboundRpcServiceImpl implements DrugInboundRpcService {

    private static final Logger logger = LoggerFactory.getLogger(DrugInboundRpcServiceImpl.class);

    @Resource
    private DrugInboundMapper drugInboundMapper;

    @Override
    public DrugInboundDTO getById(Long inboundId) {
        DrugInboundDO entity = drugInboundMapper.selectById(inboundId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(DrugInboundDTO dto) {
        DrugInboundDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "inboundId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = drugInboundMapper.insert(entity);
        logger.info("Create drug inbound: {}, rows: {}", dto.getInboundNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(DrugInboundDTO dto) {
        if (dto.getInboundId() == null) {
            return false;
        }
        int rows = drugInboundMapper.updateById(convertToDO(dto));
        logger.info("Update drug inbound: {}, rows: {}", dto.getInboundId(), rows);
        return rows > 0;
    }

    @Override
    public boolean confirm(Long inboundId) {
        DrugInboundDO entity = drugInboundMapper.selectById(inboundId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "inboundStatus", "confirmed");
        if (FieldCopier.getFieldValue(entity, "inboundTime") == null) {
            FieldCopier.setFieldValue(entity, "inboundTime", LocalDateTime.now());
        }
        int rows = drugInboundMapper.updateById(entity);
        logger.info("Confirm drug inbound: {}, rows: {}", inboundId, rows);
        return rows > 0;
    }

    @Override
    public List<DrugInboundDTO> listByDrugId(Long drugId) {
        QueryWrapper<DrugInboundDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("drug_id", drugId);
        wrapper.orderByDesc("inbound_time");
        return drugInboundMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<DrugInboundDTO> listBySupplierId(Long supplierId) {
        QueryWrapper<DrugInboundDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("supplier_id", supplierId);
        wrapper.orderByDesc("inbound_time");
        return drugInboundMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private DrugInboundDTO convertToDTO(DrugInboundDO entity) {
        return FieldCopier.mapByField(entity, new DrugInboundDTO());
    }

    private DrugInboundDO convertToDO(DrugInboundDTO dto) {
        return FieldCopier.mapByField(dto, new DrugInboundDO());
    }
}
