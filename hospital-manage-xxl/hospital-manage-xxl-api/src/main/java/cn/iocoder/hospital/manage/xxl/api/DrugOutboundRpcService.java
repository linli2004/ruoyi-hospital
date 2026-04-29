package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugOutboundDTO;
import java.util.List;
public interface DrugOutboundRpcService {
    DrugOutboundDTO getById(Long outboundId);
    boolean create(DrugOutboundDTO dto);
    boolean confirm(Long outboundId);
    List<DrugOutboundDTO> listByDrugId(Long drugId);
    List<DrugOutboundDTO> listByOutboundType(String outboundType);
}
