package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InspectionReportRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionReportDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inspection-report")
public class InspectionReportController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InspectionReportRpcService service;
    @GetMapping("/get") @ResponseBody
    public InspectionReportDTO getById(@RequestParam Long reportId) { return service.getById(reportId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InspectionReportDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody InspectionReportDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InspectionReportDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @GetMapping("/listByApply") @ResponseBody
    public List<InspectionReportDTO> listByApply(@RequestParam Long applyId) { return service.listByApplyId(applyId); }
    @PostMapping("/review") @ResponseBody
    public String review(@RequestParam Long reportId, @RequestParam Long reviewerId) { return service.review(reportId, reviewerId) ? "审核成功" : "审核失败"; }
}
