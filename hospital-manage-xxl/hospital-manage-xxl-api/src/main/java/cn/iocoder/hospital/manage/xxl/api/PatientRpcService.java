package cn.iocoder.hospital.manage.xxl.api;

import cn.iocoder.hospital.manage.xxl.api.dto.PatientDTO;

import java.util.List;

public interface PatientRpcService {
    
    PatientDTO getById(Long patientId);
    
    boolean create(PatientDTO patientDTO);
    
    boolean update(PatientDTO patientDTO);
    
    boolean delete(Long patientId);
    
    List<PatientDTO> list();
    
    List<PatientDTO> listByPatientType(String patientType);
}
