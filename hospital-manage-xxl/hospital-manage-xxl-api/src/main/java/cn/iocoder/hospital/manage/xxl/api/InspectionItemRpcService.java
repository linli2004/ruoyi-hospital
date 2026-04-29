package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionItemDTO;
import java.util.List;
public interface InspectionItemRpcService {
    InspectionItemDTO getById(Long itemId);
    boolean create(InspectionItemDTO dto);
    boolean update(InspectionItemDTO dto);
    boolean delete(Long itemId);
    List<InspectionItemDTO> list();
    List<InspectionItemDTO> listByCategory(String category);
}
