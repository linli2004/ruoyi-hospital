package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.SupplierRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.SupplierDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.SupplierDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.SupplierMapper;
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
public class SupplierRpcServiceImpl implements SupplierRpcService {

    private static final Logger logger = LoggerFactory.getLogger(SupplierRpcServiceImpl.class);

    @Resource
    private SupplierMapper supplierMapper;

    @Override
    public SupplierDTO getById(Long supplierId) {
        SupplierDO entity = supplierMapper.selectById(supplierId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(SupplierDTO dto) {
        SupplierDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "supplierId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = supplierMapper.insert(entity);
        logger.info("Create supplier: {}, rows: {}", dto.getSupplierName(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(SupplierDTO dto) {
        if (dto.getSupplierId() == null) {
            return false;
        }
        int rows = supplierMapper.updateById(convertToDO(dto));
        logger.info("Update supplier: {}, rows: {}", dto.getSupplierId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long supplierId) {
        SupplierDO entity = supplierMapper.selectById(supplierId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = supplierMapper.updateById(entity);
        logger.info("Delete supplier: {}, rows: {}", supplierId, rows);
        return rows > 0;
    }

    @Override
    public List<SupplierDTO> list() {
        QueryWrapper<SupplierDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("create_time");
        return supplierMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SupplierDTO> listByType(String supplierType) {
        QueryWrapper<SupplierDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("supplier_type", supplierType);
        wrapper.orderByDesc("create_time");
        return supplierMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private SupplierDTO convertToDTO(SupplierDO entity) {
        return FieldCopier.mapByField(entity, new SupplierDTO());
    }

    private SupplierDO convertToDO(SupplierDTO dto) {
        return FieldCopier.mapByField(dto, new SupplierDO());
    }
}
