package cn.iocoder.hospital.manage.xxl.server.service;

import cn.iocoder.hospital.manage.xxl.api.DrugScrapRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugScrapDTO;
import cn.iocoder.hospital.manage.xxl.server.entity.DrugScrapDO;
import cn.iocoder.hospital.manage.xxl.server.mapper.DrugScrapMapper;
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
public class DrugScrapRpcServiceImpl implements DrugScrapRpcService {

    private static final Logger logger = LoggerFactory.getLogger(DrugScrapRpcServiceImpl.class);

    @Resource
    private DrugScrapMapper drugScrapMapper;

    @Override
    public DrugScrapDTO getById(Long scrapId) {
        DrugScrapDO entity = drugScrapMapper.selectById(scrapId);
        if (entity == null) {
            return null;
        }
        return convertToDTO(entity);
    }

    @Override
    public boolean create(DrugScrapDTO dto) {
        DrugScrapDO entity = convertToDO(dto);
        FieldCopier.setFieldValue(entity, "scrapId", null);
        FieldCopier.setFieldValue(entity, "deleted", 0);
        int rows = drugScrapMapper.insert(entity);
        logger.info("Create drug scrap: {}, rows: {}", dto.getScrapNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean approve(Long scrapId) {
        DrugScrapDO entity = drugScrapMapper.selectById(scrapId);
        if (entity == null) {
            return false;
        }
        FieldCopier.setFieldValue(entity, "scrapStatus", "approved");
        int rows = drugScrapMapper.updateById(entity);
        logger.info("Approve drug scrap: {}, rows: {}", scrapId, rows);
        return rows > 0;
    }

    @Override
    public List<DrugScrapDTO> listByDrugId(Long drugId) {
        QueryWrapper<DrugScrapDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("drug_id", drugId);
        wrapper.orderByDesc("scrap_time");
        return drugScrapMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<DrugScrapDTO> listByStatus(String status) {
        QueryWrapper<DrugScrapDO> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.eq("scrap_status", status);
        wrapper.orderByDesc("scrap_time");
        return drugScrapMapper.selectList(wrapper).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private DrugScrapDTO convertToDTO(DrugScrapDO entity) {
        return FieldCopier.mapByField(entity, new DrugScrapDTO());
    }

    private DrugScrapDO convertToDO(DrugScrapDTO dto) {
        return FieldCopier.mapByField(dto, new DrugScrapDO());
    }
}
