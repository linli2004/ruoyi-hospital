package cn.iocoder.hospital.manage.xxl.client.controller;
import cn.iocoder.hospital.manage.xxl.api.InpatientDrugDeliveryRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientDrugDeliveryDTO;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/inpatient-drug-delivery")
public class InpatientDrugDeliveryController {
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientDrugDeliveryRpcService service;
    @GetMapping("/get") @ResponseBody
    public InpatientDrugDeliveryDTO getById(@RequestParam Long deliveryId) { return service.getById(deliveryId); }
    @PostMapping("/create") @ResponseBody
    public String create(@RequestBody InpatientDrugDeliveryDTO dto) { return service.create(dto) ? "创建成功" : "创建失败"; }
    @PostMapping("/update") @ResponseBody
    public String update(@RequestBody InpatientDrugDeliveryDTO dto) { return service.update(dto) ? "更新成功" : "更新失败"; }
    @GetMapping("/listByPatient") @ResponseBody
    public List<InpatientDrugDeliveryDTO> listByPatient(@RequestParam Long patientId) { return service.listByPatientId(patientId); }
    @PostMapping("/confirmDelivery") @ResponseBody
    public String confirmDelivery(@RequestParam Long deliveryId) { return service.confirmDelivery(deliveryId) ? "确认成功" : "确认失败"; }
}
