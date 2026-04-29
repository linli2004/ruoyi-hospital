package cn.iocoder.hospital.manage.xxl.api;

import cn.iocoder.hospital.manage.xxl.api.dto.DrugDTO;

import java.util.List;

public interface DrugRpcService {
    
    DrugDTO getById(Long drugId);
    
    boolean create(DrugDTO drugDTO);
    
    boolean update(DrugDTO drugDTO);
    
    boolean delete(Long drugId);
    
    List<DrugDTO> list();
    
    List<DrugDTO> listByCategory(String category);
    
    boolean updateStock(Long drugId, Integer quantity);
    
    List<DrugDTO> listLowStock();
}
