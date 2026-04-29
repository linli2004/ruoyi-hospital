package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.DrugRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.DrugDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.DrugMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@XxlRpcService
@Service
public class DrugRpcServiceImpl implements DrugRpcService {
    
    private static final Logger logger = LoggerFactory.getLogger(DrugRpcServiceImpl.class);

    @Resource
    private DrugMapper drugMapper;

    @Override
    public DrugDTO getById(Long drugId) {
        DrugDO drugDO = drugMapper.selectById(drugId);
        if (drugDO == null) {
            return null;
        }
        return convertToDTO(drugDO);
    }

    @Override
    public boolean create(DrugDTO drugDTO) {
        DrugDO drugDO = convertToDO(drugDTO);
        FieldCopier.setFieldValue(drugDO, "drugId", null);
        FieldCopier.setFieldValue(drugDO, "deleted", 0);
        if (FieldCopier.getFieldValue(drugDO, "stockQuantity") == null) {
            FieldCopier.setFieldValue(drugDO, "stockQuantity", 0);
        }
        int rows = drugMapper.insert(drugDO);
        logger.info("Create drug: {}, rows: {}", drugDTO.getDrugName(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(DrugDTO drugDTO) {
        if (drugDTO.getDrugId() == null) {
            return false;
        }
        DrugDO drugDO = convertToDO(drugDTO);
        int rows = drugMapper.updateById(drugDO);
        logger.info("Update drug: {}, rows: {}", drugDTO.getDrugId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long drugId) {
        DrugDO drugDO = drugMapper.selectById(drugId);
        if (drugDO == null) {
            return false;
        }
        FieldCopier.setFieldValue(drugDO, "deleted", 1);
        int rows = drugMapper.updateById(drugDO);
        logger.info("Delete drug: {}, rows: {}", drugId, rows);
        return rows > 0;
    }

    @Override
    public List<DrugDTO> list() {
        QueryWrapper<DrugDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByAsc("drug_name");
        List<DrugDO> list = drugMapper.selectList(wrapper);
        return list.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<DrugDTO> listByCategory(String category) {
        List<DrugDO> list = drugMapper.selectByCategory(category);
        return list.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public boolean updateStock(Long drugId, Integer quantity) {
        int rows = drugMapper.updateStockQuantity(drugId, quantity);
        logger.info("Update stock for drug: {}, quantity: {}, rows: {}", drugId, quantity, rows);
        return rows > 0;
    }

    @Override
    public List<DrugDTO> listLowStock() {
        List<DrugDO> list = drugMapper.selectLowStock();
        return list.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private DrugDTO convertToDTO(DrugDO drugDO) {
        return FieldCopier.mapByField(drugDO, new DrugDTO());
    }

    private DrugDO convertToDO(DrugDTO drugDTO) {
        return FieldCopier.mapByField(drugDTO, new DrugDO());
    }
}
