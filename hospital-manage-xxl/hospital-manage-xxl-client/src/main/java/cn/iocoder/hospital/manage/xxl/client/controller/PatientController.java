package cn.iocoder.hospital.manage.xxl.client.controller;

import cn.iocoder.hospital.manage.xxl.api.PatientRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/patient")
public class PatientController {
    
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private PatientRpcService patientRpcService;

    @GetMapping("/get")
    @ResponseBody
    public PatientDTO getById(@RequestParam Long patientId) {
        return patientRpcService.getById(patientId);
    }

    @PostMapping("/create")
    @ResponseBody
    public String create(@RequestBody PatientDTO patientDTO) {
        boolean result = patientRpcService.create(patientDTO);
        return result ? "创建成功" : "创建失败";
    }

    @PostMapping("/update")
    @ResponseBody
    public String update(@RequestBody PatientDTO patientDTO) {
        boolean result = patientRpcService.update(patientDTO);
        return result ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Long patientId) {
        boolean result = patientRpcService.delete(patientId);
        return result ? "删除成功" : "删除失败";
    }

    @GetMapping("/list")
    @ResponseBody
    public List<PatientDTO> list() {
        return patientRpcService.list();
    }

    @GetMapping("/listByPatientType")
    @ResponseBody
    public List<PatientDTO> listByPatientType(@RequestParam String patientType) {
        return patientRpcService.listByPatientType(patientType);
    }
}
