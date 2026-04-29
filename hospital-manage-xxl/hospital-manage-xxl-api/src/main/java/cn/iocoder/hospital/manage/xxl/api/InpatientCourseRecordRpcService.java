package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientCourseRecordDTO;
import java.util.List;
public interface InpatientCourseRecordRpcService {
    InpatientCourseRecordDTO getById(Long recordId);
    boolean create(InpatientCourseRecordDTO dto);
    boolean update(InpatientCourseRecordDTO dto);
    List<InpatientCourseRecordDTO> listByPatientId(Long patientId);
}
