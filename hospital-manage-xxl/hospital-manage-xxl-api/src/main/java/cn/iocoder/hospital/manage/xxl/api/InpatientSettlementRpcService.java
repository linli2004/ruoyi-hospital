package cn.iocoder.hospital.manage.xxl.api;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientSettlementDTO;
import java.util.List;
public interface InpatientSettlementRpcService {
    InpatientSettlementDTO getById(Long settlementId);
    boolean create(InpatientSettlementDTO dto);
    List<InpatientSettlementDTO> listByPatientId(Long patientId);
    boolean settle(InpatientSettlementDTO dto);
}
