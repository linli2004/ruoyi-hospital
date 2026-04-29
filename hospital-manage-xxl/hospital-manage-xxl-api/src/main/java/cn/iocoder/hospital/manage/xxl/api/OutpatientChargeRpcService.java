package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientChargeDTO;
import java.util.List;
public interface OutpatientChargeRpcService {
    OutpatientChargeDTO getById(Long chargeId);
    boolean create(OutpatientChargeDTO dto);
    List<OutpatientChargeDTO> listByPatientId(Long patientId);
    List<OutpatientChargeDTO> listByDate(String startDate, String endDate);
    boolean refund(Long chargeId, String reason);
}
