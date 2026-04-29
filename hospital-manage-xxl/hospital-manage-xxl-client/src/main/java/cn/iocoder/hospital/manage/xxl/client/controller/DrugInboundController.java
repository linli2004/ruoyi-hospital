package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.DrugInboundRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugInboundDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/drug-inbound")
public class DrugInboundController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugInboundRpcService service;
    @GetMapping("/get") @ResponseBody
    public DrugInboundDTO getById(@RequestParam Long inboundId) { return service.getById(inboundId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody DrugInboundDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody DrugInboundDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @PostMapping("/confirm") @ResponseBody
    public String confirm(@RequestParam Long inboundId) { return service.confirm(inboundId) ? "确认成功" : "确认失败"; }
    @GetMapping("/listByDrug") @ResponseBody
    public List<DrugInboundDTO> listByDrug(@RequestParam Long drugId) { return service.listByDrugId(drugId); }
    @GetMapping("/listBySupplier") @ResponseBody
    public List<DrugInboundDTO> listBySupplier(@RequestParam Long supplierId) { return service.listBySupplierId(supplierId); }
}
