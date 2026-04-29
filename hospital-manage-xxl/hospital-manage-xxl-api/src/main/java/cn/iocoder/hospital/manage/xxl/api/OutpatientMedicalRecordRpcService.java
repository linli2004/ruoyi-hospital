package cn.iocoder.hospital.manage.xxl.api;

import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientMedicalRecordDTO;
import java.util.List;

public interface OutpatientMedicalRecordRpcService {
    OutpatientMedicalRecordDTO getById(Long recordId);
    boolean create(OutpatientMedicalRecordDTO dto);
    boolean update(OutpatientMedicalRecordDTO dto);
    boolean delete(Long recordId);
    List<OutpatientMedicalRecordDTO> listByPatientId(Long patientId);
    List<OutpatientMedicalRecordDTO> listByDoctorId(Long doctorId);
}
