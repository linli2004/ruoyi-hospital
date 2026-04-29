package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.InspectionItemRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionItemDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.InspectionItemDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.InspectionItemMapper;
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
public class InspectionItemRpcServiceImpl implements InspectionItemRpcService {

    private static final Logger logger = LoggerFactory.getLogger(InspectionItemRpcServiceImpl.class);

    @Resource
    private InspectionItemMapper inspectionItemMapper;

    @Override
    public InspectionItemDTO getById(Long itemId) {
        InspectionItemDO entity = inspectionItemMapper.selectById(itemId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(InspectionItemDTO dto) {
        InspectionItemDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "itemId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = inspectionItemMapper.insert(entity);
        logger.info("Create inspection item: {}, rows: {}", dto.getItemName(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(InspectionItemDTO dto) {
        if (dto.getItemId() == null) {
            return false;
        }
        int rows = inspectionItemMapper.updateById(convertToDO(dto));
        logger.info("Update inspection item: {}, rows: {}", dto.getItemId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long itemId) {
        InspectionItemDO entity = inspectionItemMapper.selectById(itemId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = inspectionItemMapper.updateById(entity);
        logger.info("Delete inspection item: {}, rows: {}", itemId, rows);
        return rows > 0;
    }

    @Override
    public List<InspectionItemDTO> list() {
        QueryWrapper<InspectionItemDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByAsc("item_name");
        return inspectionItemMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<InspectionItemDTO> listByCategory(String category) {
        QueryWrapper<InspectionItemDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("category", category);
        wrapper.orderByAsc("item_name");
        return inspectionItemMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private InspectionItemDTO convertToDTO(InspectionItemDO entity) {
        return FieldCopier.mapByField(entity, new InspectionItemDTO());
    }

    private InspectionItemDO convertToDO(InspectionItemDTO dto) {
        return FieldCopier.mapByField(dto, new InspectionItemDO());
    }
}
