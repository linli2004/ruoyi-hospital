package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugScrapDTO;
import java.util.List;
public interface DrugScrapRpcService {
    DrugScrapDTO getById(Long scrapId);
    boolean create(DrugScrapDTO dto);
    boolean approve(Long scrapId);
    List<DrugScrapDTO> listByDrugId(Long drugId);
    List<DrugScrapDTO> listByStatus(String status);
}
