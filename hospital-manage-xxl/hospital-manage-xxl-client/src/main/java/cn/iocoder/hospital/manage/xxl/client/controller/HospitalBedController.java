package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.HospitalBedRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.HospitalBedDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/hospital-bed")
public class HospitalBedController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private HospitalBedRpcService service;
    @GetMapping("/get") @ResponseBody
    public HospitalBedDTO getById(@RequestParam Long bedId) { return service.getById(bedId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody HospitalBedDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody HospitalBedDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @DeleteMapping("/delete") @ResponseBody
    public String delete(@RequestParam Long bedId) { return service.delete(bedId) ? "删除成功" : "删除失败"; }
    @GetMapping("/list") @ResponseBody
    public List<HospitalBedDTO> list() { return service.list(); }
    @GetMapping("/listByDept") @ResponseBody
    public List<HospitalBedDTO> listByDept(@RequestParam Long deptId) { return service.listByDeptId(deptId); }
    @GetMapping("/listByStatus") @ResponseBody
    public List<HospitalBedDTO> listByStatus(@RequestParam String status) { return service.listByStatus(status); }
    @PostMapping("/assignBed") @ResponseBody
    public String assignBed(@RequestParam Long bedId, @RequestParam Long patientId) { return service.assignBed(bedId, patientId) ? "分配成功" : "分配失败"; }
    @PostMapping("/freeBed") @ResponseBody
    public String freeBed(@RequestParam Long bedId) { return service.freeBed(bedId) ? "释放成功" : "释放失败"; }
}
