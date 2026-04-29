package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.SupplierRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.SupplierDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/supplier")
public class SupplierController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private SupplierRpcService service;
    @GetMapping("/get") @ResponseBody
    public SupplierDTO getById(@RequestParam Long supplierId) { return service.getById(supplierId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody SupplierDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody SupplierDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @DeleteMapping("/delete") @ResponseBody
    public String delete(@RequestParam Long supplierId) { return service.delete(supplierId) ? "删除成功" : "删除失败"; }
    @GetMapping("/list") @ResponseBody
    public List<SupplierDTO> list() { return service.list(); }
    @GetMapping("/listByType") @ResponseBody
    public List<SupplierDTO> listByType(@RequestParam String supplierType) { return service.listByType(supplierType); }
}
