package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientRegistrationDTO;
import java.util.List;
public interface InpatientRegistrationRpcService {
    InpatientRegistrationDTO getById(Long registrationId);
    boolean create(InpatientRegistrationDTO dto);
    boolean update(InpatientRegistrationDTO dto);
    boolean delete(Long registrationId);
    List<InpatientRegistrationDTO> listByPatientId(Long patientId);
    List<InpatientRegistrationDTO> listByStatus(String status);
    boolean discharge(Long registrationId);
}
