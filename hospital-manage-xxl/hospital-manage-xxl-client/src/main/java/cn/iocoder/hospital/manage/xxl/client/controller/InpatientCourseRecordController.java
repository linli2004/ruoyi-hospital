package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InpatientCourseRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientCourseRecordDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inpatient-course-record")
public class InpatientCourseRecordController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientCourseRecordRpcService service;
    @GetMapping("/get") @ResponseBody
    public InpatientCourseRecordDTO getById(@RequestParam Long recordId) { return service.getById(recordId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InpatientCourseRecordDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody InpatientCourseRecordDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InpatientCourseRecordDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
}
