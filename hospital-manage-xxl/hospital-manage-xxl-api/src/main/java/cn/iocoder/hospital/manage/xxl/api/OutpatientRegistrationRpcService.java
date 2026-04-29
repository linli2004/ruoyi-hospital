package cn.iocoder.hospital.manage.xxl.api;

import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientRegistrationDTO;
import java.time.LocalDate;
import java.util.List;

public interface OutpatientRegistrationRpcService {
    OutpatientRegistrationDTO getById(Long registrationId);
    boolean create(OutpatientRegistrationDTO dto);
    boolean update(OutpatientRegistrationDTO dto);
    boolean delete(Long registrationId);
    List<OutpatientRegistrationDTO> list();
    List<OutpatientRegistrationDTO> listByDate(LocalDate date);
    List<OutpatientRegistrationDTO> listByDeptId(Long deptId);
    boolean cancel(Long registrationId, String reason);
}
