package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import cn.iocoder.hospital.manage.xxl.client.model.ApiResponse;
import cn.iocoder.hospital.manage.xxl.client.model.PageResult;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/admin-api/system")
public class AdminSystemFallbackController {

    private final AtomicLong idSeq = new AtomicLong(1000L);
    private final Map<String, List<Map<String, Object>>> moduleRows = new ConcurrentHashMap<>();

    public AdminSystemFallbackController() {
        moduleRows.put("dict-data", dictData());
        moduleRows.put("dict-type", dictTypes());
        moduleRows.put("dept", departments());
        moduleRows.put("user", users());
        moduleRows.put("role", roles());
        moduleRows.put("post", posts());
        moduleRows.put("menu", menus());
        moduleRows.put("tenant", tenants());
        moduleRows.put("tenant-package", tenantPackages());
        moduleRows.put("notify-message", new ArrayList<>());
        moduleRows.put("notify-template", new ArrayList<>());
        moduleRows.put("notice", new ArrayList<>());
    }

    @GetMapping("/{module}/simple-list")
    public ApiResponse<List<Map<String, Object>>> simpleList(@PathVariable String module) {
        return ApiResponse.success(rows(module));
    }

    @GetMapping("/{module}/list")
    public ApiResponse<List<Map<String, Object>>> list(@PathVariable String module,
                                                       @RequestParam Map<String, String> params) {
        return ApiResponse.success(rows(module));
    }

    @GetMapping("/{module}/page")
    public ApiResponse<PageResult<Map<String, Object>>> page(@PathVariable String module,
                                                             @RequestParam Map<String, String> params) {
        List<Map<String, Object>> all = rows(module);
        int pageNo = parseInt(params.get("pageNo"), 1);
        int pageSize = parseInt(params.get("pageSize"), 10);
        int from = Math.max((pageNo - 1) * pageSize, 0);
        if (from > all.size()) {
            from = all.size();
        }
        int to = Math.min(from + pageSize, all.size());
        return ApiResponse.success(new PageResult<>(all.subList(from, to), (long) all.size()));
    }

    @GetMapping("/{module}/get")
    public ApiResponse<Map<String, Object>> get(@PathVariable String module,
                                                @RequestParam(name = "id", required = false) Long id) {
        return ApiResponse.success(rows(module).stream()
                .filter(row -> id == null || id.equals(asLong(row.get("id"))))
                .findFirst()
                .orElse(null));
    }

    @GetMapping("/dict-data/type")
    public ApiResponse<List<Map<String, Object>>> dictDataByType(@RequestParam("type") String type) {
        return ApiResponse.success(rows("dict-data").stream()
                .filter(row -> type.equals(row.get("dictType")))
                .toList());
    }

    @GetMapping("/permission/list-role-menus")
    public ApiResponse<List<Long>> listRoleMenus(@RequestParam(name = "roleId", required = false) Long roleId) {
        return ApiResponse.success(rows("menu").stream().map(row -> asLong(row.get("id"))).toList());
    }

    @GetMapping("/permission/list-user-roles")
    public ApiResponse<List<Long>> listUserRoles(@RequestParam(name = "userId", required = false) Long userId) {
        return ApiResponse.success(List.of(1L));
    }

    @PostMapping("/permission/{action}")
    public ApiResponse<Boolean> assignPermission(@PathVariable String action,
                                                 @RequestBody(required = false) Map<String, Object> body) {
        return ApiResponse.success(Boolean.TRUE);
    }

    @PostMapping("/{module}/create")
    public ApiResponse<Long> create(@PathVariable String module, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> row = mutableBody(body);
        Long id = asLong(row.get("id"));
        if (id == null) {
            id = idSeq.incrementAndGet();
            row.put("id", id);
        }
        row.putIfAbsent("createTime", LocalDateTime.now().toString());
        rows(module).add(row);
        return ApiResponse.success(id);
    }

    @PutMapping("/{module}/update")
    public ApiResponse<Boolean> update(@PathVariable String module, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> row = mutableBody(body);
        Long id = asLong(row.get("id"));
        if (id == null) {
            return ApiResponse.success(Boolean.TRUE);
        }
        List<Map<String, Object>> rows = rows(module);
        rows.removeIf(item -> id.equals(asLong(item.get("id"))));
        rows.add(row);
        return ApiResponse.success(Boolean.TRUE);
    }

    @DeleteMapping("/{module}/delete")
    public ApiResponse<Boolean> delete(@PathVariable String module,
                                       @RequestParam(name = "id", required = false) Long id) {
        if (id != null) {
            rows(module).removeIf(row -> id.equals(asLong(row.get("id"))));
        }
        return ApiResponse.success(Boolean.TRUE);
    }

    @DeleteMapping("/{module}/delete-list")
    public ApiResponse<Boolean> deleteList(@PathVariable String module,
                                           @RequestParam(name = "ids", required = false) String ids) {
        if (ids != null && !ids.isBlank()) {
            for (String part : ids.split(",")) {
                try {
                    Long id = Long.parseLong(part.trim());
                    rows(module).removeIf(row -> id.equals(asLong(row.get("id"))));
                } catch (Exception ignored) {
                }
            }
        }
        return ApiResponse.success(Boolean.TRUE);
    }

    @GetMapping("/{module}/export-excel")
    public ResponseEntity<ByteArrayResource> exportExcel(@PathVariable String module) {
        byte[] bytes = ("module,total\n" + module + "," + rows(module).size() + "\n").getBytes(StandardCharsets.UTF_8);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.ms-excel"));
        headers.setContentDisposition(ContentDisposition.attachment().filename(module + ".csv").build());
        return ResponseEntity.ok().headers(headers).body(new ByteArrayResource(bytes));
    }

    private List<Map<String, Object>> rows(String module) {
        return moduleRows.computeIfAbsent(module, key -> new ArrayList<>());
    }

    private Map<String, Object> mutableBody(Map<String, Object> body) {
        return body == null ? new LinkedHashMap<>() : new LinkedHashMap<>(body);
    }

    private int parseInt(String raw, int defaultValue) {
        try {
            return raw == null || raw.isBlank() ? defaultValue : Integer.parseInt(raw);
        } catch (Exception ignored) {
            return defaultValue;
        }
    }

    private Long asLong(Object value) {
        try {
            if (value instanceof Number number) {
                return number.longValue();
            }
            return value == null ? null : Long.parseLong(value.toString());
        } catch (Exception ignored) {
            return null;
        }
    }

    private List<Map<String, Object>> dictTypes() {
        return new ArrayList<>(List.of(
                row("id", 1L, "name", "System Status", "type", "common_status", "status", 0),
                row("id", 2L, "name", "Patient Gender", "type", "system_user_sex", "status", 0)
        ));
    }

    private List<Map<String, Object>> dictData() {
        return new ArrayList<>(List.of(
                row("id", 1L, "dictType", "common_status", "label", "Enabled", "value", "0", "colorType", "success", "status", 0),
                row("id", 2L, "dictType", "common_status", "label", "Disabled", "value", "1", "colorType", "danger", "status", 0),
                row("id", 3L, "dictType", "system_user_sex", "label", "Male", "value", "1", "status", 0),
                row("id", 4L, "dictType", "system_user_sex", "label", "Female", "value", "0", "status", 0)
        ));
    }

    private List<Map<String, Object>> departments() {
        return new ArrayList<>(List.of(
                row("id", 1L, "name", "Hospital", "parentId", 0L, "status", 0),
                row("id", 101L, "name", "Internal Medicine", "parentId", 1L, "status", 0),
                row("id", 102L, "name", "Surgery", "parentId", 1L, "status", 0)
        ));
    }

    private List<Map<String, Object>> users() {
        return new ArrayList<>(List.of(
                row("id", 1L, "username", "admin", "nickname", "Admin", "deptId", 1L, "status", 0),
                row("id", 9001L, "username", "doctor.li", "nickname", "Dr. Li", "deptId", 101L, "status", 0)
        ));
    }

    private List<Map<String, Object>> roles() {
        return new ArrayList<>(List.of(row("id", 1L, "name", "Admin", "code", "admin", "status", 0)));
    }

    private List<Map<String, Object>> posts() {
        return new ArrayList<>(List.of(row("id", 1L, "name", "Doctor", "code", "doctor", "status", 0)));
    }

    private List<Map<String, Object>> menus() {
        return new ArrayList<>(List.of(row("id", 1L, "name", "Hospital Management", "parentId", 0L, "type", 1)));
    }

    private List<Map<String, Object>> tenants() {
        return new ArrayList<>(List.of(row("id", 1L, "name", "Default Tenant", "contactName", "admin", "status", 0)));
    }

    private List<Map<String, Object>> tenantPackages() {
        return new ArrayList<>(List.of(row("id", 1L, "name", "Default Package", "status", 0)));
    }

    private Map<String, Object> row(Object... values) {
        Map<String, Object> row = new LinkedHashMap<>();
        for (int i = 0; i + 1 < values.length; i += 2) {
            row.put(values[i].toString(), values[i + 1]);
        }
        return row;
    }
}
