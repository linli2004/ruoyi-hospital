package cn.iocoder.hospital.manage.xxl.api;

import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientPrescriptionDTO;
import java.util.List;

public interface OutpatientPrescriptionRpcService {
    OutpatientPrescriptionDTO getById(Long prescriptionId);
    boolean create(OutpatientPrescriptionDTO dto);
    boolean update(OutpatientPrescriptionDTO dto);
    boolean delete(Long prescriptionId);
    List<OutpatientPrescriptionDTO> listByPatientId(Long patientId);
    List<OutpatientPrescriptionDTO> listByDoctorId(Long doctorId);
    boolean dispense(Long prescriptionId);
}
