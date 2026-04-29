package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.OutpatientMedicalRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientMedicalRecordDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/outpatient-medical-record")
public class OutpatientMedicalRecordController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientMedicalRecordRpcService service;
    @GetMapping("/get") @ResponseBody
    public OutpatientMedicalRecordDTO getById(@RequestParam Long recordId) { return service.getById(recordId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody OutpatientMedicalRecordDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody OutpatientMedicalRecordDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @DeleteMapping("/delete") @ResponseBody
    public String delete(@RequestParam Long recordId) { return service.delete(recordId) ? "删除成功" : "删除失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<OutpatientMedicalRecordDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByDoctor") @ResponseBody
    public List<OutpatientMedicalRecordDTO> listByDoctor(@RequestParam Long doctorId) { return service.listByDoctorId(doctorId); }
}
