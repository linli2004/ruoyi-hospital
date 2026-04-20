-- hospital 模块菜单与权限初始化脚本（MySQL）
-- 使用方式：
-- 1. 在目标库执行本脚本
-- 2. 给相应角色分配新生成的 hospital 菜单
-- 3. 重新登录后台，刷新动态路由与按钮权限

SET @root_id := (
  SELECT id FROM system_menu WHERE parent_id = 0 AND path = '/hospital' LIMIT 1
);
SET @next_id := (SELECT IFNULL(MAX(id), 0) + 1 FROM system_menu);

INSERT INTO system_menu (
  id, name, permission, type, sort, parent_id, path, icon, component, component_name,
  status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
)
SELECT
  @next_id, '医院管理', '', 1, 90, 0, '/hospital', 'fa-solid:hospital', '', '',
  0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM dual
WHERE @root_id IS NULL;

SET @root_id := (
  SELECT id FROM system_menu WHERE parent_id = 0 AND path = '/hospital' LIMIT 1
);
SET @next_id := (SELECT IFNULL(MAX(id), 0) + 1 FROM system_menu);

-- 药品信息
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/drug/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT @next_id, '药品信息', 'hospital:drug:query', 2, 1, @root_id, 'drug', 'ep:medicine-box', 'hospital/drug/index', 'Drug', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM dual WHERE @menu_id IS NULL;
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/drug/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
FROM (
  SELECT @menu_id + 1 AS id, '药品查询' AS name, 'hospital:drug:query' AS permission, 3 AS type, 1 AS sort, @menu_id AS parent_id, '' AS path, '' AS icon, '' AS component, '' AS component_name, 0 AS status, b'1' AS visible, b'1' AS keep_alive, b'1' AS always_show, 'system' AS creator, NOW() AS create_time, 'system' AS updater, NOW() AS update_time, b'0' AS deleted
  UNION ALL SELECT @menu_id + 2, '药品新增', 'hospital:drug:create', 3, 2, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 3, '药品修改', 'hospital:drug:update', 3, 3, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 4, '药品删除', 'hospital:drug:delete', 3, 4, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 5, '药品导出', 'hospital:drug:export', 3, 5, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
) AS tmp
WHERE NOT EXISTS (
  SELECT 1 FROM system_menu sm
  WHERE sm.parent_id = tmp.parent_id AND sm.permission = tmp.permission AND sm.type = tmp.type
);

-- 药品入库
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/druginbound/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT @next_id + 10, '药品入库', 'hospital:drug-inbound:query', 2, 2, @root_id, 'drug-inbound', 'ep:download', 'hospital/druginbound/index', 'DrugInbound', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM dual WHERE @menu_id IS NULL;
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/druginbound/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
FROM (
  SELECT @menu_id + 1 AS id, '药品入库查询' AS name, 'hospital:drug-inbound:query' AS permission, 3 AS type, 1 AS sort, @menu_id AS parent_id, '' AS path, '' AS icon, '' AS component, '' AS component_name, 0 AS status, b'1' AS visible, b'1' AS keep_alive, b'1' AS always_show, 'system' AS creator, NOW() AS create_time, 'system' AS updater, NOW() AS update_time, b'0' AS deleted
  UNION ALL SELECT @menu_id + 2, '药品入库新增', 'hospital:drug-inbound:create', 3, 2, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 3, '药品入库修改', 'hospital:drug-inbound:update', 3, 3, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 4, '药品入库删除', 'hospital:drug-inbound:delete', 3, 4, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 5, '药品入库导出', 'hospital:drug-inbound:export', 3, 5, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
) AS tmp
WHERE NOT EXISTS (
  SELECT 1 FROM system_menu sm
  WHERE sm.parent_id = tmp.parent_id AND sm.permission = tmp.permission AND sm.type = tmp.type
);

-- 药品出库
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/drugoutbound/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT @next_id + 20, '药品出库', 'hospital:drug-outbound:query', 2, 3, @root_id, 'drug-outbound', 'ep:upload', 'hospital/drugoutbound/index', 'DrugOutbound', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM dual WHERE @menu_id IS NULL;
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/drugoutbound/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
FROM (
  SELECT @menu_id + 1 AS id, '药品出库查询' AS name, 'hospital:drug-outbound:query' AS permission, 3 AS type, 1 AS sort, @menu_id AS parent_id, '' AS path, '' AS icon, '' AS component, '' AS component_name, 0 AS status, b'1' AS visible, b'1' AS keep_alive, b'1' AS always_show, 'system' AS creator, NOW() AS create_time, 'system' AS updater, NOW() AS update_time, b'0' AS deleted
  UNION ALL SELECT @menu_id + 2, '药品出库新增', 'hospital:drug-outbound:create', 3, 2, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 3, '药品出库修改', 'hospital:drug-outbound:update', 3, 3, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 4, '药品出库删除', 'hospital:drug-outbound:delete', 3, 4, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 5, '药品出库导出', 'hospital:drug-outbound:export', 3, 5, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
) AS tmp
WHERE NOT EXISTS (
  SELECT 1 FROM system_menu sm
  WHERE sm.parent_id = tmp.parent_id AND sm.permission = tmp.permission AND sm.type = tmp.type
);

-- 药品报废
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/drugscrap/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT @next_id + 30, '药品报废', 'hospital:drug-scrap:query', 2, 4, @root_id, 'drug-scrap', 'ep:delete', 'hospital/drugscrap/index', 'DrugScrap', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM dual WHERE @menu_id IS NULL;
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/drugscrap/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
FROM (
  SELECT @menu_id + 1 AS id, '药品报废查询' AS name, 'hospital:drug-scrap:query' AS permission, 3 AS type, 1 AS sort, @menu_id AS parent_id, '' AS path, '' AS icon, '' AS component, '' AS component_name, 0 AS status, b'1' AS visible, b'1' AS keep_alive, b'1' AS always_show, 'system' AS creator, NOW() AS create_time, 'system' AS updater, NOW() AS update_time, b'0' AS deleted
  UNION ALL SELECT @menu_id + 2, '药品报废新增', 'hospital:drug-scrap:create', 3, 2, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 3, '药品报废修改', 'hospital:drug-scrap:update', 3, 3, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 4, '药品报废删除', 'hospital:drug-scrap:delete', 3, 4, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 5, '药品报废导出', 'hospital:drug-scrap:export', 3, 5, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
) AS tmp
WHERE NOT EXISTS (
  SELECT 1 FROM system_menu sm
  WHERE sm.parent_id = tmp.parent_id AND sm.permission = tmp.permission AND sm.type = tmp.type
);

-- 病床管理
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/hospitalbed/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT @next_id + 40, '病床管理', 'hospital:bed:query', 2, 5, @root_id, 'bed', 'ep:grid', 'hospital/hospitalbed/index', 'HospitalBed', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM dual WHERE @menu_id IS NULL;
SET @menu_id := (SELECT id FROM system_menu WHERE parent_id = @root_id AND component = 'hospital/hospitalbed/index' LIMIT 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
FROM (
  SELECT @menu_id + 1 AS id, '病床查询' AS name, 'hospital:bed:query' AS permission, 3 AS type, 1 AS sort, @menu_id AS parent_id, '' AS path, '' AS icon, '' AS component, '' AS component_name, 0 AS status, b'1' AS visible, b'1' AS keep_alive, b'1' AS always_show, 'system' AS creator, NOW() AS create_time, 'system' AS updater, NOW() AS update_time, b'0' AS deleted
  UNION ALL SELECT @menu_id + 2, '病床新增', 'hospital:bed:create', 3, 2, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 3, '病床修改', 'hospital:bed:update', 3, 3, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 4, '病床删除', 'hospital:bed:delete', 3, 4, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @menu_id + 5, '病床导出', 'hospital:bed:export', 3, 5, @menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
) AS tmp
WHERE NOT EXISTS (
  SELECT 1 FROM system_menu sm
  WHERE sm.parent_id = tmp.parent_id AND sm.permission = tmp.permission AND sm.type = tmp.type
);

-- 其余 hospital 菜单
-- 为避免影响其它模块，以下仅插入缺失的二级菜单与按钮权限

INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT t.id, t.name, t.permission, t.type, t.sort, t.parent_id, t.path, t.icon, t.component, t.component_name, t.status, t.visible, t.keep_alive, t.always_show, t.creator, t.create_time, t.updater, t.update_time, t.deleted
FROM (
  SELECT @next_id + 50 AS id, '住院医嘱' AS name, 'hospital:inpatient-advice:query' AS permission, 2 AS type, 6 AS sort, @root_id AS parent_id, 'inpatient-advice' AS path, 'ep:document' AS icon, 'hospital/inpatientadvice/index' AS component, 'InpatientAdvice' AS component_name, 0 AS status, b'1' AS visible, b'1' AS keep_alive, b'1' AS always_show, 'system' AS creator, NOW() AS create_time, 'system' AS updater, NOW() AS update_time, b'0' AS deleted
  UNION ALL SELECT @next_id + 60, '病程记录', 'hospital:inpatient-course-record:query', 2, 7, @root_id, 'inpatient-course-record', 'ep:notebook', 'hospital/inpatientcourserecord/index', 'InpatientCourseRecord', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 70, '住院发药', 'hospital:inpatient-drug-delivery:query', 2, 8, @root_id, 'inpatient-drug-delivery', 'ep:van', 'hospital/inpatientdrugdelivery/index', 'InpatientDrugDelivery', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 80, '护理记录', 'hospital:inpatient-nursing-record:query', 2, 9, @root_id, 'inpatient-nursing-record', 'ep:first-aid-kit', 'hospital/inpatientnursingrecord/index', 'InpatientNursingRecord', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 90, '住院登记', 'hospital:inpatient-registration:query', 2, 10, @root_id, 'inpatient-registration', 'ep:office-building', 'hospital/inpatientregistration/index', 'InpatientRegistration', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 100, '住院结算', 'hospital:inpatient-settlement:query', 2, 11, @root_id, 'inpatient-settlement', 'ep:wallet', 'hospital/inpatientsettlement/index', 'InpatientSettlement', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 110, '检验申请', 'hospital:inspection-apply:query', 2, 12, @root_id, 'inspection-apply', 'ep:tickets', 'hospital/inspectionapply/index', 'InspectionApply', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 120, '检验项目', 'hospital:inspection-item:query', 2, 13, @root_id, 'inspection-item', 'ep:list', 'hospital/inspectionitem/index', 'InspectionItem', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 130, '检验报告', 'hospital:inspection-report:query', 2, 14, @root_id, 'inspection-report', 'ep:data-analysis', 'hospital/inspectionreport/index', 'InspectionReport', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 140, '门诊收费', 'hospital:outpatient-charge:query', 2, 15, @root_id, 'outpatient-charge', 'ep:money', 'hospital/outpatientcharge/index', 'OutpatientCharge', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 150, '门诊病历', 'hospital:outpatient-medical-record:query', 2, 16, @root_id, 'outpatient-medical-record', 'ep:reading', 'hospital/outpatientmedicalrecord/index', 'OutpatientMedicalRecord', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 160, '门诊处方', 'hospital:outpatient-prescription:query', 2, 17, @root_id, 'outpatient-prescription', 'ep:edit-pen', 'hospital/outpatientprescription/index', 'OutpatientPrescription', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 170, '处方明细', 'hospital:outpatient-prescription-item:query', 2, 18, @root_id, 'outpatient-prescription-item', 'ep:collection-tag', 'hospital/outpatientprescriptionitem/index', 'OutpatientPrescriptionItem', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 180, '门诊挂号', 'hospital:outpatient-registration:query', 2, 19, @root_id, 'outpatient-registration', 'ep:user-filled', 'hospital/outpatientregistration/index', 'OutpatientRegistration', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 190, '患者信息', 'hospital:patient:query', 2, 20, @root_id, 'patient', 'ep:user', 'hospital/patient/index', 'Patient', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 200, '患者随访', 'hospital:patient-follow:query', 2, 21, @root_id, 'patient-follow', 'ep:phone', 'hospital/patientfollow/index', 'PatientFollow', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
  UNION ALL SELECT @next_id + 210, '供应商管理', 'hospital:supplier:query', 2, 22, @root_id, 'supplier', 'ep:connection', 'hospital/supplier/index', 'Supplier', 0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
) AS t
WHERE NOT EXISTS (
  SELECT 1 FROM system_menu sm WHERE sm.parent_id = @root_id AND sm.component = t.component
);

-- 批量补齐剩余菜单的按钮权限
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
SELECT
  (SELECT IFNULL(MAX(id), 0) FROM system_menu) + ROW_NUMBER() OVER () AS id,
  x.name, x.permission, 3, x.sort, x.parent_id, '', '', '', '',
  0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM (
  SELECT '住院医嘱查询' AS name, 'hospital:inpatient-advice:query' AS permission, 1 AS sort, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientadvice/index' LIMIT 1) AS parent_id
  UNION ALL SELECT '住院医嘱新增', 'hospital:inpatient-advice:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientadvice/index' LIMIT 1)
  UNION ALL SELECT '住院医嘱修改', 'hospital:inpatient-advice:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientadvice/index' LIMIT 1)
  UNION ALL SELECT '住院医嘱删除', 'hospital:inpatient-advice:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientadvice/index' LIMIT 1)
  UNION ALL SELECT '住院医嘱导出', 'hospital:inpatient-advice:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientadvice/index' LIMIT 1)
  UNION ALL SELECT '病程记录查询', 'hospital:inpatient-course-record:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientcourserecord/index' LIMIT 1)
  UNION ALL SELECT '病程记录新增', 'hospital:inpatient-course-record:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientcourserecord/index' LIMIT 1)
  UNION ALL SELECT '病程记录修改', 'hospital:inpatient-course-record:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientcourserecord/index' LIMIT 1)
  UNION ALL SELECT '病程记录删除', 'hospital:inpatient-course-record:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientcourserecord/index' LIMIT 1)
  UNION ALL SELECT '病程记录导出', 'hospital:inpatient-course-record:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientcourserecord/index' LIMIT 1)
  UNION ALL SELECT '住院发药查询', 'hospital:inpatient-drug-delivery:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientdrugdelivery/index' LIMIT 1)
  UNION ALL SELECT '住院发药新增', 'hospital:inpatient-drug-delivery:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientdrugdelivery/index' LIMIT 1)
  UNION ALL SELECT '住院发药修改', 'hospital:inpatient-drug-delivery:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientdrugdelivery/index' LIMIT 1)
  UNION ALL SELECT '住院发药删除', 'hospital:inpatient-drug-delivery:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientdrugdelivery/index' LIMIT 1)
  UNION ALL SELECT '住院发药导出', 'hospital:inpatient-drug-delivery:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientdrugdelivery/index' LIMIT 1)
  UNION ALL SELECT '护理记录查询', 'hospital:inpatient-nursing-record:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientnursingrecord/index' LIMIT 1)
  UNION ALL SELECT '护理记录新增', 'hospital:inpatient-nursing-record:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientnursingrecord/index' LIMIT 1)
  UNION ALL SELECT '护理记录修改', 'hospital:inpatient-nursing-record:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientnursingrecord/index' LIMIT 1)
  UNION ALL SELECT '护理记录删除', 'hospital:inpatient-nursing-record:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientnursingrecord/index' LIMIT 1)
  UNION ALL SELECT '护理记录导出', 'hospital:inpatient-nursing-record:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientnursingrecord/index' LIMIT 1)
  UNION ALL SELECT '住院登记查询', 'hospital:inpatient-registration:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '住院登记新增', 'hospital:inpatient-registration:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '住院登记修改', 'hospital:inpatient-registration:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '住院登记删除', 'hospital:inpatient-registration:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '住院登记导出', 'hospital:inpatient-registration:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '住院结算查询', 'hospital:inpatient-settlement:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientsettlement/index' LIMIT 1)
  UNION ALL SELECT '住院结算新增', 'hospital:inpatient-settlement:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientsettlement/index' LIMIT 1)
  UNION ALL SELECT '住院结算修改', 'hospital:inpatient-settlement:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientsettlement/index' LIMIT 1)
  UNION ALL SELECT '住院结算删除', 'hospital:inpatient-settlement:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientsettlement/index' LIMIT 1)
  UNION ALL SELECT '住院结算导出', 'hospital:inpatient-settlement:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inpatientsettlement/index' LIMIT 1)
  UNION ALL SELECT '检验申请查询', 'hospital:inspection-apply:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionapply/index' LIMIT 1)
  UNION ALL SELECT '检验申请新增', 'hospital:inspection-apply:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionapply/index' LIMIT 1)
  UNION ALL SELECT '检验申请修改', 'hospital:inspection-apply:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionapply/index' LIMIT 1)
  UNION ALL SELECT '检验申请删除', 'hospital:inspection-apply:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionapply/index' LIMIT 1)
  UNION ALL SELECT '检验申请导出', 'hospital:inspection-apply:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionapply/index' LIMIT 1)
  UNION ALL SELECT '检验项目查询', 'hospital:inspection-item:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionitem/index' LIMIT 1)
  UNION ALL SELECT '检验项目新增', 'hospital:inspection-item:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionitem/index' LIMIT 1)
  UNION ALL SELECT '检验项目修改', 'hospital:inspection-item:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionitem/index' LIMIT 1)
  UNION ALL SELECT '检验项目删除', 'hospital:inspection-item:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionitem/index' LIMIT 1)
  UNION ALL SELECT '检验项目导出', 'hospital:inspection-item:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionitem/index' LIMIT 1)
  UNION ALL SELECT '检验报告查询', 'hospital:inspection-report:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionreport/index' LIMIT 1)
  UNION ALL SELECT '检验报告新增', 'hospital:inspection-report:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionreport/index' LIMIT 1)
  UNION ALL SELECT '检验报告修改', 'hospital:inspection-report:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionreport/index' LIMIT 1)
  UNION ALL SELECT '检验报告删除', 'hospital:inspection-report:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionreport/index' LIMIT 1)
  UNION ALL SELECT '检验报告导出', 'hospital:inspection-report:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/inspectionreport/index' LIMIT 1)
  UNION ALL SELECT '门诊收费查询', 'hospital:outpatient-charge:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientcharge/index' LIMIT 1)
  UNION ALL SELECT '门诊收费新增', 'hospital:outpatient-charge:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientcharge/index' LIMIT 1)
  UNION ALL SELECT '门诊收费修改', 'hospital:outpatient-charge:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientcharge/index' LIMIT 1)
  UNION ALL SELECT '门诊收费删除', 'hospital:outpatient-charge:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientcharge/index' LIMIT 1)
  UNION ALL SELECT '门诊收费导出', 'hospital:outpatient-charge:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientcharge/index' LIMIT 1)
  UNION ALL SELECT '门诊病历查询', 'hospital:outpatient-medical-record:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientmedicalrecord/index' LIMIT 1)
  UNION ALL SELECT '门诊病历新增', 'hospital:outpatient-medical-record:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientmedicalrecord/index' LIMIT 1)
  UNION ALL SELECT '门诊病历修改', 'hospital:outpatient-medical-record:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientmedicalrecord/index' LIMIT 1)
  UNION ALL SELECT '门诊病历删除', 'hospital:outpatient-medical-record:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientmedicalrecord/index' LIMIT 1)
  UNION ALL SELECT '门诊病历导出', 'hospital:outpatient-medical-record:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientmedicalrecord/index' LIMIT 1)
  UNION ALL SELECT '门诊处方查询', 'hospital:outpatient-prescription:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescription/index' LIMIT 1)
  UNION ALL SELECT '门诊处方新增', 'hospital:outpatient-prescription:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescription/index' LIMIT 1)
  UNION ALL SELECT '门诊处方修改', 'hospital:outpatient-prescription:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescription/index' LIMIT 1)
  UNION ALL SELECT '门诊处方删除', 'hospital:outpatient-prescription:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescription/index' LIMIT 1)
  UNION ALL SELECT '门诊处方导出', 'hospital:outpatient-prescription:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescription/index' LIMIT 1)
  UNION ALL SELECT '处方明细查询', 'hospital:outpatient-prescription-item:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescriptionitem/index' LIMIT 1)
  UNION ALL SELECT '处方明细新增', 'hospital:outpatient-prescription-item:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescriptionitem/index' LIMIT 1)
  UNION ALL SELECT '处方明细修改', 'hospital:outpatient-prescription-item:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescriptionitem/index' LIMIT 1)
  UNION ALL SELECT '处方明细删除', 'hospital:outpatient-prescription-item:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescriptionitem/index' LIMIT 1)
  UNION ALL SELECT '处方明细导出', 'hospital:outpatient-prescription-item:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientprescriptionitem/index' LIMIT 1)
  UNION ALL SELECT '门诊挂号查询', 'hospital:outpatient-registration:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '门诊挂号新增', 'hospital:outpatient-registration:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '门诊挂号修改', 'hospital:outpatient-registration:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '门诊挂号删除', 'hospital:outpatient-registration:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '门诊挂号导出', 'hospital:outpatient-registration:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/outpatientregistration/index' LIMIT 1)
  UNION ALL SELECT '患者信息查询', 'hospital:patient:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/patient/index' LIMIT 1)
  UNION ALL SELECT '患者信息新增', 'hospital:patient:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/patient/index' LIMIT 1)
  UNION ALL SELECT '患者信息修改', 'hospital:patient:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/patient/index' LIMIT 1)
  UNION ALL SELECT '患者信息删除', 'hospital:patient:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/patient/index' LIMIT 1)
  UNION ALL SELECT '患者信息导出', 'hospital:patient:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/patient/index' LIMIT 1)
  UNION ALL SELECT '患者随访查询', 'hospital:patient-follow:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/patientfollow/index' LIMIT 1)
  UNION ALL SELECT '患者随访新增', 'hospital:patient-follow:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/patientfollow/index' LIMIT 1)
  UNION ALL SELECT '患者随访修改', 'hospital:patient-follow:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/patientfollow/index' LIMIT 1)
  UNION ALL SELECT '患者随访删除', 'hospital:patient-follow:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/patientfollow/index' LIMIT 1)
  UNION ALL SELECT '患者随访导出', 'hospital:patient-follow:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/patientfollow/index' LIMIT 1)
  UNION ALL SELECT '供应商查询', 'hospital:supplier:query', 1, (SELECT id FROM system_menu WHERE component = 'hospital/supplier/index' LIMIT 1)
  UNION ALL SELECT '供应商新增', 'hospital:supplier:create', 2, (SELECT id FROM system_menu WHERE component = 'hospital/supplier/index' LIMIT 1)
  UNION ALL SELECT '供应商修改', 'hospital:supplier:update', 3, (SELECT id FROM system_menu WHERE component = 'hospital/supplier/index' LIMIT 1)
  UNION ALL SELECT '供应商删除', 'hospital:supplier:delete', 4, (SELECT id FROM system_menu WHERE component = 'hospital/supplier/index' LIMIT 1)
  UNION ALL SELECT '供应商导出', 'hospital:supplier:export', 5, (SELECT id FROM system_menu WHERE component = 'hospital/supplier/index' LIMIT 1)
) AS x
WHERE x.parent_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM system_menu sm
    WHERE sm.parent_id = x.parent_id AND sm.permission = x.permission AND sm.type = 3
  );
