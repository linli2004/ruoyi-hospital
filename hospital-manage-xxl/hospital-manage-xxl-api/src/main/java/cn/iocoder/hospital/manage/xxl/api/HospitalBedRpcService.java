package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.HospitalBedDTO;
import java.util.List;
public interface HospitalBedRpcService {
    HospitalBedDTO getById(Long bedId);
    boolean create(HospitalBedDTO dto);
    boolean update(HospitalBedDTO dto);
    boolean delete(Long bedId);
    List<HospitalBedDTO> list();
    List<HospitalBedDTO> listByDeptId(Long deptId);
    List<HospitalBedDTO> listByStatus(String status);
    boolean assignBed(Long bedId, Long patientId);
    boolean freeBed(Long bedId);
}
