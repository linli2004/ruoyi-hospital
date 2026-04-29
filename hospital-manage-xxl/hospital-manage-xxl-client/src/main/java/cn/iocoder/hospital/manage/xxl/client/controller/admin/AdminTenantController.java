package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import cn.iocoder.hospital.manage.xxl.client.model.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin-api/system/tenant")
public class AdminTenantController {

    @GetMapping("/get-id-by-name")
    public ApiResponse<Long> getTenantIdByName(@RequestParam(name = "name", required = false) String name) {
        return ApiResponse.success(1L);
    }

    @GetMapping("/get-by-website")
    public ApiResponse<Map<String, Object>> getTenantByWebsite(@RequestParam(name = "website", required = false) String website) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("id", 1L);
        data.put("name", "hospital-manage");
        data.put("website", website == null ? "localhost" : website);
        data.put("contactName", "admin");
        return ApiResponse.success(data);
    }

    @GetMapping("/simple-list")
    public ApiResponse<List<Map<String, Object>>> simpleList() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("id", 1L);
        data.put("name", "默认租户");
        return ApiResponse.success(List.of(data));
    }
}
