<template>
  <div>
    <el-select
      v-model="value"
      class="!w-180px"
      filterable
      clearable
      placeholder="请选择租户"
      @change="handleChange"
    >
      <el-option v-for="item in tenants" :key="item.id" :label="item.name" :value="item.id" />
    </el-select>
  </div>
</template>

<script lang="ts" setup>
import { getVisitTenantId, setVisitTenantId } from '@/utils/auth'
import * as TenantApi from '@/api/system/tenant'
import { useMessage } from '@/hooks/web/useMessage'
import { useTagsView } from '@/hooks/web/useTagsView'

const message = useMessage()
const tagsView = useTagsView()

const value = ref(getVisitTenantId())
const tenants = ref<any[]>([])

const handleChange = (id: number) => {
  setVisitTenantId(id)
  tagsView.closeOther()
  tagsView.refreshPage()
  const tenant = tenants.value.find((item) => item.id === id)
  if (tenant) {
    message.success(`切换当前租户为: ${tenant.name}`)
  }
}

onMounted(async () => {
  try {
    tenants.value = await TenantApi.getTenantList()
  } catch (error) {
    tenants.value = []
  }
})
</script>
