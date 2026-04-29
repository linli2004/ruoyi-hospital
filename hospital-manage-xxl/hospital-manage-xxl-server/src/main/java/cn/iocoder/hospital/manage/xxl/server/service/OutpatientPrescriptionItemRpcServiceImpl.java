package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.OutpatientPrescriptionItemRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientPrescriptionItemDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientPrescriptionItemDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.OutpatientPrescriptionItemMapper;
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
public class OutpatientPrescriptionItemRpcServiceImpl implements OutpatientPrescriptionItemRpcService {

    private static final Logger logger = LoggerFactory.getLogger(OutpatientPrescriptionItemRpcServiceImpl.class);

    @Resource
    private OutpatientPrescriptionItemMapper outpatientPrescriptionItemMapper;

    @Override
    public OutpatientPrescriptionItemDTO getById(Long itemId) {
        OutpatientPrescriptionItemDO entity = outpatientPrescriptionItemMapper.selectById(itemId);
        return entity == null ? null : convertToDTO(entity);
    }

    @Override
    public boolean create(OutpatientPrescriptionItemDTO dto) {
        OutpatientPrescriptionItemDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "itemId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = outpatientPrescriptionItemMapper.insert(entity);
        logger.info("Create outpatient prescription item: {}, rows: {}", dto.getPrescriptionId(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(OutpatientPrescriptionItemDTO dto) {
        if (dto.getItemId() == null) {
            return false;
        }
        int rows = outpatientPrescriptionItemMapper.updateById(convertToDO(dto));
        logger.info("Update outpatient prescription item: {}, rows: {}", dto.getItemId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Long itemId) {
        OutpatientPrescriptionItemDO entity = outpatientPrescriptionItemMapper.selectById(itemId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "deleted", 1);
        int rows = outpatientPrescriptionItemMapper.updateById(entity);
        logger.info("Delete outpatient prescription item: {}, rows: {}", itemId, rows);
        return rows > 0;
    }

    @Override
    public List<OutpatientPrescriptionItemDTO> listByPrescriptionId(Long prescriptionId) {
        QueryWrapper<OutpatientPrescriptionItemDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("prescription_id", prescriptionId);
        return outpatientPrescriptionItemMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<OutpatientPrescriptionItemDTO> listByDrugId(Long drugId) {
        QueryWrapper<OutpatientPrescriptionItemDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("drug_id", drugId);
        return outpatientPrescriptionItemMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<OutpatientPrescriptionItemDTO> list() {
        QueryWrapper<OutpatientPrescriptionItemDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("item_id");
        return outpatientPrescriptionItemMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private OutpatientPrescriptionItemDTO convertToDTO(OutpatientPrescriptionItemDO entity) {
        return FieldCopier.mapByField(entity, new OutpatientPrescriptionItemDTO());
    }

    private OutpatientPrescriptionItemDO convertToDO(OutpatientPrescriptionItemDTO dto) {
        return FieldCopier.mapByField(dto, new OutpatientPrescriptionItemDO());
    }
}
