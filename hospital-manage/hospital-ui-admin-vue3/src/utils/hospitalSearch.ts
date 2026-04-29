import type { FormInstance } from 'element-plus'
import type { Ref } from 'vue'

const isEmptyQueryValue = (value: unknown) => {
  if (value === undefined || value === null || value === '') {
    return true
  }
  if (Array.isArray(value)) {
    return value.length === 0 || value.every(isEmptyQueryValue)
  }
  return false
}

export const cleanHospitalQueryParams = <T extends Record<string, any>>(queryParams: T) => {
  return Object.entries(queryParams).reduce<Record<string, any>>((params, [key, value]) => {
    if (!isEmptyQueryValue(value)) {
      params[key] = value
    }
    return params
  }, {})
}

export const resetQueryParams = <T extends Record<string, any>>(
  queryParams: T,
  createDefaultQueryParams: () => T,
  queryFormRef?: Ref<FormInstance | undefined>
) => {
  queryFormRef?.value?.resetFields()

  const defaults = createDefaultQueryParams()
  Object.keys(queryParams).forEach((key) => {
    if (!(key in defaults)) {
      delete queryParams[key]
    }
  })
  Object.assign(queryParams, defaults)
}
