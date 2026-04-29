package cn.iocoder.hospital.manage.xxl.client.controller;

import cn.iocoder.hospital.manage.xxl.api.DrugRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/drug")
public class DrugController {
    
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugRpcService drugRpcService;

    @GetMapping("/get")
    @ResponseBody
    public DrugDTO getById(@RequestParam Long drugId) {
        return drugRpcService.getById(drugId);
    }

    @PostMapping("/create")
    @ResponseBody
    public String create(@RequestBody DrugDTO drugDTO) {
        boolean result = drugRpcService.create(drugDTO);
        return result ? "创建成功" : "创建失败";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestBody DrugDTO drugDTO) {
        boolean result = drugRpcService.update(drugDTO);
        return result ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Long drugId) {
        boolean result = drugRpcService.delete(drugId);
        return result ? "删除成功" : "删除失败";
    }

    @GetMapping("/list")
    @ResponseBody
    public List<DrugDTO> list() {
        return drugRpcService.list();
    }

    @GetMapping("/listByCategory")
    @ResponseBody
    public List<DrugDTO> listByCategory(@RequestParam String category) {
        return drugRpcService.listByCategory(category);
    }

    @PostMapping("/updateStock")
    @ResponseBody
    public String updateStock(@RequestParam Long drugId, @RequestParam Integer quantity) {
        boolean result = drugRpcService.updateStock(drugId, quantity);
        return result ? "库存更新成功" : "库存更新失败";
    }

    @GetMapping("/listLowStock")
    @ResponseBody
    public List<DrugDTO> listLowStock() {
        return drugRpcService.listLowStock();
    }
}
