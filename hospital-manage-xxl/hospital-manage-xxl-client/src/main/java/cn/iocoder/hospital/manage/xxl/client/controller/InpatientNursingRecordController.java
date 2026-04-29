package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InpatientNursingRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientNursingRecordDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inpatient-nursing-record")
public class InpatientNursingRecordController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientNursingRecordRpcService service;
    @GetMapping("/get") @ResponseBody
    public InpatientNursingRecordDTO getById(@RequestParam Long recordId) { return service.getById(recordId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InpatientNursingRecordDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InpatientNursingRecordDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByNurse") @ResponseBody
    public List<InpatientNursingRecordDTO> listByNurse(@RequestParam Long nurseId) { return service.listByNurseId(nurseId); }
}
