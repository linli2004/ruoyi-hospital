-- hospital 模块菜单与权限初始化脚本（MySQL）
-- 说明：
-- 1. 幂等执行，可重复运行；
-- 2. 已存在的医院页面会按 component 迁移到新的业务分类下；
-- 3. 已有医院权限的角色会自动补齐“医院管理”和业务分类目录权限。

SET @old_sql_safe_updates := @@SQL_SAFE_UPDATES;
SET SQL_SAFE_UPDATES = 0;

SET @root_id := (
  SELECT id
  FROM system_menu
  WHERE parent_id = 0 AND path = '/hospital' AND deleted = b'0'
  ORDER BY id
  LIMIT 1
);

INSERT INTO system_menu (
  name, permission, type, sort, parent_id, path, icon, component, component_name,
  status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
)
SELECT
  '医院管理', '', 1, 90, 0, '/hospital', 'fa-solid:hospital', '', '',
  0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM dual
WHERE @root_id IS NULL;

SET @root_id := (
  SELECT id
  FROM system_menu
  WHERE parent_id = 0 AND path = '/hospital' AND deleted = b'0'
  ORDER BY id
  LIMIT 1
);

UPDATE system_menu
SET name = '医院管理',
    permission = '',
    type = 1,
    sort = 90,
    parent_id = 0,
    path = '/hospital',
    icon = 'fa-solid:hospital',
    component = '',
    component_name = '',
    status = 0,
    visible = b'1',
    keep_alive = b'1',
    always_show = b'1',
    updater = 'system',
    update_time = NOW()
WHERE id = @root_id;

DROP TEMPORARY TABLE IF EXISTS tmp_hospital_category_defs;
CREATE TEMPORARY TABLE tmp_hospital_category_defs (
  path VARCHAR(64) PRIMARY KEY,
  name VARCHAR(50) NOT NULL,
  icon VARCHAR(100) NOT NULL,
  sort INT NOT NULL
) ENGINE = MEMORY DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

INSERT INTO tmp_hospital_category_defs (path, name, icon, sort) VALUES
  ('patient-manage', '患者管理', 'ep:user', 1),
  ('outpatient', '门诊业务', 'ep:first-aid-kit', 2),
  ('inpatient', '住院业务', 'ep:office-building', 3),
  ('pharmacy-stock', '药房/库存', 'ep:medicine-box', 4),
  ('inspection', '检验业务', 'ep:data-analysis', 5),
  ('base-supply', '基础资料/供应链', 'ep:connection', 6);

INSERT INTO system_menu (
  name, permission, type, sort, parent_id, path, icon, component, component_name,
  status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
)
SELECT
  c.name, '', 1, c.sort, @root_id, c.path, c.icon, '', '',
  0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM tmp_hospital_category_defs c
WHERE NOT EXISTS (
  SELECT 1
  FROM system_menu sm
  WHERE sm.parent_id = @root_id AND sm.path = c.path AND sm.deleted = b'0'
);

UPDATE system_menu sm
JOIN tmp_hospital_category_defs c ON sm.parent_id = @root_id AND sm.path = c.path
SET sm.name = c.name,
    sm.permission = '',
    sm.type = 1,
    sm.sort = c.sort,
    sm.icon = c.icon,
    sm.component = '',
    sm.component_name = '',
    sm.status = 0,
    sm.visible = b'1',
    sm.keep_alive = b'1',
    sm.always_show = b'1',
    sm.updater = 'system',
    sm.update_time = NOW()
WHERE sm.deleted = b'0'
  AND sm.id > 0;

DROP TEMPORARY TABLE IF EXISTS tmp_hospital_menu_defs;
CREATE TEMPORARY TABLE tmp_hospital_menu_defs (
  category_path VARCHAR(64) NOT NULL,
  path VARCHAR(100) NOT NULL,
  name VARCHAR(50) NOT NULL,
  permission_prefix VARCHAR(100) NOT NULL,
  icon VARCHAR(100) NOT NULL,
  component VARCHAR(255) NOT NULL,
  component_name VARCHAR(255) NOT NULL,
  sort INT NOT NULL,
  PRIMARY KEY (component)
) ENGINE = MEMORY DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

INSERT INTO tmp_hospital_menu_defs (
  category_path, path, name, permission_prefix, icon, component, component_name, sort
) VALUES
  ('patient-manage', 'patient', '患者信息', 'hospital:patient', 'ep:user', 'hospital/patient/index', 'Patient', 1),
  ('patient-manage', 'patient-follow', '患者随访', 'hospital:patient-follow', 'ep:phone', 'hospital/patientfollow/index', 'PatientFollow', 2),

  ('outpatient', 'outpatient-registration', '门诊挂号', 'hospital:outpatient-registration', 'ep:user-filled', 'hospital/outpatientregistration/index', 'OutpatientRegistration', 1),
  ('outpatient', 'outpatient-medical-record', '门诊病历', 'hospital:outpatient-medical-record', 'ep:reading', 'hospital/outpatientmedicalrecord/index', 'OutpatientMedicalRecord', 2),
  ('outpatient', 'outpatient-prescription', '门诊处方', 'hospital:outpatient-prescription', 'ep:edit-pen', 'hospital/outpatientprescription/index', 'OutpatientPrescription', 3),
  ('outpatient', 'outpatient-prescription-item', '处方明细', 'hospital:outpatient-prescription-item', 'ep:collection-tag', 'hospital/outpatientprescriptionitem/index', 'OutpatientPrescriptionItem', 4),
  ('outpatient', 'outpatient-charge', '门诊收费', 'hospital:outpatient-charge', 'ep:money', 'hospital/outpatientcharge/index', 'OutpatientCharge', 5),

  ('inpatient', 'bed', '病床管理', 'hospital:bed', 'ep:grid', 'hospital/hospitalbed/index', 'HospitalBed', 1),
  ('inpatient', 'inpatient-registration', '住院登记', 'hospital:inpatient-registration', 'ep:office-building', 'hospital/inpatientregistration/index', 'InpatientRegistration', 2),
  ('inpatient', 'inpatient-advice', '住院医嘱', 'hospital:inpatient-advice', 'ep:document', 'hospital/inpatientadvice/index', 'InpatientAdvice', 3),
  ('inpatient', 'inpatient-course-record', '病程记录', 'hospital:inpatient-course-record', 'ep:notebook', 'hospital/inpatientcourserecord/index', 'InpatientCourseRecord', 4),
  ('inpatient', 'inpatient-nursing-record', '护理记录', 'hospital:inpatient-nursing-record', 'ep:first-aid-kit', 'hospital/inpatientnursingrecord/index', 'InpatientNursingRecord', 5),
  ('inpatient', 'inpatient-drug-delivery', '住院发药', 'hospital:inpatient-drug-delivery', 'ep:van', 'hospital/inpatientdrugdelivery/index', 'InpatientDrugDelivery', 6),
  ('inpatient', 'inpatient-settlement', '住院结算', 'hospital:inpatient-settlement', 'ep:wallet', 'hospital/inpatientsettlement/index', 'InpatientSettlement', 7),

  ('pharmacy-stock', 'drug', '药品信息', 'hospital:drug', 'ep:medicine-box', 'hospital/drug/index', 'Drug', 1),
  ('pharmacy-stock', 'drug-inbound', '药品入库', 'hospital:drug-inbound', 'ep:download', 'hospital/druginbound/index', 'DrugInbound', 2),
  ('pharmacy-stock', 'drug-outbound', '药品出库', 'hospital:drug-outbound', 'ep:upload', 'hospital/drugoutbound/index', 'DrugOutbound', 3),
  ('pharmacy-stock', 'drug-scrap', '药品报废', 'hospital:drug-scrap', 'ep:delete', 'hospital/drugscrap/index', 'DrugScrap', 4),

  ('inspection', 'inspection-item', '检验项目', 'hospital:inspection-item', 'ep:list', 'hospital/inspectionitem/index', 'InspectionItem', 1),
  ('inspection', 'inspection-apply', '检验申请', 'hospital:inspection-apply', 'ep:tickets', 'hospital/inspectionapply/index', 'InspectionApply', 2),
  ('inspection', 'inspection-report', '检验报告', 'hospital:inspection-report', 'ep:data-analysis', 'hospital/inspectionreport/index', 'InspectionReport', 3),

  ('base-supply', 'supplier', '供应商管理', 'hospital:supplier', 'ep:connection', 'hospital/supplier/index', 'Supplier', 1);

INSERT INTO system_menu (
  name, permission, type, sort, parent_id, path, icon, component, component_name,
  status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
)
SELECT
  d.name, CONCAT(d.permission_prefix, ':query'), 2, d.sort, category.id, d.path, d.icon, d.component, d.component_name,
  0, b'1', b'1', b'1', 'system', NOW(), 'system', NOW(), b'0'
FROM tmp_hospital_menu_defs d
JOIN system_menu category ON category.parent_id = @root_id
  AND category.path = d.category_path
  AND category.deleted = b'0'
WHERE NOT EXISTS (
  SELECT 1
  FROM system_menu sm
  WHERE sm.component = d.component AND sm.deleted = b'0'
);

UPDATE system_menu page
JOIN tmp_hospital_menu_defs d ON page.component = d.component
JOIN system_menu category ON category.parent_id = @root_id
  AND category.path = d.category_path
  AND category.deleted = b'0'
SET page.name = d.name,
    page.permission = CONCAT(d.permission_prefix, ':query'),
    page.type = 2,
    page.sort = d.sort,
    page.parent_id = category.id,
    page.path = d.path,
    page.icon = d.icon,
    page.component = d.component,
    page.component_name = d.component_name,
    page.status = 0,
    page.visible = b'1',
    page.keep_alive = b'1',
    page.always_show = b'1',
    page.updater = 'system',
    page.update_time = NOW()
WHERE page.deleted = b'0'
  AND page.id > 0;

DROP TEMPORARY TABLE IF EXISTS tmp_hospital_action_defs;
CREATE TEMPORARY TABLE tmp_hospital_action_defs (
  action_code VARCHAR(20) PRIMARY KEY,
  action_name VARCHAR(20) NOT NULL,
  sort INT NOT NULL
) ENGINE = MEMORY DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

INSERT INTO tmp_hospital_action_defs (action_code, action_name, sort) VALUES
  ('query', '查询', 1),
  ('create', '新增', 2),
  ('update', '修改', 3),
  ('delete', '删除', 4),
  ('export', '导出', 5);

INSERT INTO system_menu (
  name, permission, type, sort, parent_id, path, icon, component, component_name,
  status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted
)
SELECT
  CONCAT(d.name, a.action_name),
  CONCAT(d.permission_prefix, ':', a.action_code),
  3,
  a.sort,
  page.id,
  '',
  '',
  '',
  '',
  0,
  b'1',
  b'1',
  b'1',
  'system',
  NOW(),
  'system',
  NOW(),
  b'0'
FROM tmp_hospital_menu_defs d
JOIN system_menu page ON page.component = d.component AND page.deleted = b'0'
CROSS JOIN tmp_hospital_action_defs a
WHERE NOT EXISTS (
  SELECT 1
  FROM system_menu btn
  WHERE btn.parent_id = page.id
    AND btn.permission = CONCAT(d.permission_prefix, ':', a.action_code)
    AND btn.type = 3
    AND btn.deleted = b'0'
);

UPDATE system_menu btn
JOIN system_menu page ON btn.parent_id = page.id AND page.deleted = b'0'
JOIN tmp_hospital_menu_defs d ON page.component = d.component
JOIN tmp_hospital_action_defs a ON btn.permission = CONCAT(d.permission_prefix, ':', a.action_code)
SET btn.name = CONCAT(d.name, a.action_name),
    btn.type = 3,
    btn.sort = a.sort,
    btn.path = '',
    btn.icon = '',
    btn.component = '',
    btn.component_name = '',
    btn.status = 0,
    btn.visible = b'1',
    btn.keep_alive = b'1',
    btn.always_show = b'1',
    btn.updater = 'system',
    btn.update_time = NOW()
WHERE btn.deleted = b'0'
  AND btn.id > 0;

DROP TEMPORARY TABLE IF EXISTS tmp_hospital_role_candidates;
CREATE TEMPORARY TABLE tmp_hospital_role_candidates AS
SELECT DISTINCT rm.role_id, rm.tenant_id
FROM system_role_menu rm
JOIN system_menu m ON rm.menu_id = m.id
WHERE rm.deleted = b'0'
  AND (
    m.id = @root_id
    OR m.parent_id = @root_id
    OR m.permission LIKE 'hospital:%'
    OR m.component LIKE 'hospital/%'
  );

DROP TEMPORARY TABLE IF EXISTS tmp_hospital_required_parent_ids;
CREATE TEMPORARY TABLE tmp_hospital_required_parent_ids AS
SELECT @root_id AS menu_id
UNION
SELECT category.id
FROM system_menu category
JOIN tmp_hospital_category_defs c ON category.parent_id = @root_id
  AND category.path = c.path
WHERE category.deleted = b'0';

INSERT INTO system_role_menu (
  role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id
)
SELECT
  rc.role_id,
  p.menu_id,
  'system',
  NOW(),
  'system',
  NOW(),
  b'0',
  rc.tenant_id
FROM tmp_hospital_role_candidates rc
CROSS JOIN tmp_hospital_required_parent_ids p
WHERE p.menu_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1
    FROM system_role_menu rm
    WHERE rm.role_id = rc.role_id
      AND rm.menu_id = p.menu_id
      AND rm.tenant_id = rc.tenant_id
      AND rm.deleted = b'0'
  );

DROP TEMPORARY TABLE IF EXISTS tmp_hospital_required_parent_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_hospital_role_candidates;
DROP TEMPORARY TABLE IF EXISTS tmp_hospital_action_defs;
DROP TEMPORARY TABLE IF EXISTS tmp_hospital_menu_defs;
DROP TEMPORARY TABLE IF EXISTS tmp_hospital_category_defs;

SET SQL_SAFE_UPDATES = @old_sql_safe_updates;
