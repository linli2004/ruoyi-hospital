package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import cn.iocoder.hospital.manage.xxl.api.DrugRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugDTO;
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
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin-api/hospital/drug")
public class HospitalDrugAdminController {

    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugRpcService drugRpcService;

    @GetMapping("/page")
    public ApiResponse<PageResult<Map<String, Object>>> page(@RequestParam Map<String, String> params) {
        List<Map<String, Object>> all = queryDrugs(params);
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
        DrugDTO dto = drugRpcService.getById(id);
        return ApiResponse.success(dto == null ? null : toDrugView(dto));
    }

    @PostMapping("/create")
    public ApiResponse<Boolean> create(@RequestBody Map<String, Object> body) {
        return ApiResponse.success(drugRpcService.create(toDrugDTO(body)));
    }

    @PutMapping("/update")
    public ApiResponse<Boolean> update(@RequestBody Map<String, Object> body) {
        return ApiResponse.success(drugRpcService.update(toDrugDTO(body)));
    }

    @DeleteMapping("/delete")
    public ApiResponse<Boolean> delete(@RequestParam("id") Long id) {
        return ApiResponse.success(drugRpcService.delete(id));
    }

    @DeleteMapping("/delete-list")
    public ApiResponse<Boolean> deleteList(@RequestParam("ids") String ids) {
        boolean allSuccess = true;
        for (Long id : parseIdList(ids)) {
            allSuccess = drugRpcService.delete(id) && allSuccess;
        }
        return ApiResponse.success(allSuccess);
    }

    @GetMapping("/export-excel")
    public ResponseEntity<ByteArrayResource> exportExcel(@RequestParam Map<String, String> params) {
        List<Map<String, Object>> all = queryDrugs(params);
        StringBuilder csv = new StringBuilder();
        csv.append("drugId,drugNo,drugName,specification,manufacturer,dosageForm,drugType,unit,unitPrice,stock,warningStock,expireDate,status,createBy,updateBy,remark\n");
        for (Map<String, Object> row : all) {
            csv.append(csvCell(row.get("drugId"))).append(',')
                    .append(csvCell(row.get("drugNo"))).append(',')
                    .append(csvCell(row.get("drugName"))).append(',')
                    .append(csvCell(row.get("specification"))).append(',')
                    .append(csvCell(row.get("manufacturer"))).append(',')
                    .append(csvCell(row.get("dosageForm"))).append(',')
                    .append(csvCell(row.get("drugType"))).append(',')
                    .append(csvCell(row.get("unit"))).append(',')
                    .append(csvCell(row.get("unitPrice"))).append(',')
                    .append(csvCell(row.get("stock"))).append(',')
                    .append(csvCell(row.get("warningStock"))).append(',')
                    .append(csvCell(row.get("expireDate"))).append(',')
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
        headers.setContentDisposition(ContentDisposition.attachment().filename("drug.csv").build());
        return ResponseEntity.ok().headers(headers).body(resource);
    }

    private List<Map<String, Object>> queryDrugs(Map<String, String> params) {
        List<DrugDTO> list = drugRpcService.list();
        if (list == null) {
            return Collections.emptyList();
        }
        return list.stream()
                .map(this::toDrugView)
                .filter(item -> matchesText(item.get("drugNo"), params.get("drugNo")))
                .filter(item -> matchesText(item.get("drugName"), params.get("drugName")))
                .filter(item -> matchesText(item.get("specification"), params.get("specification")))
                .filter(item -> matchesText(item.get("manufacturer"), params.get("manufacturer")))
                .filter(item -> matchesText(item.get("dosageForm"), params.get("dosageForm")))
                .filter(item -> matchesText(item.get("drugType"), params.get("drugType")))
                .filter(item -> matchesText(item.get("unit"), params.get("unit")))
                .filter(item -> matchesText(item.get("unitPrice"), params.get("unitPrice")))
                .filter(item -> matchesText(item.get("stock"), params.get("stock")))
                .filter(item -> matchesText(item.get("warningStock"), params.get("warningStock")))
                .filter(item -> matchesText(item.get("status"), params.get("status")))
                .filter(item -> matchesText(item.get("createBy"), params.get("createBy")))
                .filter(item -> matchesText(item.get("updateBy"), params.get("updateBy")))
                .filter(item -> matchesText(item.get("remark"), params.get("remark")))
                .collect(Collectors.toList());
    }

    private Map<String, Object> toDrugView(DrugDTO dto) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("drugId", dto.getDrugId());
        map.put("drugNo", dto.getDrugNo() != null ? dto.getDrugNo() : dto.getDrugCode());
        map.put("drugName", dto.getDrugName());
        map.put("specification", dto.getSpecification());
        map.put("manufacturer", dto.getManufacturer());
        map.put("dosageForm", dto.getDosageForm() != null ? dto.getDosageForm() : dto.getSupplierId());
        map.put("drugType", dto.getDrugType() != null ? dto.getDrugType() : dto.getCategory());
        map.put("unit", dto.getUnit());
        map.put("unitPrice", dto.getUnitPrice() != null ? dto.getUnitPrice() : dto.getPrice());
        map.put("stock", dto.getStock() != null ? dto.getStock() : dto.getStockQuantity());
        map.put("warningStock", dto.getWarningStock() != null ? dto.getWarningStock() : dto.getMinStock());
        map.put("expireDate", dto.getExpireDate() != null ? dto.getExpireDate() : dto.getExpiryDate());
        map.put("allergyTips", dto.getAllergyTips());
        map.put("status", parseOptionValue(dto.getStatus()));
        map.put("createBy", dto.getCreateBy() != null ? dto.getCreateBy() : dto.getCreator());
        map.put("updateBy", dto.getUpdateBy() != null ? dto.getUpdateBy() : dto.getUpdater());
        map.put("remark", dto.getRemark());
        map.put("createTime", dto.getCreateTime());
        map.put("updateTime", dto.getUpdateTime());
        return map;
    }

    private DrugDTO toDrugDTO(Map<String, Object> body) {
        DrugDTO dto = new DrugDTO();
        dto.setDrugId(parseLong(body.get("drugId")));
        dto.setDrugNo(asString(body.get("drugNo")));
        dto.setDrugCode(asString(body.get("drugNo")));
        dto.setDrugName(asString(body.get("drugName")));
        dto.setSpecification(asString(body.get("specification")));
        dto.setManufacturer(asString(body.get("manufacturer")));
        dto.setDosageForm(asString(body.get("dosageForm")));
        dto.setSupplierId(asString(body.get("dosageForm")));
        dto.setDrugType(asString(body.get("drugType")));
        dto.setCategory(asString(body.get("drugType")));
        dto.setUnit(asString(body.get("unit")));
        dto.setUnitPrice(parseBigDecimal(body.get("unitPrice")));
        dto.setPrice(parseDouble(body.get("unitPrice")));
        dto.setStock(parseInteger(body.get("stock")));
        dto.setStockQuantity(parseInteger(body.get("stock")));
        dto.setWarningStock(parseInteger(body.get("warningStock")));
        dto.setMinStock(parseInteger(body.get("warningStock")));
        LocalDateTime expireDateTime = parseLocalDateTime(body.get("expireDate"));
        dto.setExpiryDate(expireDateTime);
        dto.setExpireDate(expireDateTime == null ? null : expireDateTime.toLocalDate());
        dto.setAllergyTips(asString(body.get("allergyTips")));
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

    private Double parseDouble(Object value) {
        try {
            if (value == null) {
                return null;
            }
            if (value instanceof Number number) {
                return number.doubleValue();
            }
            String text = Objects.toString(value).trim();
            if (text.isEmpty()) {
                return null;
            }
            return Double.parseDouble(text);
        } catch (Exception ex) {
            return null;
        }
    }

    private BigDecimal parseBigDecimal(Object value) {
        try {
            if (value == null) {
                return null;
            }
            String text = Objects.toString(value).trim();
            if (text.isEmpty()) {
                return null;
            }
            return new BigDecimal(text);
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

    private LocalDateTime parseLocalDateTime(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalDateTime localDateTime) {
            return localDateTime;
        }
        if (value instanceof Number number) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(number.longValue()), ZoneId.systemDefault());
        }
        String text = Objects.toString(value).trim();
        if (text.isEmpty()) {
            return null;
        }
        if (text.matches("^\\d+$")) {
            long epoch = Long.parseLong(text);
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(epoch), ZoneId.systemDefault());
        }
        try {
            return LocalDateTime.parse(text, DateTimeFormatter.ISO_DATE_TIME);
        } catch (Exception ignored) {
        }
        try {
            return LocalDateTime.parse(text, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (Exception ignored) {
        }
        try {
            return LocalDate.parse(text, DateTimeFormatter.ISO_DATE).atStartOfDay();
        } catch (Exception ignored) {
        }
        return null;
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
