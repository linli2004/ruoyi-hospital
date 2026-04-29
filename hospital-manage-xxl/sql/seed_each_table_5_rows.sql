USE hospital_manage;

SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE biz_patient_follow;
TRUNCATE TABLE biz_drug_scrap;
TRUNCATE TABLE biz_drug_outbound;
TRUNCATE TABLE biz_drug_inbound;
TRUNCATE TABLE biz_inspection_report;
TRUNCATE TABLE biz_inspection_item;
TRUNCATE TABLE biz_inspection_apply;
TRUNCATE TABLE biz_inpatient_settlement;
TRUNCATE TABLE biz_inpatient_nursing_record;
TRUNCATE TABLE biz_inpatient_drug_delivery;
TRUNCATE TABLE biz_inpatient_course_record;
TRUNCATE TABLE biz_inpatient_advice;
TRUNCATE TABLE biz_inpatient_registration;
TRUNCATE TABLE biz_outpatient_charge;
TRUNCATE TABLE biz_outpatient_prescription;
TRUNCATE TABLE biz_outpatient_medical_record;
TRUNCATE TABLE biz_outpatient_registration;
TRUNCATE TABLE biz_hospital_bed;
TRUNCATE TABLE biz_supplier;
TRUNCATE TABLE biz_drug;
TRUNCATE TABLE biz_patient;

SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO biz_patient (
    patient_name, gender, age, id_card, phone, address, allergy_history, past_medical_history,
    patient_type, status, remark, dept_id, tenant_id, creator, updater, deleted
) VALUES
('Patient-01', '1', 31, '110101199001010001', '13900000001', 'Test Addr 01', 'none', 'none', '0', '0', 'seed row 1', 101, 1, 'seed', 'seed', 0),
('Patient-02', '2', 29, '110101199001010002', '13900000002', 'Test Addr 02', 'penicillin', 'none', '0', '0', 'seed row 2', 101, 1, 'seed', 'seed', 0),
('Patient-03', '1', 45, '110101199001010003', '13900000003', 'Test Addr 03', 'none', 'hypertension', '1', '0', 'seed row 3', 102, 1, 'seed', 'seed', 0),
('Patient-04', '2', 52, '110101199001010004', '13900000004', 'Test Addr 04', 'none', 'diabetes', '1', '0', 'seed row 4', 102, 1, 'seed', 'seed', 0),
('Patient-05', '1', 38, '110101199001010005', '13900000005', 'Test Addr 05', 'none', 'none', '0', '0', 'seed row 5', 103, 1, 'seed', 'seed', 0);

INSERT INTO biz_drug (
    drug_name, drug_code, specification, manufacturer, unit, price, stock_quantity, min_stock,
    category, status, expiry_date, supplier_id, remark, tenant_id, creator, updater, deleted
) VALUES
('Drug-01', 'DRUG001', '500mg*12', 'Demo Pharma A', 'box', 12.50, 120, 10, 'antibiotic', '0', '2028-01-01 00:00:00', '1', 'seed row 1', 1, 'seed', 'seed', 0),
('Drug-02', 'DRUG002', '250mg*24', 'Demo Pharma B', 'box', 18.80, 80, 8, 'antiviral', '0', '2028-02-01 00:00:00', '2', 'seed row 2', 1, 'seed', 'seed', 0),
('Drug-03', 'DRUG003', '1g*6', 'Demo Pharma C', 'box', 25.00, 65, 6, 'analgesic', '0', '2028-03-01 00:00:00', '3', 'seed row 3', 1, 'seed', 'seed', 0),
('Drug-04', 'DRUG004', '10ml*10', 'Demo Pharma D', 'bottle', 32.40, 40, 5, 'injection', '0', '2028-04-01 00:00:00', '4', 'seed row 4', 1, 'seed', 'seed', 0),
('Drug-05', 'DRUG005', '100mg*30', 'Demo Pharma E', 'box', 9.90, 200, 20, 'vitamin', '0', '2028-05-01 00:00:00', '5', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_supplier (
    supplier_name, supplier_code, contact_person, contact_phone, email, address, license_no,
    licence_expiry, business_scope, supplier_type, status, remark, tenant_id, creator, updater, deleted
) VALUES
('Supplier-01', 'SUP001', 'Alice', '021-10000001', 'sup1@example.com', 'Supplier Addr 01', 'LIC001', '2030-01-01 00:00:00', 'drug wholesale', 'A', '0', 'seed row 1', 1, 'seed', 'seed', 0),
('Supplier-02', 'SUP002', 'Bob', '021-10000002', 'sup2@example.com', 'Supplier Addr 02', 'LIC002', '2030-02-01 00:00:00', 'device wholesale', 'A', '0', 'seed row 2', 1, 'seed', 'seed', 0),
('Supplier-03', 'SUP003', 'Carol', '021-10000003', 'sup3@example.com', 'Supplier Addr 03', 'LIC003', '2030-03-01 00:00:00', 'consumables', 'B', '0', 'seed row 3', 1, 'seed', 'seed', 0),
('Supplier-04', 'SUP004', 'David', '021-10000004', 'sup4@example.com', 'Supplier Addr 04', 'LIC004', '2030-04-01 00:00:00', 'reagent', 'B', '0', 'seed row 4', 1, 'seed', 'seed', 0),
('Supplier-05', 'SUP005', 'Eve', '021-10000005', 'sup5@example.com', 'Supplier Addr 05', 'LIC005', '2030-05-01 00:00:00', 'pharmacy chain', 'A', '0', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_hospital_bed (
    bed_no, ward_no, ward_name, dept_id, dept_name, bed_type, status, patient_id, doctor_id,
    occupy_time, expected_discharge_time, remark, tenant_id, creator, updater, deleted
) VALUES
('BED-001', 'W-01', 'Ward-A', 201, 'Inpatient-A', 'single', 'occupied', 1, 3001, '2026-04-20 08:00:00', '2026-04-30 10:00:00', 'seed row 1', 1, 'seed', 'seed', 0),
('BED-002', 'W-01', 'Ward-A', 201, 'Inpatient-A', 'single', 'occupied', 2, 3002, '2026-04-20 09:00:00', '2026-05-01 10:00:00', 'seed row 2', 1, 'seed', 'seed', 0),
('BED-003', 'W-02', 'Ward-B', 202, 'Inpatient-B', 'double', 'occupied', 3, 3003, '2026-04-21 08:00:00', '2026-05-02 10:00:00', 'seed row 3', 1, 'seed', 'seed', 0),
('BED-004', 'W-02', 'Ward-B', 202, 'Inpatient-B', 'double', 'occupied', 4, 3004, '2026-04-21 09:00:00', '2026-05-03 10:00:00', 'seed row 4', 1, 'seed', 'seed', 0),
('BED-005', 'W-03', 'Ward-C', 203, 'Inpatient-C', 'single', 'occupied', 5, 3005, '2026-04-22 08:00:00', '2026-05-04 10:00:00', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_outpatient_registration (
    patient_id, patient_name, registration_no, dept_id, dept_name, doctor_id, doctor_name,
    registration_type, registration_fee, registration_status, registration_time, remark,
    tenant_id, creator, updater, deleted
) VALUES
(1, 'Patient-01', 'OPR0001', 101, 'Internal', 2001, 'Dr-A', 'normal', 20.00, 'completed', '2026-04-20 09:00:00', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 'Patient-02', 'OPR0002', 101, 'Internal', 2002, 'Dr-B', 'normal', 20.00, 'completed', '2026-04-20 09:30:00', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 'Patient-03', 'OPR0003', 102, 'Surgery', 2003, 'Dr-C', 'expert', 50.00, 'completed', '2026-04-21 10:00:00', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 'Patient-04', 'OPR0004', 102, 'Surgery', 2004, 'Dr-D', 'expert', 50.00, 'completed', '2026-04-21 10:30:00', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 'Patient-05', 'OPR0005', 103, 'ENT', 2005, 'Dr-E', 'normal', 20.00, 'completed', '2026-04-22 11:00:00', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_outpatient_medical_record (
    registration_id, patient_id, doctor_id, chief_complaint, present_illness, past_history,
    physical_examination, diagnosis, treatment_plan, advice, visit_date, remark,
    tenant_id, creator, updater, deleted
) VALUES
(1, 1, 2001, 'cough', '2 days', 'none', 'stable', 'URI', 'rest', 'drink water', '2026-04-20 09:10:00', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 2002, 'fever', '1 day', 'none', 'stable', 'flu', 'medicine', 'follow-up', '2026-04-20 09:40:00', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 2003, 'pain', '3 days', 'hypertension', 'stable', 'gastritis', 'diet', 'avoid spicy', '2026-04-21 10:10:00', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 2004, 'dizziness', '5 days', 'diabetes', 'stable', 'vertigo', 'medicine', 'rest', '2026-04-21 10:40:00', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 2005, 'sore throat', '2 days', 'none', 'stable', 'pharyngitis', 'medicine', 'warm water', '2026-04-22 11:10:00', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_outpatient_prescription (
    record_id, patient_id, doctor_id, prescription_no, prescription_type, diagnosis,
    total_amount, status, prescription_date, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 1, 2001, 'OPP0001', 'western', 'URI', 36.50, 'dispensed', '2026-04-20 09:20:00', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 2002, 'OPP0002', 'western', 'flu', 48.00, 'dispensed', '2026-04-20 09:50:00', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 2003, 'OPP0003', 'western', 'gastritis', 52.20, 'dispensed', '2026-04-21 10:20:00', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 2004, 'OPP0004', 'western', 'vertigo', 41.30, 'dispensed', '2026-04-21 10:50:00', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 2005, 'OPP0005', 'western', 'pharyngitis', 28.60, 'dispensed', '2026-04-22 11:20:00', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_outpatient_charge (
    registration_id, patient_id, charge_no, charge_type, total_amount, actual_amount,
    payment_method, invoice_no, charge_status, cashier_id, charge_time, remark,
    tenant_id, creator, updater, deleted
) VALUES
(1, 1, 'OPC0001', 'cash', 56.50, 56.50, 'cash', 'INV0001', 'paid', 4001, '2026-04-20 09:25:00', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 'OPC0002', 'card', 68.00, 68.00, 'card', 'INV0002', 'paid', 4002, '2026-04-20 09:55:00', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 'OPC0003', 'cash', 102.20, 102.20, 'cash', 'INV0003', 'paid', 4003, '2026-04-21 10:25:00', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 'OPC0004', 'card', 91.30, 91.30, 'card', 'INV0004', 'paid', 4004, '2026-04-21 10:55:00', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 'OPC0005', 'cash', 48.60, 48.60, 'cash', 'INV0005', 'paid', 4005, '2026-04-22 11:25:00', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inpatient_registration (
    patient_id, registration_no, dept_id, dept_name, bed_id, bed_no, doctor_id, doctor_name,
    admission_type, admission_reason, admission_time, expected_discharge_time, status,
    deposit_amount, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 'IPR0001', 201, 'Inpatient-A', 1, 'BED-001', 3001, 'Dr-A', 'emergency', 'observation', '2026-04-20 08:00:00', '2026-04-30 10:00:00', 'admitted', '5000.00', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 'IPR0002', 201, 'Inpatient-A', 2, 'BED-002', 3002, 'Dr-B', 'normal', 'treatment', '2026-04-20 09:00:00', '2026-05-01 10:00:00', 'admitted', '5000.00', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 'IPR0003', 202, 'Inpatient-B', 3, 'BED-003', 3003, 'Dr-C', 'normal', 'surgery', '2026-04-21 08:00:00', '2026-05-02 10:00:00', 'admitted', '8000.00', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 'IPR0004', 202, 'Inpatient-B', 4, 'BED-004', 3004, 'Dr-D', 'normal', 'recovery', '2026-04-21 09:00:00', '2026-05-03 10:00:00', 'admitted', '6500.00', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 'IPR0005', 203, 'Inpatient-C', 5, 'BED-005', 3005, 'Dr-E', 'normal', 'infection', '2026-04-22 08:00:00', '2026-05-04 10:00:00', 'admitted', '7200.00', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inpatient_advice (
    registration_id, patient_id, doctor_id, advice_no, advice_type, advice_content,
    start_time, stop_time, status, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 1, 3001, 'IPA0001', 'medication', 'daily oral drug', '2026-04-20 10:00:00', '2026-04-25 10:00:00', 'active', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 3002, 'IPA0002', 'nursing', 'monitor BP', '2026-04-20 10:30:00', '2026-04-25 10:30:00', 'active', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 3003, 'IPA0003', 'surgery', 'pre-op prep', '2026-04-21 10:00:00', '2026-04-26 10:00:00', 'active', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 3004, 'IPA0004', 'therapy', 'rehab training', '2026-04-21 10:30:00', '2026-04-26 10:30:00', 'active', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 3005, 'IPA0005', 'medication', 'anti-infection', '2026-04-22 10:00:00', '2026-04-27 10:00:00', 'active', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inpatient_course_record (
    registration_id, patient_id, doctor_id, record_type, course_content, record_time,
    recorder_id, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 1, 3001, 'daily', 'stable', '2026-04-20 12:00:00', '3001', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 3002, 'daily', 'improving', '2026-04-20 12:10:00', '3002', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 3003, 'daily', 'under observation', '2026-04-21 12:00:00', '3003', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 3004, 'daily', 'stable', '2026-04-21 12:10:00', '3004', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 3005, 'daily', 'recovering', '2026-04-22 12:00:00', '3005', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inpatient_drug_delivery (
    registration_id, advice_id, patient_id, drug_id, drug_name, quantity, unit, delivery_method,
    delivery_time, nurse_id, status, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 1, 1, 1, 'Drug-01', 2, 'box', 'oral', '2026-04-20 14:00:00', 5001, 'done', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 2, 2, 'Drug-02', 1, 'box', 'oral', '2026-04-20 14:10:00', 5002, 'done', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 3, 3, 'Drug-03', 1, 'box', 'iv', '2026-04-21 14:00:00', 5003, 'done', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 4, 4, 'Drug-04', 1, 'bottle', 'iv', '2026-04-21 14:10:00', 5004, 'done', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 5, 5, 'Drug-05', 3, 'box', 'oral', '2026-04-22 14:00:00', 5005, 'done', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inpatient_nursing_record (
    registration_id, patient_id, nurse_id, record_type, nursing_content, record_time,
    vital_signs, temperature, blood_pressure, pulse, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 1, 5001, 'routine', 'routine check', '2026-04-20 16:00:00', 'normal', '36.8', '120/80', '72', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 5002, 'routine', 'routine check', '2026-04-20 16:10:00', 'normal', '37.0', '118/78', '74', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 5003, 'routine', 'routine check', '2026-04-21 16:00:00', 'normal', '36.9', '122/82', '70', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 5004, 'routine', 'routine check', '2026-04-21 16:10:00', 'normal', '37.1', '124/84', '76', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 5005, 'routine', 'routine check', '2026-04-22 16:00:00', 'normal', '36.7', '116/76', '71', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inpatient_settlement (
    registration_id, patient_id, settlement_no, total_cost, medical_insurance_pay, personal_pay,
    deposit, refund_amount, payment_method, settlement_status, settlement_time, cashier_id,
    remark, tenant_id, creator, updater, deleted
) VALUES
(1, 1, 'IPS0001', 6800.00, 3400.00, 3400.00, 5000.00, 1600.00, 'card', 'settled', '2026-04-30 11:00:00', 6001, 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 'IPS0002', 7200.00, 3600.00, 3600.00, 5000.00, 1400.00, 'card', 'settled', '2026-05-01 11:00:00', 6002, 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 'IPS0003', 9800.00, 4900.00, 4900.00, 8000.00, 3100.00, 'cash', 'settled', '2026-05-02 11:00:00', 6003, 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 'IPS0004', 8600.00, 4300.00, 4300.00, 6500.00, 2200.00, 'cash', 'settled', '2026-05-03 11:00:00', 6004, 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 'IPS0005', 9100.00, 4550.00, 4550.00, 7200.00, 2650.00, 'card', 'settled', '2026-05-04 11:00:00', 6005, 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inspection_apply (
    patient_id, doctor_id, apply_no, inspection_type, clinical_info, inspection_part, apply_reason,
    apply_time, status, scheduled_time, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 2001, 'INA0001', 'blood', 'routine test', 'arm', 'check infection', '2026-04-20 13:00:00', 'done', '2026-04-20 13:30:00', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2002, 'INA0002', 'urine', 'routine test', 'lab', 'check fever', '2026-04-20 13:20:00', 'done', '2026-04-20 13:50:00', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 2003, 'INA0003', 'ct', 'abdomen pain', 'abdomen', 'check lesion', '2026-04-21 13:00:00', 'done', '2026-04-21 13:30:00', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 2004, 'INA0004', 'mri', 'dizziness', 'head', 'check brain', '2026-04-21 13:20:00', 'done', '2026-04-21 13:50:00', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 2005, 'INA0005', 'blood', 'sore throat', 'arm', 'check inflammation', '2026-04-22 13:00:00', 'done', '2026-04-22 13:30:00', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inspection_item (
    item_name, item_code, category, description, sample_type, turnaround_time, price, status,
    remark, tenant_id, creator, updater, deleted
) VALUES
('Blood Routine', 'ITEM001', 'lab', 'CBC', 'blood', '4h', 35.00, 'enabled', 'seed row 1', 1, 'seed', 'seed', 0),
('Urine Routine', 'ITEM002', 'lab', 'UA', 'urine', '3h', 20.00, 'enabled', 'seed row 2', 1, 'seed', 'seed', 0),
('Chest CT', 'ITEM003', 'image', 'CT scan', 'none', '1d', 260.00, 'enabled', 'seed row 3', 1, 'seed', 'seed', 0),
('Head MRI', 'ITEM004', 'image', 'MRI scan', 'none', '1d', 520.00, 'enabled', 'seed row 4', 1, 'seed', 'seed', 0),
('Inflammation Panel', 'ITEM005', 'lab', 'CRP+ESR', 'blood', '6h', 58.00, 'enabled', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_inspection_report (
    apply_id, patient_id, doctor_id, report_no, inspection_result, normal_range, report_status,
    examiner_id, examination_time, reviewer_id, review_time, report_content, remark,
    tenant_id, creator, updater, deleted
) VALUES
(1, 1, 2001, 'INR0001', 'normal', 'normal', 'reviewed', 7001, '2026-04-20 14:00:00', 7101, '2026-04-20 15:00:00', 'all normal', 'seed row 1', 1, 'seed', 'seed', 0),
(2, 2, 2002, 'INR0002', 'mild infection', 'normal', 'reviewed', 7002, '2026-04-20 14:20:00', 7102, '2026-04-20 15:20:00', 'WBC high', 'seed row 2', 1, 'seed', 'seed', 0),
(3, 3, 2003, 'INR0003', 'gastric wall thickening', 'normal', 'reviewed', 7003, '2026-04-21 14:00:00', 7103, '2026-04-21 15:00:00', 'need follow-up', 'seed row 3', 1, 'seed', 'seed', 0),
(4, 4, 2004, 'INR0004', 'no acute lesion', 'normal', 'reviewed', 7004, '2026-04-21 14:20:00', 7104, '2026-04-21 15:20:00', 'observe', 'seed row 4', 1, 'seed', 'seed', 0),
(5, 5, 2005, 'INR0005', 'inflammation elevated', 'normal', 'reviewed', 7005, '2026-04-22 14:00:00', 7105, '2026-04-22 15:00:00', 'medication suggested', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_drug_inbound (
    inbound_no, supplier_id, supplier_name, drug_id, drug_name, batch_no, quantity, unit, unit_price,
    total_amount, production_date, expiry_date, inbound_time, operator_id, inbound_status, remark,
    tenant_id, creator, updater, deleted
) VALUES
('DIN0001', 1, 'Supplier-01', 1, 'Drug-01', 'BATCH-01', 100, 'box', 10.00, 1000.00, '2026-01-01 00:00:00', '2028-01-01 00:00:00', '2026-04-15 09:00:00', 8001, 'confirmed', 'seed row 1', 1, 'seed', 'seed', 0),
('DIN0002', 2, 'Supplier-02', 2, 'Drug-02', 'BATCH-02', 80, 'box', 15.00, 1200.00, '2026-01-05 00:00:00', '2028-02-01 00:00:00', '2026-04-15 09:30:00', 8002, 'confirmed', 'seed row 2', 1, 'seed', 'seed', 0),
('DIN0003', 3, 'Supplier-03', 3, 'Drug-03', 'BATCH-03', 60, 'box', 20.00, 1200.00, '2026-01-10 00:00:00', '2028-03-01 00:00:00', '2026-04-16 09:00:00', 8003, 'confirmed', 'seed row 3', 1, 'seed', 'seed', 0),
('DIN0004', 4, 'Supplier-04', 4, 'Drug-04', 'BATCH-04', 40, 'bottle', 28.00, 1120.00, '2026-01-15 00:00:00', '2028-04-01 00:00:00', '2026-04-16 09:30:00', 8004, 'confirmed', 'seed row 4', 1, 'seed', 'seed', 0),
('DIN0005', 5, 'Supplier-05', 5, 'Drug-05', 'BATCH-05', 200, 'box', 7.00, 1400.00, '2026-01-20 00:00:00', '2028-05-01 00:00:00', '2026-04-17 09:00:00', 8005, 'confirmed', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_drug_outbound (
    outbound_no, drug_id, drug_name, batch_no, quantity, unit, outbound_type, recipient_dept,
    recipient_id, outbound_time, operator_id, outbound_status, remark, tenant_id, creator, updater, deleted
) VALUES
('DOUT0001', 1, 'Drug-01', 'BATCH-01', 20, 'box', 'ward', 'Inpatient-A', 201, '2026-04-18 10:00:00', 8101, 'confirmed', 'seed row 1', 1, 'seed', 'seed', 0),
('DOUT0002', 2, 'Drug-02', 'BATCH-02', 15, 'box', 'ward', 'Inpatient-A', 201, '2026-04-18 10:20:00', 8102, 'confirmed', 'seed row 2', 1, 'seed', 'seed', 0),
('DOUT0003', 3, 'Drug-03', 'BATCH-03', 10, 'box', 'ward', 'Inpatient-B', 202, '2026-04-19 10:00:00', 8103, 'confirmed', 'seed row 3', 1, 'seed', 'seed', 0),
('DOUT0004', 4, 'Drug-04', 'BATCH-04', 8, 'bottle', 'ward', 'Inpatient-B', 202, '2026-04-19 10:20:00', 8104, 'confirmed', 'seed row 4', 1, 'seed', 'seed', 0),
('DOUT0005', 5, 'Drug-05', 'BATCH-05', 25, 'box', 'ward', 'Inpatient-C', 203, '2026-04-20 10:00:00', 8105, 'confirmed', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_drug_scrap (
    scrap_no, drug_id, drug_name, batch_no, quantity, unit, scrap_reason, scrap_time,
    operator_id, scrap_status, remark, tenant_id, creator, updater, deleted
) VALUES
('DSC0001', 1, 'Drug-01', 'BATCH-01', 1, 'box', 'damaged package', '2026-04-21 09:00:00', 8201, 'approved', 'seed row 1', 1, 'seed', 'seed', 0),
('DSC0002', 2, 'Drug-02', 'BATCH-02', 1, 'box', 'near expiry', '2026-04-21 09:20:00', 8202, 'approved', 'seed row 2', 1, 'seed', 'seed', 0),
('DSC0003', 3, 'Drug-03', 'BATCH-03', 1, 'box', 'contaminated', '2026-04-22 09:00:00', 8203, 'approved', 'seed row 3', 1, 'seed', 'seed', 0),
('DSC0004', 4, 'Drug-04', 'BATCH-04', 1, 'bottle', 'broken bottle', '2026-04-22 09:20:00', 8204, 'approved', 'seed row 4', 1, 'seed', 'seed', 0),
('DSC0005', 5, 'Drug-05', 'BATCH-05', 2, 'box', 'quality issue', '2026-04-23 09:00:00', 8205, 'approved', 'seed row 5', 1, 'seed', 'seed', 0);

INSERT INTO biz_patient_follow (
    patient_id, patient_name, follow_type, follow_time, next_follow_time, follow_content, follow_result,
    follow_status, doctor_id, remark, tenant_id, creator, updater, deleted
) VALUES
(1, 'Patient-01', 'phone', '2026-04-25 10:00:00', '2026-05-02 10:00:00', 'ask recovery', 'good', 'completed', 2001, 'seed row 1', 1, 'seed', 'seed', 0),
(2, 'Patient-02', 'visit', '2026-04-25 10:20:00', '2026-05-02 10:20:00', 'check fever', 'better', 'completed', 2002, 'seed row 2', 1, 'seed', 'seed', 0),
(3, 'Patient-03', 'phone', '2026-04-26 10:00:00', '2026-05-03 10:00:00', 'diet advice', 'stable', 'completed', 2003, 'seed row 3', 1, 'seed', 'seed', 0),
(4, 'Patient-04', 'visit', '2026-04-26 10:20:00', '2026-05-03 10:20:00', 'rehab progress', 'better', 'completed', 2004, 'seed row 4', 1, 'seed', 'seed', 0),
(5, 'Patient-05', 'phone', '2026-04-27 10:00:00', '2026-05-04 10:00:00', 'symptom check', 'good', 'completed', 2005, 'seed row 5', 1, 'seed', 'seed', 0);
