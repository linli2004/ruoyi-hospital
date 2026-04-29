package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.DrugScrapRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugScrapDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/drug-scrap")
public class DrugScrapController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugScrapRpcService service;
    @GetMapping("/get") @ResponseBody
    public DrugScrapDTO getById(@RequestParam Long scrapId) { return service.getById(scrapId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody DrugScrapDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/approve") @ResponseBody
    public String approve(@RequestParam Long scrapId) { return service.approve(scrapId) ? "审批成功" : "审批失败"; }
    @GetMapping("/listByDrug") @ResponseBody
    public List<DrugScrapDTO> listByDrug(@RequestParam Long drugId) { return service.listByDrugId(drugId); }
    @GetMapping("/listByStatus") @ResponseBody
    public List<DrugScrapDTO> listByStatus(@RequestParam String status) { return service.listByStatus(status); }
}
