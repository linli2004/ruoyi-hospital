package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.DrugOutboundRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugOutboundDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/drug-outbound")
public class DrugOutboundController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugOutboundRpcService service;
    @GetMapping("/get") @ResponseBody
    public DrugOutboundDTO getById(@RequestParam Long outboundId) { return service.getById(outboundId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody DrugOutboundDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/confirm") @ResponseBody
    public String confirm(@RequestParam Long outboundId) { return service.confirm(outboundId) ? "确认成功" : "确认失败"; }
    @GetMapping("/listByDrug") @ResponseBody
    public List<DrugOutboundDTO> listByDrug(@RequestParam Long drugId) { return service.listByDrugId(drugId); }
    @GetMapping("/listByType") @ResponseBody
    public List<DrugOutboundDTO> listByType(@RequestParam String outboundType) { return service.listByOutboundType(outboundType); }
}
