import type { FormInstance } from 'element-plus'
import type { Ref } from 'vue'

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
