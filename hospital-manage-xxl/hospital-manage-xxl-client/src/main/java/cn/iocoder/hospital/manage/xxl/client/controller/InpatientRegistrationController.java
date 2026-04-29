package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InpatientRegistrationRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientRegistrationDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inpatient-registration")
public class InpatientRegistrationController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientRegistrationRpcService service;
    @GetMapping("/get") @ResponseBody
    public InpatientRegistrationDTO getById(@RequestParam Long registrationId) { return service.getById(registrationId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InpatientRegistrationDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody InpatientRegistrationDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @DeleteMapping("/delete") @ResponseBody
    public String delete(@RequestParam Long registrationId) { return service.delete(registrationId) ? "删除成功" : "删除失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InpatientRegistrationDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByStatus") @ResponseBody
    public List<InpatientRegistrationDTO> listByStatus(@RequestParam String status) { return service.listByStatus(status); }
    @PostMapping("/discharge") @ResponseBody
    public String discharge(@RequestParam Long registrationId) { return service.discharge(registrationId) ? "出院成功" : "出院失败"; }
}
