package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.PatientFollowRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientFollowDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/patient-follow")
public class PatientFollowController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private PatientFollowRpcService service;
    @GetMapping("/get") @ResponseBody
    public PatientFollowDTO getById(@RequestParam Long followId) { return service.getById(followId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody PatientFollowDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody PatientFollowDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @DeleteMapping("/delete") @ResponseBody
    public String delete(@RequestParam Long followId) { return service.delete(followId) ? "删除成功" : "删除失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<PatientFollowDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByDoctor") @ResponseBody
    public List<PatientFollowDTO> listByDoctor(@RequestParam Long doctorId) { return service.listByDoctorId(doctorId); }
    @GetMapping("/listPendingFollows") @ResponseBody
    public List<PatientFollowDTO> listPendingFollows() { return service.listPendingFollows(); }
    @PostMapping("/completeFollow") @ResponseBody
    public String completeFollow(@RequestParam Long followId, @RequestParam String result) { return service.completeFollow(followId, result) ? "完成成功" : "完成失败"; }
}
