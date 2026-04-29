const fs = require('fs')
const path = require('path')

const base = 'http://127.0.0.1:48080/admin-api'
const headers = { 'tenant-id': '1' }
const runId = `codex${Date.now().toString().slice(-8)}`
const now = '2026-04-25T14:00:00'
const later = '2026-04-26T14:00:00'
const date = '2026-04-25'
const futureDate = '2027-12-31'

const ids = {}
const results = []

async function requestJson(method, url, options = {}) {
  const query = options.params
    ? `?${new URLSearchParams(Object.entries(options.params).map(([key, value]) => [key, String(value)]))}`
    : ''
  const response = await fetch(`${base}${url}${query}`, {
    method,
    headers: {
      ...headers,
      ...(options.body ? { 'content-type': 'application/json' } : {})
    },
    body: options.body ? JSON.stringify(options.body) : undefined
  })
  const text = await response.text()
  let data
  try {
    data = text ? JSON.parse(text) : null
  } catch (_) {
    data = text
  }
  if (!response.ok) {
    const error = new Error(`HTTP ${response.status}`)
    error.response = { data, status: response.status }
    throw error
  }
  return data
}

function money(value) {
  return Number(value.toFixed(2))
}

async function createMany(name, url, makeData) {
  ids[name] = []
  for (let i = 1; i <= 10; i++) {
    const data = makeData(i)
    const startedAt = Date.now()
    try {
      const body = await requestJson('POST', `${url}/create`, { body: data })
      const ok = body && body.code === 0
      results.push({
        name,
        index: i,
        ok,
        code: body && body.code,
        msg: body && body.msg,
        id: body && body.data,
        ms: Date.now() - startedAt
      })
      if (!ok) {
        throw new Error(`${name} #${i} failed: ${JSON.stringify(body)}`)
      }
      ids[name].push(body.data)
    } catch (error) {
      const body = error.response && error.response.data
      results.push({
        name,
        index: i,
        ok: false,
        error: body || error.message,
        ms: Date.now() - startedAt
      })
      throw error
    }
  }
}

function common(i) {
  return {
    createBy: 'admin',
    updateBy: 'admin',
    remark: `${runId} row ${i}`
  }
}

function patientId(i) {
  return ids.patient[(i - 1) % ids.patient.length]
}

function drugId(i) {
  return ids.drug[(i - 1) % ids.drug.length]
}

function supplierId(i) {
  return ids.supplier[(i - 1) % ids.supplier.length]
}

function bedId(i) {
  return ids.bed[(i - 1) % ids.bed.length]
}

function outpatientRegistrationId(i) {
  return ids.outpatientRegistration[(i - 1) % ids.outpatientRegistration.length]
}

function medicalRecordId(i) {
  return ids.outpatientMedicalRecord[(i - 1) % ids.outpatientMedicalRecord.length]
}

function prescriptionId(i) {
  return ids.outpatientPrescription[(i - 1) % ids.outpatientPrescription.length]
}

function inpatientId(i) {
  return ids.inpatientRegistration[(i - 1) % ids.inpatientRegistration.length]
}

function adviceId(i) {
  return ids.inpatientAdvice[(i - 1) % ids.inpatientAdvice.length]
}

function inspectionItemId(i) {
  return ids.inspectionItem[(i - 1) % ids.inspectionItem.length]
}

function inspectionApplyId(i) {
  return ids.inspectionApply[(i - 1) % ids.inspectionApply.length]
}

async function verifyPage(name, url) {
  const body = await requestJson('GET', `${url}/page`, { params: { pageNo: 1, pageSize: 10 } })
  results.push({
    name,
    action: 'page',
    ok: body && body.code === 0,
    code: body && body.code,
    total: body && body.data && body.data.total
  })
}

async function main() {
  const loginBody = await requestJson('POST', '/system/auth/login', {
    body: {
      tenantName: '\u828b\u9053\u6e90\u7801',
      username: 'admin',
      password: 'admin123',
      rememberMe: true
    }
  })
  if (!loginBody || loginBody.code !== 0 || !loginBody.data || !loginBody.data.accessToken) {
    throw new Error(`login failed: ${JSON.stringify(loginBody)}`)
  }
  headers.Authorization = `Bearer ${loginBody.data.accessToken}`

  await createMany('supplier', '/hospital/supplier', (i) => ({
    supplierName: `${runId}-Supplier-${i}`,
    contactPerson: `Contact ${i}`,
    phone: `138${String(i).padStart(8, '0')}`,
    address: `Address ${i}`,
    qualification: `QUAL-${runId}-${i}`,
    qualificationExpire: futureDate,
    creditRating: 'A',
    status: '0',
    ...common(i)
  }))

  await createMany('drug', '/hospital/drug', (i) => ({
    drugNo: `${runId}-DRUG-${i}`,
    drugName: `Codex Drug ${i}`,
    specification: `${i * 10}mg`,
    manufacturer: 'Codex Pharma',
    dosageForm: 'tablet',
    drugType: 'western',
    unit: 'box',
    unitPrice: money(10 + i),
    stock: 100 + i,
    warningStock: 10,
    expireDate: futureDate,
    allergyTips: 'none',
    status: '0',
    ...common(i)
  }))

  await createMany('patient', '/hospital/patient', (i) => ({
    patientName: `Codex Patient ${runId}-${i}`,
    gender: String(i % 3),
    age: 20 + i,
    idCard: `110101199001${String(i).padStart(6, '0')}`,
    phone: `139${String(i).padStart(8, '0')}`,
    address: `Patient Address ${i}`,
    allergyHistory: 'none',
    pastMedicalHistory: 'none',
    patientType: String(i % 3),
    status: '0',
    ...common(i)
  }))

  await createMany('bed', '/hospital/bed', (i) => ({
    deptId: 103,
    bedNo: `${runId}-BED-${i}`,
    bedType: i % 2 === 0 ? 'VIP' : 'NORMAL',
    bedPrice: money(80 + i),
    status: '0',
    currentPatientId: patientId(i),
    ...common(i)
  }))

  await createMany('outpatientRegistration', '/hospital/outpatient-registration', (i) => ({
    patientId: patientId(i),
    deptId: 103,
    doctorId: 1,
    registrationType: 'normal',
    registrationFee: money(20 + i),
    registrationDate: date,
    registrationTime: 'AM',
    serialNumber: i,
    status: '0',
    cancelReason: '',
    registrationUserId: 1,
    ...common(i)
  }))

  await createMany('outpatientMedicalRecord', '/hospital/outpatient-medical-record', (i) => ({
    registrationId: outpatientRegistrationId(i),
    patientId: patientId(i),
    doctorId: 1,
    mainComplaint: `Main complaint ${i}`,
    presentIllness: `Present illness ${i}`,
    pastIllness: 'none',
    physicalExamination: 'normal',
    diagnosisResult: `Diagnosis ${i}`,
    diagnosisCode: `D${String(i).padStart(3, '0')}`,
    treatmentSuggest: 'follow up',
    revisitTime: later,
    ...common(i)
  }))

  await createMany('outpatientPrescription', '/hospital/outpatient-prescription', (i) => ({
    medicalRecordId: medicalRecordId(i),
    registrationId: outpatientRegistrationId(i),
    patientId: patientId(i),
    doctorId: 1,
    prescriptionNo: `${runId}-RX-${i}`,
    prescriptionType: 'western',
    prescriptionTime: now,
    totalAmount: money(30 + i),
    status: '0',
    checkUserId: 1,
    checkTime: now,
    takeMedicineTime: later,
    takeMedicineUserId: 1,
    ...common(i)
  }))

  await createMany('outpatientPrescriptionItem', '/hospital/outpatient-prescription-item', (i) => ({
    prescriptionId: prescriptionId(i),
    drugId: drugId(i),
    drugName: `Codex Drug ${i}`,
    specification: `${i * 10}mg`,
    dosage: money(1 + i / 10),
    dosageUnit: 'tablet',
    usage: 'oral',
    usageFrequency: 'bid',
    course: 7,
    quantity: 2 + i,
    unitPrice: money(10 + i),
    totalPrice: money((2 + i) * (10 + i)),
    ...common(i)
  }))

  await createMany('outpatientCharge', '/hospital/outpatient-charge', (i) => ({
    registrationId: outpatientRegistrationId(i),
    patientId: patientId(i),
    chargeNo: `${runId}-CHG-${i}`,
    registrationFee: money(20 + i),
    drugFee: money(30 + i),
    checkFee: money(15 + i),
    totalFee: money(65 + i * 3),
    payType: 'cash',
    payStatus: '1',
    payTime: now,
    refundTime: later,
    refundReason: '',
    chargeUserId: 1,
    invoiceNo: `${runId}-INV-${i}`,
    ...common(i)
  }))

  await createMany('inpatientRegistration', '/hospital/inpatient-registration', (i) => ({
    patientId: patientId(i),
    deptId: 103,
    bedId: bedId(i),
    doctorId: 1,
    nurseId: 1,
    admissionTime: now,
    admissionDiagnosis: `Admission diagnosis ${i}`,
    admissionType: 'normal',
    deposit: money(500 + i),
    status: '0',
    dischargeTime: later,
    dischargeDiagnosis: `Discharge diagnosis ${i}`,
    dischargeSuggest: 'rest',
    ...common(i)
  }))

  await createMany('inpatientAdvice', '/hospital/inpatient-advice', (i) => ({
    inpatientId: inpatientId(i),
    patientId: patientId(i),
    doctorId: 1,
    adviceNo: `${runId}-ADV-${i}`,
    adviceType: 'long',
    adviceContent: `Advice content ${i}`,
    startTime: now,
    endTime: later,
    status: '0',
    executeUserId: 1,
    executeTime: now,
    ...common(i)
  }))

  await createMany('inpatientCourseRecord', '/hospital/inpatient-course-record', (i) => ({
    inpatientId: inpatientId(i),
    patientId: patientId(i),
    doctorId: 1,
    recordTime: now,
    courseContent: `Course content ${i}`,
    temperature: money(36.5 + i / 10),
    bloodPressure: '120/80',
    heartRate: 70 + i,
    ...common(i)
  }))

  await createMany('inpatientDrugDelivery', '/hospital/inpatient-drug-delivery', (i) => ({
    inpatientId: inpatientId(i),
    adviceId: adviceId(i),
    drugId: drugId(i),
    drugName: `Codex Drug ${i}`,
    specification: `${i * 10}mg`,
    quantity: 2 + i,
    dosage: money(1 + i / 10),
    dosageUnit: 'tablet',
    usage: 'oral',
    deliveryTime: now,
    pharmacistId: 1,
    nurseId: 1,
    ...common(i)
  }))

  await createMany('inpatientNursingRecord', '/hospital/inpatient-nursing-record', (i) => ({
    inpatientId: inpatientId(i),
    patientId: patientId(i),
    nurseId: 1,
    recordTime: now,
    temperature: money(36.4 + i / 10),
    bloodPressure: '120/80',
    heartRate: 72 + i,
    respiratoryRate: 18,
    nursingContent: `Nursing content ${i}`,
    ...common(i)
  }))

  await createMany('inpatientSettlement', '/hospital/inpatient-settlement', (i) => ({
    inpatientId: inpatientId(i),
    patientId: patientId(i),
    settlementNo: `${runId}-SET-${i}`,
    bedFee: money(100 + i),
    drugFee: money(50 + i),
    checkFee: money(40 + i),
    treatmentFee: money(60 + i),
    nursingFee: money(30 + i),
    otherFee: money(10 + i),
    totalFee: money(290 + i * 6),
    deposit: money(500 + i),
    payableFee: money(290 + i * 6),
    paidFee: money(290 + i * 6),
    refundFee: 0,
    payType: 'cash',
    settlementTime: now,
    settlementUserId: 1,
    invoiceNo: `${runId}-SIN-${i}`,
    ...common(i)
  }))

  await createMany('inspectionItem', '/hospital/inspection-item', (i) => ({
    itemNo: `${runId}-ITEM-${i}`,
    itemName: `Codex Inspection Item ${i}`,
    itemType: 'blood',
    itemPrice: money(25 + i),
    itemDesc: `Inspection desc ${i}`,
    status: '0',
    ...common(i)
  }))

  await createMany('inspectionApply', '/hospital/inspection-apply', (i) => ({
    applyNo: `${runId}-APL-${i}`,
    patientId: patientId(i),
    relatedId: outpatientRegistrationId(i),
    applyType: 'outpatient',
    deptId: 103,
    doctorId: 1,
    applyTime: now,
    inspectionItems: String(inspectionItemId(i)),
    totalPrice: money(25 + i),
    status: '0',
    inspectionUserId: 1,
    completeTime: later,
    ...common(i)
  }))

  await createMany('inspectionReport', '/hospital/inspection-report', (i) => ({
    applyId: inspectionApplyId(i),
    patientId: patientId(i),
    itemId: inspectionItemId(i),
    itemName: `Codex Inspection Item ${i}`,
    inspectionResult: `Result ${i}`,
    referenceRange: 'normal',
    resultDesc: 'normal',
    reportTime: now,
    checkUserId: 1,
    ...common(i)
  }))

  await createMany('drugInbound', '/hospital/drug-inbound', (i) => ({
    inboundNo: `${runId}-IN-${i}`,
    drugId: drugId(i),
    supplierId: supplierId(i),
    quantity: 20 + i,
    unitPrice: money(10 + i),
    totalPrice: money((20 + i) * (10 + i)),
    inboundTime: now,
    expireDate: futureDate,
    inboundUserId: 1,
    checkUserId: 1,
    checkTime: now,
    ...common(i)
  }))

  await createMany('drugOutbound', '/hospital/drug-outbound', (i) => ({
    outboundNo: `${runId}-OUT-${i}`,
    drugId: drugId(i),
    outboundType: 'outpatient',
    relatedId: prescriptionId(i),
    quantity: 1 + i,
    unitPrice: money(10 + i),
    totalPrice: money((1 + i) * (10 + i)),
    outboundTime: now,
    outboundUserId: 1,
    receiveUserId: 1,
    ...common(i)
  }))

  await createMany('drugScrap', '/hospital/drug-scrap', (i) => ({
    scrapNo: `${runId}-SCR-${i}`,
    drugId: drugId(i),
    quantity: 1,
    scrapReason: `Reason ${i}`,
    scrapTime: now,
    scrapUserId: 1,
    approveUserId: 1,
    approveTime: now,
    ...common(i)
  }))

  await createMany('patientFollow', '/hospital/patient-follow', (i) => ({
    patientId: patientId(i),
    followTime: now,
    followType: 'phone',
    followContent: `Follow content ${i}`,
    nextFollowTime: later,
    followUserId: 1,
    ...common(i)
  }))

  const pageUrls = [
    ['supplier', '/hospital/supplier'],
    ['drug', '/hospital/drug'],
    ['patient', '/hospital/patient'],
    ['bed', '/hospital/bed'],
    ['outpatientRegistration', '/hospital/outpatient-registration'],
    ['outpatientMedicalRecord', '/hospital/outpatient-medical-record'],
    ['outpatientPrescription', '/hospital/outpatient-prescription'],
    ['outpatientPrescriptionItem', '/hospital/outpatient-prescription-item'],
    ['outpatientCharge', '/hospital/outpatient-charge'],
    ['inpatientRegistration', '/hospital/inpatient-registration'],
    ['inpatientAdvice', '/hospital/inpatient-advice'],
    ['inpatientCourseRecord', '/hospital/inpatient-course-record'],
    ['inpatientDrugDelivery', '/hospital/inpatient-drug-delivery'],
    ['inpatientNursingRecord', '/hospital/inpatient-nursing-record'],
    ['inpatientSettlement', '/hospital/inpatient-settlement'],
    ['inspectionItem', '/hospital/inspection-item'],
    ['inspectionApply', '/hospital/inspection-apply'],
    ['inspectionReport', '/hospital/inspection-report'],
    ['drugInbound', '/hospital/drug-inbound'],
    ['drugOutbound', '/hospital/drug-outbound'],
    ['drugScrap', '/hospital/drug-scrap'],
    ['patientFollow', '/hospital/patient-follow']
  ]
  for (const [name, url] of pageUrls) {
    await verifyPage(name, url)
  }

  const summary = {
    runId,
    createdTables: Object.fromEntries(Object.entries(ids).map(([key, value]) => [key, value.length])),
    totalCreated: Object.values(ids).reduce((sum, value) => sum + value.length, 0),
    failed: results.filter((result) => !result.ok),
    ids,
    results
  }
  fs.writeFileSync(path.join(__dirname, 'hospital-insert-report.json'), JSON.stringify(summary, null, 2))
  console.log(JSON.stringify({
    runId: summary.runId,
    totalCreated: summary.totalCreated,
    failedCount: summary.failed.length,
    createdTables: summary.createdTables
  }, null, 2))
  if (summary.failed.length > 0) {
    process.exitCode = 1
  }
}

main().catch((error) => {
  const body = error.response && error.response.data
  console.error(JSON.stringify(body || { message: error.message }, null, 2))
  try {
    fs.writeFileSync(path.join(__dirname, 'hospital-insert-report.json'), JSON.stringify({ runId, ids, results, error: body || error.message }, null, 2))
  } catch (_) {}
  process.exit(1)
})
