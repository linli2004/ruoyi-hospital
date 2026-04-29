package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionReportDTO;
import java.util.List;
public interface InspectionReportRpcService {
    InspectionReportDTO getById(Long reportId);
    boolean create(InspectionReportDTO dto);
    boolean update(InspectionReportDTO dto);
    List<InspectionReportDTO> listByPatientId(Long patientId);
    List<InspectionReportDTO> listByApplyId(Long applyId);
    boolean review(Long reportId, Long reviewerId);
}
