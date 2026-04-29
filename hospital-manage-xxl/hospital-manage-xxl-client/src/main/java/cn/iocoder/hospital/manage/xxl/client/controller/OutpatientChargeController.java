package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.OutpatientChargeRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientChargeDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/outpatient-charge")
public class OutpatientChargeController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientChargeRpcService service;
    @GetMapping("/get") @ResponseBody
    public OutpatientChargeDTO getById(@RequestParam Long chargeId) { return service.getById(chargeId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody OutpatientChargeDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<OutpatientChargeDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByDate") @ResponseBody
    public List<OutpatientChargeDTO> listByDate(@RequestParam String startDate, @RequestParam String endDate) { return service.listByDate(startDate, endDate); }
    @PostMapping("/refund") @ResponseBody
    public String refund(@RequestParam Long chargeId, @RequestParam String reason) { return service.refund(chargeId, reason) ? "退费成功" : "退费失败"; }
}
