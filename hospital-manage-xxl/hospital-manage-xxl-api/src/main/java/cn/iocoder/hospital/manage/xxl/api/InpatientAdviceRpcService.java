package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientAdviceDTO;
import java.util.List;
public interface InpatientAdviceRpcService {
    InpatientAdviceDTO getById(Long adviceId);
    boolean create(InpatientAdviceDTO dto);
    boolean update(InpatientAdviceDTO dto);
    boolean stopAdvice(Long adviceId, String reason);
    List<InpatientAdviceDTO> listByPatientId(Long patientId);
    List<InpatientAdviceDTO> listByStatus(String status);
}
