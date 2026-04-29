import type { AxiosError, AxiosResponse, InternalAxiosRequestConfig } from 'axios'

type MockContext = {
  method: string
  path: string
  searchParams: URLSearchParams
  data?: unknown
}

type MockValue = unknown | ((context: MockContext) => unknown)

declare global {
  interface Window {
    __HOSPITAL_MOCKS__?: Record<string, MockValue>
  }
}

const now = '2026-04-29 10:00:00'

const hospitalRows = [
  {
    hospitalId: 1,
    hospitalName: 'Central Hospital',
    hospitalCode: 'HOSP-001',
    level: '3A',
    address: 'No. 100 Health Road',
    phone: '021-10000000',
    status: '0',
    createTime: now
  },
  {
    hospitalId: 2,
    hospitalName: 'West Campus Hospital',
    hospitalCode: 'HOSP-002',
    level: '2A',
    address: 'No. 88 West Ring Road',
    phone: '021-20000000',
    status: '0',
    createTime: now
  }
]

const departmentRows = [
  { deptId: 101, deptName: 'Internal Medicine', hospitalId: 1, sort: 1, status: '0' },
  { deptId: 102, deptName: 'Surgery', hospitalId: 1, sort: 2, status: '0' },
  { deptId: 103, deptName: 'Pediatrics', hospitalId: 1, sort: 3, status: '0' }
]

const patientRows = [
  {
    patientId: 1,
    patientName: 'Mock Patient A',
    gender: '1',
    age: 36,
    phone: '13800000001',
    idCard: '310101198801010001',
    address: 'Mock Address 1',
    allergyHistory: 'Penicillin',
    pastMedicalHistory: 'Hypertension',
    patientType: '0',
    status: '0',
    createTime: now
  },
  {
    patientId: 2,
    patientName: 'Mock Patient B',
    gender: '0',
    age: 29,
    phone: '13800000002',
    idCard: '310101199501010002',
    address: 'Mock Address 2',
    allergyHistory: 'None',
    pastMedicalHistory: 'None',
    patientType: '1',
    status: '0',
    createTime: now
  }
]

const registrationRows = [
  {
    registrationId: 1,
    patientId: 1,
    patientName: 'Mock Patient A',
    deptId: 101,
    deptName: 'Internal Medicine',
    doctorId: 9001,
    doctorName: 'Dr. Li',
    registrationType: '0',
    registrationFee: 20,
    registrationDate: '2026-04-29',
    registrationTime: '09:00-09:30',
    serialNumber: 1,
    status: '0',
    createTime: now
  }
]

const drugRows = [
  {
    drugId: 1,
    drugNo: 'DRUG-001',
    drugName: 'Amoxicillin',
    specification: '0.25g*24',
    manufacturer: 'Mock Pharma',
    dosageForm: 'Capsule',
    drugType: 'Antibiotic',
    unit: 'box',
    unitPrice: 18.5,
    stock: 120,
    warningStock: 20,
    expireDate: '2027-12-31',
    status: '0'
  }
]

const supplierRows = [
  {
    supplierId: 1,
    supplierName: 'Mock Medical Supply Co.',
    contactName: 'Chen',
    contactPhone: '13900000000',
    status: '0'
  }
]

const page = (list: unknown[]) => ({
  list,
  total: list.length
})

const builtInMocks: Record<string, MockValue> = {
  '/hospital/hospital/page': page(hospitalRows),
  '/hospital/hospital/list': hospitalRows,
  '/hospital/department/page': page(departmentRows),
  '/hospital/department/list': departmentRows,
  '/hospital/dept/page': page(departmentRows),
  '/hospital/dept/list': departmentRows,
  '/hospital/patient/page': page(patientRows),
  '/hospital/patient/list': patientRows,
  '/hospital/outpatient-registration/page': page(registrationRows),
  '/hospital/outpatient-registration/list': registrationRows,
  '/hospital/appointment/page': page(registrationRows),
  '/hospital/appointment/list': registrationRows,
  '/hospital/drug/page': page(drugRows),
  '/hospital/drug/list': drugRows,
  '/hospital/supplier/page': page(supplierRows),
  '/hospital/supplier/list': supplierRows,
  '/system/dict-data/simple-list': [],
  '/system/notify-message/get-unread-count': 0,
  '/system/notify-message/get-unread-list': [],
  '/system/tenant/simple-list': [],
  '/system/dept/simple-list': departmentRows,
  '/system/user/simple-list': [
    { id: 9001, nickname: 'Dr. Li', username: 'doctor.li' },
    { id: 9002, nickname: 'Dr. Wang', username: 'doctor.wang' }
  ]
}

const normalizePath = (rawUrl?: string, baseUrl?: string) => {
  const raw = rawUrl || ''
  const fullUrl = /^https?:\/\//i.test(raw) ? raw : `${baseUrl || ''}${raw}`
  const url = new URL(fullUrl, window.location.origin)
  return {
    path: url.pathname.replace(/^\/admin-api/, ''),
    searchParams: url.searchParams
  }
}

const readBodyId = (data: unknown) => {
  if (!data || typeof data !== 'object') {
    return undefined
  }
  const record = data as Record<string, unknown>
  return record.id || record.patientId || record.registrationId || record.drugId || record.supplierId
}

const genericHospitalMock = (context: MockContext) => {
  if (context.path.endsWith('/page')) {
    return page([])
  }
  if (context.path.endsWith('/list') || context.path.includes('/simple-list')) {
    return []
  }
  if (context.path.includes('/get')) {
    return null
  }
  if (context.method === 'POST') {
    return { id: Date.now(), ...(context.data as object) }
  }
  if (context.method === 'PUT') {
    return context.data || true
  }
  if (context.method === 'DELETE') {
    return { success: true, id: context.searchParams.get('id') }
  }
  return []
}

const genericSystemMock = (context: MockContext) => {
  if (context.path.endsWith('/page')) {
    return page([])
  }
  if (context.path.endsWith('/list') || context.path.includes('/simple-list')) {
    return []
  }
  if (context.path.includes('/get-unread-count')) {
    return 0
  }
  if (context.path.includes('/get')) {
    return null
  }
  if (['POST', 'PUT', 'DELETE'].includes(context.method)) {
    return { success: true, id: context.searchParams.get('id') || readBodyId(context.data) }
  }
  return []
}

const resolveValue = (value: MockValue, context: MockContext) =>
  typeof value === 'function' ? (value as (context: MockContext) => unknown)(context) : value

const shouldUseMock = (path: string, status?: number) => {
  const mockEnabled = import.meta.env.DEV && import.meta.env.VITE_ENABLE_404_MOCK !== 'false'
  if (!mockEnabled) {
    return false
  }
  const forceFrontendMock = import.meta.env.VITE_FORCE_FRONTEND_MOCK === 'true'

  const knownMissingSystemApi = [
    '/system/dict-data/simple-list',
    '/system/notify-message/get-unread-count',
    '/system/notify-message/get-unread-list',
    '/system/tenant/simple-list',
    '/system/dept/simple-list',
    '/system/user/simple-list'
  ].some((item) => path === item || path.startsWith(`${item}/`))

  if (status === 404) {
    return path.startsWith('/hospital/') || path.startsWith('/system/') || knownMissingSystemApi
  }

  return forceFrontendMock && (path.startsWith('/hospital/') || path.startsWith('/system/') || knownMissingSystemApi)
}

const getMockPayload = (context: MockContext) => {
  const path = context.path
  const externalMocks = window.__HOSPITAL_MOCKS__ || {}
  const allMocks = { ...builtInMocks, ...externalMocks }
  const matchedKey = Object.keys(allMocks)
    .sort((a, b) => b.length - a.length)
    .find((key) => path === key || path.startsWith(`${key}/`))

  let payload: unknown
  if (matchedKey) {
    payload = resolveValue(allMocks[matchedKey], context)
  } else if (path.startsWith('/hospital/')) {
    payload = genericHospitalMock(context)
  } else {
    payload = genericSystemMock(context)
  }

  if (import.meta.env.VITE_MOCK_DEBUG === 'true') {
    console.info('[frontend-mock]', context.method, context.path, payload)
  }

  return payload
}

export const resolveMock404 = (error: AxiosError) => {
  const { path, searchParams } = normalizePath(error.config?.url, error.config?.baseURL)
  if (!shouldUseMock(path, error.response?.status)) {
    return null
  }

  const method = (error.config?.method || 'GET').toUpperCase()
  const context: MockContext = { method, path, searchParams, data: error.config?.data }
  return {
    code: 200,
    msg: `mocked 404 fallback: ${path}`,
    data: getMockPayload(context)
  }
}

export const createMockAdapter = (config: InternalAxiosRequestConfig) => {
  const { path, searchParams } = normalizePath(config.url, config.baseURL)
  if (!shouldUseMock(path)) {
    return undefined
  }

  return async (adapterConfig: InternalAxiosRequestConfig): Promise<AxiosResponse> => {
    const method = (adapterConfig.method || 'GET').toUpperCase()
    const context: MockContext = { method, path, searchParams, data: adapterConfig.data }
    const payload =
      adapterConfig.responseType === 'blob'
        ? new Blob(['mock export'], { type: 'text/plain;charset=utf-8' })
        : {
            code: 200,
            msg: `mocked by frontend: ${path}`,
            data: getMockPayload(context)
          }

    return {
      data: payload,
      status: 200,
      statusText: 'OK',
      headers: {},
      config: adapterConfig,
      request: { responseType: adapterConfig.responseType }
    }
  }
}
