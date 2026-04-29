package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.OutpatientPrescriptionRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientPrescriptionDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/outpatient-prescription")
public class OutpatientPrescriptionController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientPrescriptionRpcService service;
    @GetMapping("/get") @ResponseBody
    public OutpatientPrescriptionDTO getById(@RequestParam Long prescriptionId) { return service.getById(prescriptionId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody OutpatientPrescriptionDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody OutpatientPrescriptionDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @DeleteMapping("/delete") @ResponseBody
    public String delete(@RequestParam Long prescriptionId) { return service.delete(prescriptionId) ? "删除成功" : "删除失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<OutpatientPrescriptionDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByDoctor") @ResponseBody
    public List<OutpatientPrescriptionDTO> listByDoctor(@RequestParam Long doctorId) { return service.listByDoctorId(doctorId); }
    @PostMapping("/dispense") @ResponseBody
    public String dispense(@RequestParam Long prescriptionId) { return service.dispense(prescriptionId) ? "发药成功" : "发药失败"; }
}
