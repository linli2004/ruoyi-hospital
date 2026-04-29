package cn.iocoder.hospital.manage.xxl.api;

import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientPrescriptionItemDTO;
import java.util.List;

public interface OutpatientPrescriptionItemRpcService {
    OutpatientPrescriptionItemDTO getById(Long itemId);
    boolean create(OutpatientPrescriptionItemDTO dto);
    boolean update(OutpatientPrescriptionItemDTO dto);
    boolean delete(Long itemId);
    List<OutpatientPrescriptionItemDTO> listByPrescriptionId(Long prescriptionId);
    List<OutpatientPrescriptionItemDTO> listByDrugId(Long drugId);
    List<OutpatientPrescriptionItemDTO> list();
}
