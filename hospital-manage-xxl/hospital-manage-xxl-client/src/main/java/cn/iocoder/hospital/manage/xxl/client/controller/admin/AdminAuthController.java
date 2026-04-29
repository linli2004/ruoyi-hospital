package cn.iocoder.hospital.manage.xxl.client.controller.admin;

import cn.iocoder.hospital.manage.xxl.client.model.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/admin-api/system/auth")
public class AdminAuthController {

    @PostMapping("/login")
    public ApiResponse<Map<String, Object>> login(@RequestBody(required = false) Map<String, Object> body) {
        String username = "admin";
        if (body != null && body.get("username") != null && !Objects.toString(body.get("username")).isBlank()) {
            username = Objects.toString(body.get("username"));
        }
        Map<String, Object> token = new LinkedHashMap<>();
        token.put("id", 1L);
        token.put("accessToken", "xxl-ui-" + UUID.randomUUID());
        token.put("refreshToken", "xxl-ui-refresh-" + UUID.randomUUID());
        token.put("userId", 1L);
        token.put("userType", 1);
        token.put("clientId", "hospital-manage-ui");
        token.put("expiresTime", LocalDateTime.now().plusDays(7).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        token.put("username", username);
        return ApiResponse.success(token);
    }

    @GetMapping("/get-permission-info")
    public ApiResponse<Map<String, Object>> getPermissionInfo() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("permissions", List.of("*:*:*"));
        data.put("roles", List.of("admin"));
        data.put("user", buildUser());
        data.put("menus", buildMenus());
        return ApiResponse.success(data);
    }

    @PostMapping("/logout")
    public ApiResponse<Boolean> logout() {
        return ApiResponse.success(Boolean.TRUE);
    }

    private Map<String, Object> buildUser() {
        Map<String, Object> user = new LinkedHashMap<>();
        user.put("id", 1L);
        user.put("username", "admin");
        user.put("nickname", "Admin");
        user.put("deptId", 1L);
        user.put("avatar", "");
        user.put("email", "admin@local");
        user.put("mobile", "13800000000");
        user.put("sex", 1);
        return user;
    }

    private List<Map<String, Object>> buildMenus() {
        List<Map<String, Object>> hospitalChildren = new ArrayList<>();
        hospitalChildren.add(menu(1101L, 1000L, "患者信息", "patient", "hospital/patient/index", "Patient", "ep:user"));
        hospitalChildren.add(menu(1102L, 1000L, "患者随访", "patientfollow", "hospital/patientfollow/index", "PatientFollow", "ep:phone"));
        hospitalChildren.add(menu(1103L, 1000L, "病床管理", "hospitalbed", "hospital/hospitalbed/index", "HospitalBed", "ep:house"));

        hospitalChildren.add(menu(1201L, 1000L, "预约挂号", "outpatientregistration", "hospital/outpatientregistration/index", "OutpatientRegistration", "ep:edit-pen"));
        hospitalChildren.add(menu(1202L, 1000L, "门诊病历", "outpatientmedicalrecord", "hospital/outpatientmedicalrecord/index", "OutpatientMedicalRecord", "ep:document"));
        hospitalChildren.add(menu(1203L, 1000L, "门诊处方", "outpatientprescription", "hospital/outpatientprescription/index", "OutpatientPrescription", "ep:tickets"));
        hospitalChildren.add(menu(1204L, 1000L, "处方明细", "outpatientprescriptionitem", "hospital/outpatientprescriptionitem/index", "OutpatientPrescriptionItem", "ep:list"));
        hospitalChildren.add(menu(1205L, 1000L, "门诊收费", "outpatientcharge", "hospital/outpatientcharge/index", "OutpatientCharge", "ep:coin"));

        hospitalChildren.add(menu(1301L, 1000L, "住院登记", "inpatientregistration", "hospital/inpatientregistration/index", "InpatientRegistration", "ep:plus"));
        hospitalChildren.add(menu(1302L, 1000L, "住院医嘱", "inpatientadvice", "hospital/inpatientadvice/index", "InpatientAdvice", "ep:chat-dot-round"));
        hospitalChildren.add(menu(1303L, 1000L, "病程记录", "inpatientcourserecord", "hospital/inpatientcourserecord/index", "InpatientCourseRecord", "ep:reading"));
        hospitalChildren.add(menu(1304L, 1000L, "住院发药", "inpatientdrugdelivery", "hospital/inpatientdrugdelivery/index", "InpatientDrugDelivery", "ep:van"));
        hospitalChildren.add(menu(1305L, 1000L, "护理记录", "inpatientnursingrecord", "hospital/inpatientnursingrecord/index", "InpatientNursingRecord", "ep:first-aid-kit"));
        hospitalChildren.add(menu(1306L, 1000L, "住院结算", "inpatientsettlement", "hospital/inpatientsettlement/index", "InpatientSettlement", "ep:money"));

        hospitalChildren.add(menu(1401L, 1000L, "药品信息", "drug", "hospital/drug/index", "Drug", "ep:medicine-box"));
        hospitalChildren.add(menu(1402L, 1000L, "药品入库", "druginbound", "hospital/druginbound/index", "DrugInbound", "ep:upload"));
        hospitalChildren.add(menu(1403L, 1000L, "药品出库", "drugoutbound", "hospital/drugoutbound/index", "DrugOutbound", "ep:download"));
        hospitalChildren.add(menu(1404L, 1000L, "药品报损", "drugscrap", "hospital/drugscrap/index", "DrugScrap", "ep:delete"));
        hospitalChildren.add(menu(1405L, 1000L, "供应商管理", "supplier", "hospital/supplier/index", "Supplier", "ep:office-building"));

        hospitalChildren.add(menu(1501L, 1000L, "检验申请", "inspectionapply", "hospital/inspectionapply/index", "InspectionApply", "ep:search"));
        hospitalChildren.add(menu(1502L, 1000L, "检验项目", "inspectionitem", "hospital/inspectionitem/index", "InspectionItem", "ep:collection-tag"));
        hospitalChildren.add(menu(1503L, 1000L, "检验报告", "inspectionreport", "hospital/inspectionreport/index", "InspectionReport", "ep:document-checked"));

        List<Map<String, Object>> rootMenus = new ArrayList<>();

        Map<String, Object> root = new LinkedHashMap<>();
        root.put("id", 1000L);
        root.put("parentId", 0L);
        root.put("name", "医院管理");
        root.put("path", "/hospital");
        root.put("component", "");
        root.put("componentName", "HospitalRoot");
        root.put("redirect", "/hospital/patient");
        root.put("icon", "ep:office-building");
        root.put("visible", true);
        root.put("keepAlive", true);
        root.put("alwaysShow", true);
        root.put("children", hospitalChildren);
        rootMenus.add(root);

        // 先接入一个非医院模块分组（无需 XXL-RPC），后续可按需继续扩展
        Map<String, Object> noticeRoot = new LinkedHashMap<>();
        noticeRoot.put("id", 2000L);
        noticeRoot.put("parentId", 0L);
        noticeRoot.put("name", "系统工具");
        noticeRoot.put("path", "/system-tools");
        noticeRoot.put("component", "");
        noticeRoot.put("componentName", "SystemToolsRoot");
        noticeRoot.put("redirect", "/my-system/notify-message");
        noticeRoot.put("icon", "ep:bell");
        noticeRoot.put("visible", true);
        noticeRoot.put("keepAlive", true);
        noticeRoot.put("alwaysShow", true);
        noticeRoot.put("children", List.of(
                menu(2001L, 2000L, "我的站内信", "/my-system/notify-message",
                        "system/notify/my/index", "MyNotifyMessage", "ep:message")
        ));
        rootMenus.add(noticeRoot);

        return rootMenus;
    }

    private Map<String, Object> menu(Long id, Long parentId, String name, String path, String component, String componentName, String icon) {
        Map<String, Object> menu = new LinkedHashMap<>();
        menu.put("id", id);
        menu.put("parentId", parentId);
        menu.put("name", name);
        menu.put("path", path);
        menu.put("component", component);
        menu.put("componentName", componentName);
        menu.put("redirect", "");
        menu.put("icon", icon);
        menu.put("visible", true);
        menu.put("keepAlive", true);
        menu.put("alwaysShow", false);
        return menu;
    }

    private Map<String, Object> groupMenu(Long id, Long parentId, String name, String path, String icon) {
        Map<String, Object> group = new LinkedHashMap<>();
        group.put("id", id);
        group.put("parentId", parentId);
        group.put("name", name);
        group.put("path", path);
        group.put("component", "");
        group.put("componentName", "Group" + id);
        group.put("redirect", "");
        group.put("icon", icon);
        group.put("visible", true);
        group.put("keepAlive", true);
        group.put("alwaysShow", true);
        return group;
    }
}
