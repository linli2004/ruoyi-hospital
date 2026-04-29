package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InpatientAdviceRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientAdviceDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inpatient-advice")
public class InpatientAdviceController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientAdviceRpcService service;
    @GetMapping("/get") @ResponseBody
    public InpatientAdviceDTO getById(@RequestParam Long adviceId) { return service.getById(adviceId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InpatientAdviceDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody InpatientAdviceDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InpatientAdviceDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @PostMapping("/stopAdvice") @ResponseBody
    public String stopAdvice(@RequestParam Long adviceId, @RequestParam String reason) { return service.stopAdvice(adviceId, reason) ? "停止成功" : "停止失败"; }
}
