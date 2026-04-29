package cn.iocoder.hospital.manage.xxl.client.controller;

import cn.iocoder.hospital.manage.xxl.api.OutpatientRegistrationRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientRegistrationDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/outpatient-registration")
public class OutpatientRegistrationController {
    
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientRegistrationRpcService service;

    @GetMapping("/get")
    @ResponseBody
    public OutpatientRegistrationDTO getById(@RequestParam Long registrationId) {
        return service.getById(registrationId);
    }

    @PostMapping("/create")
    @ResponseBody
    public String create(@RequestBody OutpatientRegistrationDTO dto) {
        return service.create(dto) ? "创建成功" : "创建失败";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestBody OutpatientRegistrationDTO dto) {
        return service.update(dto) ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Long registrationId) {
        return service.delete(registrationId) ? "删除成功" : "删除失败";
    }

    @GetMapping("/list")
    @ResponseBody
    public List<OutpatientRegistrationDTO> list() {
        return service.list();
    }

    @GetMapping("/cancel")
    @ResponseBody
    public String cancel(@RequestParam Long registrationId, @RequestParam String reason) {
        return service.cancel(registrationId, reason) ? "取消成功" : "取消失败";
    }
}
