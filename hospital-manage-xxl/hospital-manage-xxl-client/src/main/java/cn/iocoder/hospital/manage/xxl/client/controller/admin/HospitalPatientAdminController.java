package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import cn.iocoder.hospital.manage.xxl.api.PatientRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientDTO;
import cn.iocoder.hospital.manage.xxl.client.model.ApiResponse;
import cn.iocoder.hospital.manage.xxl.client.model.PageResult;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin-api/hospital/patient")
public class HospitalPatientAdminController {

    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private PatientRpcService patientRpcService;

    @GetMapping("/page")
    public ApiResponse<PageResult<Map<String, Object>>> page(@RequestParam Map<String, String> params) {
        List<Map<String, Object>> all = queryPatients(params);
        int pageNo = parseInt(params.get("pageNo"), 1);
        int pageSize = parseInt(params.get("pageSize"), 10);
        int fromIndex = Math.max((pageNo - 1) * pageSize, 0);
        if (fromIndex > all.size()) {
            fromIndex = all.size();
        }
        int toIndex = Math.min(fromIndex + pageSize, all.size());
        List<Map<String, Object>> pageList = all.subList(fromIndex, toIndex);
        return ApiResponse.success(new PageResult<>(pageList, (long) all.size()));
    }

    @GetMapping("/get")
    public ApiResponse<Map<String, Object>> get(@RequestParam("id") Long id) {
        PatientDTO dto = patientRpcService.getById(id);
        return ApiResponse.success(dto == null ? null : toPatientView(dto));
    }

    @PostMapping("/create")
    public ApiResponse<Boolean> create(@RequestBody Map<String, Object> body) {
        return ApiResponse.success(patientRpcService.create(toPatientDTO(body)));
    }

    @PutMapping("/update")
    public ApiResponse<Boolean> update(@RequestBody Map<String, Object> body) {
        return ApiResponse.success(patientRpcService.update(toPatientDTO(body)));
    }

    @DeleteMapping("/delete")
    public ApiResponse<Boolean> delete(@RequestParam("id") Long id) {
        return ApiResponse.success(patientRpcService.delete(id));
    }

    @DeleteMapping("/delete-list")
    public ApiResponse<Boolean> deleteList(@RequestParam("ids") String ids) {
        boolean allSuccess = true;
        for (Long id : parseIdList(ids)) {
            allSuccess = patientRpcService.delete(id) && allSuccess;
        }
        return ApiResponse.success(allSuccess);
    }

    @GetMapping("/export-excel")
    public ResponseEntity<ByteArrayResource> exportExcel(@RequestParam Map<String, String> params) {
        List<Map<String, Object>> all = queryPatients(params);
        StringBuilder csv = new StringBuilder();
        csv.append("patientId,patientName,gender,age,idCard,phone,address,patientType,status,createBy,updateBy,remark\n");
        for (Map<String, Object> row : all) {
            csv.append(csvCell(row.get("patientId"))).append(',')
                    .append(csvCell(row.get("patientName"))).append(',')
                    .append(csvCell(row.get("gender"))).append(',')
                    .append(csvCell(row.get("age"))).append(',')
                    .append(csvCell(row.get("idCard"))).append(',')
                    .append(csvCell(row.get("phone"))).append(',')
                    .append(csvCell(row.get("address"))).append(',')
                    .append(csvCell(row.get("patientType"))).append(',')
                    .append(csvCell(row.get("status"))).append(',')
                    .append(csvCell(row.get("createBy"))).append(',')
                    .append(csvCell(row.get("updateBy"))).append(',')
                    .append(csvCell(row.get("remark")))
                    .append('\n');
        }
        byte[] bytes = csv.toString().getBytes(StandardCharsets.UTF_8);
        ByteArrayResource resource = new ByteArrayResource(bytes);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.ms-excel"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("patient.csv").build());
        return ResponseEntity.ok().headers(headers).body(resource);
    }

    private List<Map<String, Object>> queryPatients(Map<String, String> params) {
        List<PatientDTO> list = patientRpcService.list();
        if (list == null) {
            return Collections.emptyList();
        }
        return list.stream()
                .map(this::toPatientView)
                .filter(item -> matchesText(item.get("patientName"), params.get("patientName")))
                .filter(item -> matchesText(item.get("gender"), params.get("gender")))
                .filter(item -> matchesText(item.get("age"), params.get("age")))
                .filter(item -> matchesText(item.get("idCard"), params.get("idCard")))
                .filter(item -> matchesText(item.get("phone"), params.get("phone")))
                .filter(item -> matchesText(item.get("address"), params.get("address")))
                .filter(item -> matchesText(item.get("allergyHistory"), params.get("allergyHistory")))
                .filter(item -> matchesText(item.get("pastMedicalHistory"), params.get("pastMedicalHistory")))
                .filter(item -> matchesText(item.get("patientType"), params.get("patientType")))
                .filter(item -> matchesText(item.get("status"), params.get("status")))
                .filter(item -> matchesText(item.get("createBy"), params.get("createBy")))
                .filter(item -> matchesText(item.get("updateBy"), params.get("updateBy")))
                .filter(item -> matchesText(item.get("remark"), params.get("remark")))
                .collect(Collectors.toList());
    }

    private Map<String, Object> toPatientView(PatientDTO dto) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("patientId", dto.getPatientId());
        map.put("patientName", dto.getPatientName());
        map.put("gender", parseOptionValue(dto.getGender()));
        map.put("age", dto.getAge());
        map.put("idCard", dto.getIdCard());
        map.put("phone", dto.getPhone());
        map.put("address", dto.getAddress());
        map.put("allergyHistory", dto.getAllergyHistory());
        map.put("pastMedicalHistory", dto.getPastMedicalHistory());
        map.put("patientType", parseOptionValue(dto.getPatientType()));
        map.put("status", parseOptionValue(dto.getStatus()));
        map.put("createBy", dto.getCreateBy() != null ? dto.getCreateBy() : dto.getCreator());
        map.put("updateBy", dto.getUpdateBy() != null ? dto.getUpdateBy() : dto.getUpdater());
        map.put("remark", dto.getRemark());
        map.put("createTime", dto.getCreateTime());
        map.put("updateTime", dto.getUpdateTime());
        return map;
    }

    private PatientDTO toPatientDTO(Map<String, Object> body) {
        PatientDTO dto = new PatientDTO();
        dto.setPatientId(parseLong(body.get("patientId")));
        dto.setPatientName(asString(body.get("patientName")));
        dto.setGender(asString(body.get("gender")));
        dto.setAge(parseInteger(body.get("age")));
        dto.setIdCard(asString(body.get("idCard")));
        dto.setPhone(asString(body.get("phone")));
        dto.setAddress(asString(body.get("address")));
        dto.setAllergyHistory(asString(body.get("allergyHistory")));
        dto.setPastMedicalHistory(asString(body.get("pastMedicalHistory")));
        dto.setPatientType(asString(body.get("patientType")));
        dto.setStatus(asString(body.get("status")));
        dto.setCreateBy(asString(body.get("createBy")));
        dto.setCreator(asString(body.get("createBy")));
        dto.setUpdateBy(asString(body.get("updateBy")));
        dto.setUpdater(asString(body.get("updateBy")));
        dto.setRemark(asString(body.get("remark")));
        return dto;
    }

    private List<Long> parseIdList(String rawIds) {
        if (rawIds == null || rawIds.isBlank()) {
            return Collections.emptyList();
        }
        String[] parts = rawIds.split(",");
        List<Long> result = new ArrayList<>(parts.length);
        for (String part : parts) {
            Long id = parseLong(part);
            if (id != null) {
                result.add(id);
            }
        }
        return result;
    }

    private boolean matchesText(Object value, String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return true;
        }
        if (value == null) {
            return false;
        }
        String left = Objects.toString(value).toLowerCase(Locale.ROOT);
        String right = keyword.toLowerCase(Locale.ROOT);
        return left.contains(right);
    }

    private String csvCell(Object value) {
        if (value == null) {
            return "";
        }
        String text = Objects.toString(value);
        String escaped = text.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }

    private Integer parseInt(String raw, int defaultValue) {
        try {
            if (raw == null || raw.isBlank()) {
                return defaultValue;
            }
            return Integer.parseInt(raw);
        } catch (Exception ex) {
            return defaultValue;
        }
    }

    private Integer parseInteger(Object value) {
        try {
            if (value == null) {
                return null;
            }
            if (value instanceof Number number) {
                return number.intValue();
            }
            String text = Objects.toString(value).trim();
            if (text.isEmpty()) {
                return null;
            }
            return Integer.parseInt(text);
        } catch (Exception ex) {
            return null;
        }
    }

    private Long parseLong(Object value) {
        try {
            if (value == null) {
                return null;
            }
            if (value instanceof Number number) {
                return number.longValue();
            }
            String text = Objects.toString(value).trim();
            if (text.isEmpty()) {
                return null;
            }
            return Long.parseLong(text);
        } catch (Exception ex) {
            return null;
        }
    }

    private Object parseOptionValue(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return Integer.parseInt(value);
        } catch (Exception ex) {
            return value;
        }
    }

    private String asString(Object value) {
        if (value == null) {
            return null;
        }
        String text = Objects.toString(value).trim();
        return text.isEmpty() ? null : text;
    }
}
