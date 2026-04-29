package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import cn.iocoder.hospital.manage.xxl.client.model.ApiResponse;
import cn.iocoder.hospital.manage.xxl.client.model.PageResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin-api/system/notify-message")
public class AdminNotifyMessageController {

    @GetMapping("/get-unread-count")
    public ApiResponse<Long> getUnreadCount() {
        return ApiResponse.success(0L);
    }

    @GetMapping("/get-unread-list")
    public ApiResponse<List<Map<String, Object>>> getUnreadList() {
        return ApiResponse.success(CollectionsHolder.EMPTY_LIST);
    }

    @GetMapping("/page")
    public ApiResponse<PageResult<Map<String, Object>>> page(@RequestParam Map<String, String> params) {
        return ApiResponse.success(new PageResult<>(new ArrayList<>(), 0L));
    }

    @GetMapping("/my-page")
    public ApiResponse<PageResult<Map<String, Object>>> myPage(@RequestParam Map<String, String> params) {
        return ApiResponse.success(new PageResult<>(new ArrayList<>(), 0L));
    }

    @PutMapping("/update-read")
    public ApiResponse<Boolean> updateRead(@RequestParam(name = "ids", required = false) List<Long> ids) {
        return ApiResponse.success(Boolean.TRUE);
    }

    @PutMapping("/update-all-read")
    public ApiResponse<Boolean> updateAllRead() {
        return ApiResponse.success(Boolean.TRUE);
    }

    private static class CollectionsHolder {
        private static final List<Map<String, Object>> EMPTY_LIST = List.of();
    }
}
