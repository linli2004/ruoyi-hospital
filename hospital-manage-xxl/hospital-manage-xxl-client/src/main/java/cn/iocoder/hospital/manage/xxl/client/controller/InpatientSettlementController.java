package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InpatientSettlementRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientSettlementDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/inpatient-settlement")
public class InpatientSettlementController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientSettlementRpcService service;
    @GetMapping("/get") @ResponseBody
    public InpatientSettlementDTO getById(@RequestParam Long settlementId) { return service.getById(settlementId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InpatientSettlementDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/settle") @ResponseBody
    public String settle(@RequestBody InpatientSettlementDTO dto) { return service.settle(dto) ? "结算成功" : "结算失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InpatientSettlementDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
}
