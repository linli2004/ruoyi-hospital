package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugInboundDTO;
import java.util.List;
public interface DrugInboundRpcService {
    DrugInboundDTO getById(Long inboundId);
    boolean create(DrugInboundDTO dto);
    boolean update(DrugInboundDTO dto);
    boolean confirm(Long inboundId);
    List<DrugInboundDTO> listByDrugId(Long drugId);
    List<DrugInboundDTO> listBySupplierId(Long supplierId);
}
