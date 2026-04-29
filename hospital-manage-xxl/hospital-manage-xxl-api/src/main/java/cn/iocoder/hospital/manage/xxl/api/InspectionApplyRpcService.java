package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionApplyDTO;
import java.util.List;
public interface InspectionApplyRpcService {
    InspectionApplyDTO getById(Long applyId);
    boolean create(InspectionApplyDTO dto);
    boolean update(InspectionApplyDTO dto);
    boolean cancel(Long applyId, String reason);
    List<InspectionApplyDTO> listByPatientId(Long patientId);
    List<InspectionApplyDTO> listByDoctorId(Long doctorId);
}
