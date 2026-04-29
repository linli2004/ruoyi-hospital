package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InspectionItemRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionItemDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inspection-item")
public class InspectionItemController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InspectionItemRpcService service;
    @GetMapping("/get") @ResponseBody
    public InspectionItemDTO getById(@RequestParam Long itemId) { return service.getById(itemId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InspectionItemDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody InspectionItemDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @DeleteMapping("/delete") @ResponseBody
    public String delete(@RequestParam Long itemId) { return service.delete(itemId) ? "删除成功" : "删除失败"; }
    @GetMapping("/list") @ResponseBody
    public List<InspectionItemDTO> list() { return service.list(); }
    @GetMapping("/listByCategory") @ResponseBody
    public List<InspectionItemDTO> listByCategory(@RequestParam String category) { return service.listByCategory(category); }
}
