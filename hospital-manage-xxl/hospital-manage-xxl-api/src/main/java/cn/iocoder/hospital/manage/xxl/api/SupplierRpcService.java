package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.SupplierDTO;
import java.util.List;
public interface SupplierRpcService {
    SupplierDTO getById(Long supplierId);
    boolean create(SupplierDTO dto);
    boolean update(SupplierDTO dto);
    boolean delete(Long supplierId);
    List<SupplierDTO> list();
    List<SupplierDTO> listByType(String supplierType);
}
