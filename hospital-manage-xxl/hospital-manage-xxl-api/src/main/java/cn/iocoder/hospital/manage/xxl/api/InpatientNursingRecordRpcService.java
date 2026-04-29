package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientNursingRecordDTO;
import java.util.List;
public interface InpatientNursingRecordRpcService {
    InpatientNursingRecordDTO getById(Long recordId);
    boolean create(InpatientNursingRecordDTO dto);
    List<InpatientNursingRecordDTO> listByPatientId(Long patientId);
    List<InpatientNursingRecordDTO> listByNurseId(Long nurseId);
}
