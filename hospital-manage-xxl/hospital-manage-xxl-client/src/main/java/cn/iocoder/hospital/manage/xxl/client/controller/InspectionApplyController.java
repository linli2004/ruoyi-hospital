package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InspectionApplyRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionApplyDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inspection-apply")
public class InspectionApplyController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InspectionApplyRpcService service;
    @GetMapping("/get") @ResponseBody
    public InspectionApplyDTO getById(@RequestParam Long applyId) { return service.getById(applyId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InspectionApplyDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody InspectionApplyDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @PostMapping("/cancel") @ResponseBody
    public String cancel(@RequestParam Long applyId, @RequestParam String reason) { return service.cancel(applyId, reason) ? "取消成功" : "取消失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InspectionApplyDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByDoctor") @ResponseBody
    public List<InspectionApplyDTO> listByDoctor(@RequestParam Long doctorId) { return service.listByDoctorId(doctorId); }
}
