package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/admin-api/system/captcha")
public class AdminCaptchaController {

    private static final String PIXEL_BASE64 = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+yF9cAAAAASUVORK5CYII=";

    @PostMapping("/get")
    public Map<String, Object> getCaptcha(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> data = new LinkedHashMap<>();
        Map<String, Object> repData = new LinkedHashMap<>();
        repData.put("token", "captcha-" + UUID.randomUUID());
        repData.put("secretKey", "mock-secret");
        repData.put("originalImageBase64", PIXEL_BASE64);
        repData.put("jigsawImageBase64", PIXEL_BASE64);
        repData.put("wordList", List.of("医", "院", "管"));
        data.put("repCode", "0000");
        data.put("repMsg", "success");
        data.put("repData", repData);
        return data;
    }

    @PostMapping("/check")
    public Map<String, Object> checkCaptcha(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("repCode", "0000");
        data.put("repMsg", "success");
        data.put("repData", Boolean.TRUE);
        return data;
    }
}
