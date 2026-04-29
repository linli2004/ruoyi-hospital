package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientFollowDTO;
import java.util.List;
public interface PatientFollowRpcService {
    PatientFollowDTO getById(Long followId);
    boolean create(PatientFollowDTO dto);
    boolean update(PatientFollowDTO dto);
    boolean delete(Long followId);
    List<PatientFollowDTO> listByPatientId(Long patientId);
    List<PatientFollowDTO> listByDoctorId(Long doctorId);
    List<PatientFollowDTO> listPendingFollows();
    boolean completeFollow(Long followId, String result);
}
