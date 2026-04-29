package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientDrugDeliveryDTO;
import java.util.List;
public interface InpatientDrugDeliveryRpcService {
    InpatientDrugDeliveryDTO getById(Long deliveryId);
    boolean create(InpatientDrugDeliveryDTO dto);
    boolean update(InpatientDrugDeliveryDTO dto);
    List<InpatientDrugDeliveryDTO> listByPatientId(Long patientId);
    boolean confirmDelivery(Long deliveryId);
}
