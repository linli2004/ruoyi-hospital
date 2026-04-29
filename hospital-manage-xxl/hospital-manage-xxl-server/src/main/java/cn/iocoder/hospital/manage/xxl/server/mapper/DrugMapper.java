package cn.iocoder.hospital.manage.xxl.server.mapper;

import cn.iocoder.hospital.manage.xxl.server.entity.DrugDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DrugMapper extends BaseMapper<DrugDO> {
    
    List<DrugDO> selectByCategory(String category);
    
    List<DrugDO> selectLowStock();
    
    int updateStockQuantity(Long drugId, Integer quantity);
}
