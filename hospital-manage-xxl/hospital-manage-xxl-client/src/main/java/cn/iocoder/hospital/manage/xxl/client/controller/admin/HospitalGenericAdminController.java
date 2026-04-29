package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import cn.iocoder.hospital.manage.xxl.api.DrugInboundRpcService;
import cn.iocoder.hospital.manage.xxl.api.DrugOutboundRpcService;
import cn.iocoder.hospital.manage.xxl.api.DrugRpcService;
import cn.iocoder.hospital.manage.xxl.api.DrugScrapRpcService;
import cn.iocoder.hospital.manage.xxl.api.HospitalBedRpcService;
import cn.iocoder.hospital.manage.xxl.api.InpatientAdviceRpcService;
import cn.iocoder.hospital.manage.xxl.api.InpatientCourseRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.InpatientDrugDeliveryRpcService;
import cn.iocoder.hospital.manage.xxl.api.InpatientNursingRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.InpatientRegistrationRpcService;
import cn.iocoder.hospital.manage.xxl.api.InpatientSettlementRpcService;
import cn.iocoder.hospital.manage.xxl.api.InspectionApplyRpcService;
import cn.iocoder.hospital.manage.xxl.api.InspectionItemRpcService;
import cn.iocoder.hospital.manage.xxl.api.InspectionReportRpcService;
import cn.iocoder.hospital.manage.xxl.api.OutpatientChargeRpcService;
import cn.iocoder.hospital.manage.xxl.api.OutpatientMedicalRecordRpcService;
import cn.iocoder.hospital.manage.xxl.api.OutpatientPrescriptionRpcService;
import cn.iocoder.hospital.manage.xxl.api.OutpatientPrescriptionItemRpcService;
import cn.iocoder.hospital.manage.xxl.api.OutpatientRegistrationRpcService;
import cn.iocoder.hospital.manage.xxl.api.PatientRpcService;
import cn.iocoder.hospital.manage.xxl.api.PatientFollowRpcService;
import cn.iocoder.hospital.manage.xxl.api.SupplierRpcService;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugInboundDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugOutboundDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.DrugScrapDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.HospitalBedDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientAdviceDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientCourseRecordDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientDrugDeliveryDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientNursingRecordDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientRegistrationDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InpatientSettlementDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionApplyDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionItemDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.InspectionReportDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientChargeDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientMedicalRecordDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientPrescriptionDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientPrescriptionItemDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.OutpatientRegistrationDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.PatientFollowDTO;
import cn.iocoder.hospital.manage.xxl.api.dto.SupplierDTO;
import cn.iocoder.hospital.manage.xxl.client.model.ApiResponse;
import cn.iocoder.hospital.manage.xxl.client.model.PageResult;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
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

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

@RestController
@RequestMapping("/admin-api/hospital")
public class HospitalGenericAdminController {

    @Resource
    private ObjectMapper objectMapper;

    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugRpcService drugRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugInboundRpcService drugInboundRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugOutboundRpcService drugOutboundRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private DrugScrapRpcService drugScrapRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private HospitalBedRpcService hospitalBedRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientAdviceRpcService inpatientAdviceRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientCourseRecordRpcService inpatientCourseRecordRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientDrugDeliveryRpcService inpatientDrugDeliveryRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientNursingRecordRpcService inpatientNursingRecordRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientRegistrationRpcService inpatientRegistrationRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InpatientSettlementRpcService inpatientSettlementRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InspectionApplyRpcService inspectionApplyRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InspectionItemRpcService inspectionItemRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private InspectionReportRpcService inspectionReportRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientChargeRpcService outpatientChargeRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientMedicalRecordRpcService outpatientMedicalRecordRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientPrescriptionRpcService outpatientPrescriptionRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientPrescriptionItemRpcService outpatientPrescriptionItemRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private OutpatientRegistrationRpcService outpatientRegistrationRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private PatientRpcService patientRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private PatientFollowRpcService patientFollowRpcService;
    @XxlRpcReference(appname = "hospital-manage-xxl-server")
    private SupplierRpcService supplierRpcService;

    private final Map<String, ModuleMeta> modules = new LinkedHashMap<>();
    private final Map<Long, OutpatientPrescriptionItemDTO> outpatientPrescriptionItems = new ConcurrentHashMap<>();
    private final AtomicLong outpatientPrescriptionItemIdSeq = new AtomicLong(1L);

    @PostConstruct
    public void initModules() {
        modules.put("drug", module("drugId", DrugDTO.class, drugRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("list"), stringList("listByCategory", "drugType", "default"))));
        modules.put("drug-inbound", module("inboundId", DrugInboundDTO.class, drugInboundRpcService, "getById", "create", "update", null,
                List.of(longList("listByDrugId", "drugId", 1L), longList("listBySupplierId", "supplierId", 1L))));
        modules.put("drug-outbound", module("outboundId", DrugOutboundDTO.class, drugOutboundRpcService, "getById", "create", null, null,
                List.of(longList("listByDrugId", "drugId", 1L), stringList("listByOutboundType", "outboundType", "0"))));
        modules.put("drug-scrap", module("scrapId", DrugScrapDTO.class, drugScrapRpcService, "getById", "create", null, null,
                List.of(longList("listByDrugId", "drugId", 1L), stringList("listByStatus", "status", "0"))));
        ModuleMeta bedModule = module("bedId", HospitalBedDTO.class, hospitalBedRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("list"), longList("listByDeptId", "deptId", 1L), stringList("listByStatus", "status", "0")));
        modules.put("bed", bedModule);
        modules.put("hospital-bed", bedModule);
        modules.put("hospitalbed", bedModule);
        modules.put("inpatient-advice", module("adviceId", InpatientAdviceDTO.class, inpatientAdviceRpcService, "getById", "create", "update", null,
                List.of(longList("listByPatientId", "patientId", 1L), stringList("listByStatus", "status", "0"))));
        modules.put("inpatient-course-record", module("courseId", InpatientCourseRecordDTO.class, inpatientCourseRecordRpcService, "getById", "create", "update", null,
                List.of(longList("listByPatientId", "patientId", 1L))));
        modules.put("inpatient-drug-delivery", module("deliveryId", InpatientDrugDeliveryDTO.class, inpatientDrugDeliveryRpcService, "getById", "create", "update", null,
                List.of(longList("listByPatientId", "patientId", 1L))));
        modules.put("inpatient-nursing-record", module("nursingId", InpatientNursingRecordDTO.class, inpatientNursingRecordRpcService, "getById", "create", null, null,
                List.of(longList("listByPatientId", "patientId", 1L), longList("listByNurseId", "nurseId", 1L))));
        modules.put("inpatient-registration", module("inpatientId", InpatientRegistrationDTO.class, inpatientRegistrationRpcService, "getById", "create", "update", "delete",
                List.of(longList("listByPatientId", "patientId", 1L), stringList("listByStatus", "status", "0"))));
        modules.put("inpatient-settlement", module("settlementId", InpatientSettlementDTO.class, inpatientSettlementRpcService, "getById", "create", null, null,
                List.of(longList("listByPatientId", "patientId", 1L))));
        modules.put("inspection-apply", module("applyId", InspectionApplyDTO.class, inspectionApplyRpcService, "getById", "create", "update", null,
                List.of(longList("listByPatientId", "patientId", 1L), longList("listByDoctorId", "doctorId", 1L))));
        modules.put("inspection-item", module("itemId", InspectionItemDTO.class, inspectionItemRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("list"), stringList("listByCategory", "category", "default"))));
        modules.put("inspection-report", module("reportId", InspectionReportDTO.class, inspectionReportRpcService, "getById", "create", "update", null,
                List.of(longList("listByPatientId", "patientId", 1L), longList("listByApplyId", "applyId", 1L))));
        modules.put("outpatient-charge", module("chargeId", OutpatientChargeDTO.class, outpatientChargeRpcService, "getById", "create", null, null,
                List.of(longList("listByPatientId", "patientId", 1L), twoStringList("listByDate", "startDate", "endDate", "2000-01-01", "2099-12-31"))));
        modules.put("outpatient-medical-record", module("medicalRecordId", OutpatientMedicalRecordDTO.class, outpatientMedicalRecordRpcService, "getById", "create", "update", "delete",
                List.of(longList("listByPatientId", "patientId", 1L), longList("listByDoctorId", "doctorId", 1L))));
        modules.put("outpatient-prescription", module("prescriptionId", OutpatientPrescriptionDTO.class, outpatientPrescriptionRpcService, "getById", "create", "update", "delete",
                List.of(longList("listByPatientId", "patientId", 1L), longList("listByDoctorId", "doctorId", 1L))));
        modules.put("outpatient-registration", module("registrationId", OutpatientRegistrationDTO.class, outpatientRegistrationRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("list"), longList("listByDeptId", "deptId", 1L), localDateList("listByDate", "date", LocalDate.now()))));
        modules.put("patient", module("patientId", PatientDTO.class, patientRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("list"), stringList("listByName", "patientName", "default"), stringList("listByPhone", "phone", "138"))));
        modules.put("patient-follow", module("followId", PatientFollowDTO.class, patientFollowRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("listPendingFollows"), longList("listByPatientId", "patientId", 1L), longList("listByDoctorId", "doctorId", 1L))));
        modules.put("supplier", module("supplierId", SupplierDTO.class, supplierRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("list"), stringList("listByType", "supplierType", "0"))));
        modules.put("outpatient-prescription-item", module("itemId", OutpatientPrescriptionItemDTO.class, outpatientPrescriptionItemRpcService, "getById", "create", "update", "delete",
                List.of(noArgList("list"), longList("listByPrescriptionId", "prescriptionId", 1L), longList("listByDrugId", "drugId", 1L))));
    }

    @GetMapping("/{module}/page")
    public ApiResponse<PageResult<Map<String, Object>>> page(@PathVariable String module,
                                                              @RequestParam Map<String, String> params) {
        ModuleMeta meta = requireModule(module);
        List<Map<String, Object>> allRows = meta.localOnly ? listLocalPrescriptionItems() : listByModule(meta, params);
        int pageNo = parseInt(params.get("pageNo"), 1);
        int pageSize = parseInt(params.get("pageSize"), 10);
        int fromIndex = Math.max((pageNo - 1) * pageSize, 0);
        if (fromIndex > allRows.size()) {
            fromIndex = allRows.size();
        }
        int toIndex = Math.min(fromIndex + pageSize, allRows.size());
        List<Map<String, Object>> pageRows = allRows.subList(fromIndex, toIndex);
        return ApiResponse.success(new PageResult<>(pageRows, (long) allRows.size()));
    }

    @GetMapping("/{module}/get")
    public ApiResponse<Map<String, Object>> get(@PathVariable String module, @RequestParam("id") Long id) {
        ModuleMeta meta = requireModule(module);
        if (meta.localOnly) {
            OutpatientPrescriptionItemDTO item = outpatientPrescriptionItems.get(id);
            return ApiResponse.success(item == null ? null : dtoToMap(item));
        }
        if (meta.getMethod == null) {
            return ApiResponse.success(null);
        }
        Object dto = invoke(meta.service, meta.getMethod, id);
        return ApiResponse.success(dto == null ? null : dtoToMap(dto));
    }

    @PostMapping("/{module}/create")
    public ApiResponse<Boolean> create(@PathVariable String module, @RequestBody Map<String, Object> body) {
        ModuleMeta meta = requireModule(module);
        if (meta.localOnly) {
            OutpatientPrescriptionItemDTO item = convertBody(body, OutpatientPrescriptionItemDTO.class, "itemId");
            if (item.getItemId() == null) {
                item.setItemId(outpatientPrescriptionItemIdSeq.incrementAndGet());
            }
            outpatientPrescriptionItems.put(item.getItemId(), item);
            return ApiResponse.success(Boolean.TRUE);
        }
        if (meta.createMethod == null) {
            return ApiResponse.success(Boolean.TRUE);
        }
        Object dto = convertBody(body, meta.dtoClass, meta.idField);
        return ApiResponse.success(asBoolean(invoke(meta.service, meta.createMethod, dto)));
    }

    @PutMapping("/{module}/update")
    public ApiResponse<Boolean> update(@PathVariable String module, @RequestBody Map<String, Object> body) {
        ModuleMeta meta = requireModule(module);
        if (meta.localOnly) {
            OutpatientPrescriptionItemDTO item = convertBody(body, OutpatientPrescriptionItemDTO.class, "itemId");
            if (item.getItemId() == null) {
                return ApiResponse.success(Boolean.FALSE);
            }
            outpatientPrescriptionItems.put(item.getItemId(), item);
            return ApiResponse.success(Boolean.TRUE);
        }
        if (meta.updateMethod == null) {
            return ApiResponse.success(Boolean.TRUE);
        }
        Object dto = convertBody(body, meta.dtoClass, meta.idField);
        return ApiResponse.success(asBoolean(invoke(meta.service, meta.updateMethod, dto)));
    }

    @DeleteMapping("/{module}/delete")
    public ApiResponse<Boolean> delete(@PathVariable String module, @RequestParam("id") Long id) {
        ModuleMeta meta = requireModule(module);
        if (meta.localOnly) {
            outpatientPrescriptionItems.remove(id);
            return ApiResponse.success(Boolean.TRUE);
        }
        if (meta.deleteMethod == null) {
            return ApiResponse.success(Boolean.TRUE);
        }
        return ApiResponse.success(asBoolean(invoke(meta.service, meta.deleteMethod, id)));
    }

    @DeleteMapping("/{module}/delete-list")
    public ApiResponse<Boolean> deleteList(@PathVariable String module, @RequestParam("ids") String ids) {
        boolean allSuccess = true;
        for (Long id : parseIds(ids)) {
            Boolean success = delete(module, id).getData();
            allSuccess = Boolean.TRUE.equals(success) && allSuccess;
        }
        return ApiResponse.success(allSuccess);
    }

    @GetMapping("/{module}/export-excel")
    public ResponseEntity<ByteArrayResource> exportExcel(@PathVariable String module,
                                                         @RequestParam Map<String, String> params) {
        ModuleMeta meta = requireModule(module);
        List<Map<String, Object>> rows = meta.localOnly ? listLocalPrescriptionItems() : listByModule(meta, params);
        StringBuilder csv = new StringBuilder();
        List<String> headers = resolveHeaders(rows);
        csv.append(String.join(",", headers)).append('\n');
        for (Map<String, Object> row : rows) {
            for (int i = 0; i < headers.size(); i++) {
                csv.append(csvCell(row.get(headers.get(i))));
                if (i < headers.size() - 1) {
                    csv.append(',');
                }
            }
            csv.append('\n');
        }
        byte[] bytes = csv.toString().getBytes(StandardCharsets.UTF_8);
        ByteArrayResource resource = new ByteArrayResource(bytes);
        HttpHeaders headersResp = new HttpHeaders();
        headersResp.setContentType(MediaType.parseMediaType("application/vnd.ms-excel"));
        headersResp.setContentDisposition(ContentDisposition.attachment().filename(module + ".csv").build());
        return ResponseEntity.ok().headers(headersResp).body(resource);
    }

    private List<Map<String, Object>> listByModule(ModuleMeta meta, Map<String, String> params) {
        List<?> fallback = Collections.emptyList();
        for (ListSpec spec : meta.listSpecs) {
            try {
                Object[] args = spec.argsBuilder.apply(params);
                Object result = invoke(meta.service, spec.method, args);
                if (result instanceof List<?> list) {
                    if (!list.isEmpty()) {
                        return toMapList(list);
                    }
                    fallback = list;
                }
            } catch (Exception ignored) {
            }
        }
        return toMapList(fallback);
    }

    private List<Map<String, Object>> listLocalPrescriptionItems() {
        return outpatientPrescriptionItems.values().stream().map(this::dtoToMap).toList();
    }

    private List<Map<String, Object>> toMapList(List<?> list) {
        List<Map<String, Object>> rows = new ArrayList<>(list.size());
        for (Object item : list) {
            rows.add(dtoToMap(item));
        }
        return rows;
    }

    private Map<String, Object> dtoToMap(Object dto) {
        Map<String, Object> map = objectMapper.convertValue(dto, new TypeReference<LinkedHashMap<String, Object>>() {
        });
        Object creator = map.get("creator");
        Object updater = map.get("updater");
        if (!map.containsKey("createBy") && creator != null) {
            map.put("createBy", creator);
        }
        if (!map.containsKey("updateBy") && updater != null) {
            map.put("updateBy", updater);
        }
        return map;
    }

    private <T> T convertBody(Map<String, Object> body, Class<T> dtoClass, String idField) {
        Map<String, Object> copy = new LinkedHashMap<>(body);
        if (copy.containsKey("createBy") && !copy.containsKey("creator")) {
            copy.put("creator", copy.get("createBy"));
        }
        if (copy.containsKey("updateBy") && !copy.containsKey("updater")) {
            copy.put("updater", copy.get("updateBy"));
        }
        if (copy.containsKey("id") && !copy.containsKey(idField)) {
            copy.put(idField, copy.get("id"));
        }
        normalizeTemporalFields(copy, dtoClass);
        T dto = objectMapper.convertValue(copy, dtoClass);
        syncTemporalFields(dto, copy);
        return dto;
    }

    private void normalizeTemporalFields(Map<String, Object> body, Class<?> dtoClass) {
        for (Field field : dtoClass.getDeclaredFields()) {
            Object raw = body.get(field.getName());
            if (raw == null) {
                continue;
            }
            if (field.getType().equals(LocalDateTime.class)) {
                LocalDateTime value = parseLocalDateTime(raw);
                if (value != null) {
                    body.put(field.getName(), value);
                }
            } else if (field.getType().equals(LocalDate.class)) {
                LocalDate value = parseLocalDate(raw);
                if (value != null) {
                    body.put(field.getName(), value);
                }
            }
        }
    }

    private void syncTemporalFields(Object dto, Map<String, Object> body) {
        for (Field field : dto.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            Object raw = body.get(field.getName());
            if (raw == null) {
                continue;
            }
            try {
                if (field.getType().equals(LocalDateTime.class)) {
                    LocalDateTime value = parseLocalDateTime(raw);
                    if (value != null) {
                        field.set(dto, value);
                    }
                } else if (field.getType().equals(LocalDate.class)) {
                    LocalDate value = parseLocalDate(raw);
                    if (value != null) {
                        field.set(dto, value);
                    }
                }
            } catch (Exception ignored) {
            }
        }
    }

    private LocalDateTime parseLocalDateTime(Object raw) {
        if (raw == null) {
            return null;
        }
        if (raw instanceof LocalDateTime localDateTime) {
            return localDateTime;
        }
        if (raw instanceof Number number) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(number.longValue()), ZoneId.systemDefault());
        }
        String text = Objects.toString(raw, "").trim();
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
        LocalDate date = parseLocalDate(text);
        return date == null ? null : date.atStartOfDay();
    }

    private LocalDate parseLocalDate(Object raw) {
        if (raw == null) {
            return null;
        }
        if (raw instanceof LocalDate localDate) {
            return localDate;
        }
        if (raw instanceof Number number) {
            return Instant.ofEpochMilli(number.longValue()).atZone(ZoneId.systemDefault()).toLocalDate();
        }
        String text = Objects.toString(raw, "").trim();
        if (text.isEmpty()) {
            return null;
        }
        if (text.matches("^\\d+$")) {
            return Instant.ofEpochMilli(Long.parseLong(text)).atZone(ZoneId.systemDefault()).toLocalDate();
        }
        try {
            return LocalDate.parse(text, DateTimeFormatter.ISO_DATE);
        } catch (Exception ignored) {
        }
        try {
            return LocalDate.parse(text, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (Exception ignored) {
        }
        return null;
    }

    private ModuleMeta module(String idField, Class<?> dtoClass, Object service, String getMethod,
                              String createMethod, String updateMethod, String deleteMethod, List<ListSpecDef> defs) {
        Method get = method(service, getMethod, Long.class, true);
        Method create = method(service, createMethod, dtoClass, true);
        Method update = method(service, updateMethod, dtoClass, false);
        Method delete = method(service, deleteMethod, Long.class, false);
        List<ListSpec> specs = new ArrayList<>();
        for (ListSpecDef def : defs) {
            Method m = method(service, def.name, def.paramTypes, false);
            if (m != null) {
                specs.add(new ListSpec(m, def.argsBuilder));
            }
        }
        return new ModuleMeta(idField, dtoClass, service, get, create, update, delete, specs, false);
    }

    private ModuleMeta localModule(String idField, Class<?> dtoClass) {
        return new ModuleMeta(idField, dtoClass, null, null, null, null, null, Collections.emptyList(), true);
    }

    private Method method(Object service, String methodName, Class<?> paramType, boolean required) {
        if (methodName == null || methodName.isBlank()) {
            return null;
        }
        return method(service, methodName, new Class<?>[]{paramType}, required);
    }

    private Method method(Object service, String methodName, Class<?>[] paramTypes, boolean required) {
        if (methodName == null || methodName.isBlank()) {
            return null;
        }
        try {
            return service.getClass().getMethod(methodName, paramTypes);
        } catch (NoSuchMethodException e) {
            if (required) {
                throw new IllegalStateException("Missing required method: " + methodName + " on " + service.getClass().getName(), e);
            }
            return null;
        }
    }

    private Object invoke(Object service, Method method, Object... args) {
        try {
            return method.invoke(service, args);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new IllegalStateException("Invoke failed: " + method.getName(), e);
        }
    }

    private ModuleMeta requireModule(String module) {
        ModuleMeta meta = modules.get(module);
        if (meta == null) {
            throw new IllegalArgumentException("Unsupported hospital module: " + module);
        }
        return meta;
    }

    private boolean asBoolean(Object value) {
        if (value == null) {
            return false;
        }
        if (value instanceof Boolean bool) {
            return bool;
        }
        String text = Objects.toString(value, "").toLowerCase(Locale.ROOT);
        return text.contains("true") || text.contains("success") || text.contains("成功");
    }

    private int parseInt(String raw, int defaultValue) {
        try {
            if (raw == null || raw.isBlank()) {
                return defaultValue;
            }
            return Integer.parseInt(raw);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private Long parseLong(String raw, long defaultValue) {
        try {
            if (raw == null || raw.isBlank()) {
                return defaultValue;
            }
            return Long.parseLong(raw);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private List<Long> parseIds(String raw) {
        if (raw == null || raw.isBlank()) {
            return Collections.emptyList();
        }
        String[] parts = raw.split(",");
        List<Long> ids = new ArrayList<>(parts.length);
        for (String part : parts) {
            if (part == null || part.isBlank()) {
                continue;
            }
            try {
                ids.add(Long.parseLong(part.trim()));
            } catch (Exception ignored) {
            }
        }
        return ids;
    }

    private List<String> resolveHeaders(List<Map<String, Object>> rows) {
        if (rows.isEmpty()) {
            return List.of("id");
        }
        return new ArrayList<>(rows.get(0).keySet());
    }

    private String csvCell(Object value) {
        if (value == null) {
            return "";
        }
        String text = Objects.toString(value, "");
        return "\"" + text.replace("\"", "\"\"") + "\"";
    }

    private static ListSpecDef noArgList(String methodName) {
        return new ListSpecDef(methodName, new Class<?>[]{}, params -> new Object[]{});
    }

    private static ListSpecDef longList(String methodName, String key, long defaultValue) {
        return new ListSpecDef(methodName, new Class<?>[]{Long.class}, params -> {
            String value = params.get(key);
            if (value == null || value.isBlank()) {
                value = params.get("id");
            }
            long parsed = defaultValue;
            try {
                if (value != null && !value.isBlank()) {
                    parsed = Long.parseLong(value);
                }
            } catch (Exception ignored) {
            }
            return new Object[]{parsed};
        });
    }

    private static ListSpecDef stringList(String methodName, String key, String defaultValue) {
        return new ListSpecDef(methodName, new Class<?>[]{String.class}, params -> {
            String value = params.get(key);
            if (value == null || value.isBlank()) {
                value = defaultValue;
            }
            return new Object[]{value};
        });
    }

    private static ListSpecDef twoStringList(String methodName, String startKey, String endKey, String defaultStart, String defaultEnd) {
        return new ListSpecDef(methodName, new Class<?>[]{String.class, String.class}, params -> {
            String start = params.get(startKey);
            String end = params.get(endKey);
            if (start == null || start.isBlank()) {
                start = defaultStart;
            }
            if (end == null || end.isBlank()) {
                end = defaultEnd;
            }
            return new Object[]{start, end};
        });
    }

    private static ListSpecDef localDateList(String methodName, String key, LocalDate defaultValue) {
        return new ListSpecDef(methodName, new Class<?>[]{LocalDate.class}, params -> {
            String value = params.get(key);
            LocalDate date = defaultValue;
            if (value != null && !value.isBlank()) {
                try {
                    date = LocalDate.parse(value, DateTimeFormatter.ISO_DATE);
                } catch (Exception ignored) {
                }
            }
            return new Object[]{date};
        });
    }

    private record ModuleMeta(String idField, Class<?> dtoClass, Object service, Method getMethod, Method createMethod,
                              Method updateMethod, Method deleteMethod, List<ListSpec> listSpecs, boolean localOnly) {
    }

    private record ListSpec(Method method, Function<Map<String, String>, Object[]> argsBuilder) {
    }

    private record ListSpecDef(String name, Class<?>[] paramTypes, Function<Map<String, String>, Object[]> argsBuilder) {
    }
}
