<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="68px"
    >
      <el-form-item label="住院ID" prop="inpatientId">
        <el-input
          v-model="queryParams.inpatientId"
          placeholder="请输入住院ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="医嘱ID" prop="adviceId">
        <el-input
          v-model="queryParams.adviceId"
          placeholder="请输入医嘱ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="药品ID" prop="drugId">
        <el-input
          v-model="queryParams.drugId"
          placeholder="请输入药品ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="药品名称" prop="drugName">
        <el-input
          v-model="queryParams.drugName"
          placeholder="请输入药品名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="药品规格" prop="specification">
        <el-input
          v-model="queryParams.specification"
          placeholder="请输入药品规格"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="发药数量" prop="quantity">
        <el-input
          v-model="queryParams.quantity"
          placeholder="请输入发药数量"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="剂量" prop="dosage">
        <el-input
          v-model="queryParams.dosage"
          placeholder="请输入剂量"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="剂量单位" prop="dosageUnit">
        <el-input
          v-model="queryParams.dosageUnit"
          placeholder="请输入剂量单位"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="用法" prop="usage">
        <el-input
          v-model="queryParams.usage"
          placeholder="请输入用法"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="发药时间" prop="deliveryTime">
        <el-date-picker
          v-model="queryParams.deliveryTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="发药药师ID" prop="pharmacistId">
        <el-input
          v-model="queryParams.pharmacistId"
          placeholder="请输入发药药师ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="领药护士ID" prop="nurseId">
        <el-input
          v-model="queryParams.nurseId"
          placeholder="请输入领药护士ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="创建者" prop="createBy">
        <el-input
          v-model="queryParams.createBy"
          placeholder="请输入创建者"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker
          v-model="queryParams.createTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="更新者" prop="updateBy">
        <el-input
          v-model="queryParams.updateBy"
          placeholder="请输入更新者"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input
          v-model="queryParams.remark"
          placeholder="请输入备注"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['hospital:inpatient-drug-delivery:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['hospital:inpatient-drug-delivery:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <el-button
            type="danger"
            plain
            :disabled="isEmpty(checkedIds)"
            @click="handleDeleteBatch"
            v-hasPermi="['hospital:inpatient-drug-delivery:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table
        row-key="deliveryId"
        v-loading="loading"
        :data="list"
        :stripe="true"
        :show-overflow-tooltip="true"
        @selection-change="handleRowCheckboxChange"
    >
    <el-table-column type="selection" width="55" />
      <el-table-column label="发药ID" align="center" prop="deliveryId" />
      <el-table-column label="住院ID" align="center" prop="inpatientId" />
      <el-table-column label="医嘱ID" align="center" prop="adviceId" />
      <el-table-column label="药品ID" align="center" prop="drugId" />
      <el-table-column label="药品名称" align="center" prop="drugName" />
      <el-table-column label="药品规格" align="center" prop="specification" />
      <el-table-column label="发药数量" align="center" prop="quantity" />
      <el-table-column label="剂量" align="center" prop="dosage" />
      <el-table-column label="剂量单位" align="center" prop="dosageUnit" />
      <el-table-column label="用法" align="center" prop="usage" />
      <el-table-column
        label="发药时间"
        align="center"
        prop="deliveryTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="发药药师ID" align="center" prop="pharmacistId" />
      <el-table-column label="领药护士ID" align="center" prop="nurseId" />
      <el-table-column label="创建者" align="center" prop="createBy" />
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="更新者" align="center" prop="updateBy" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" min-width="120px">
        <template #default="scope">
          <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.deliveryId)"
            v-hasPermi="['hospital:inpatient-drug-delivery:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.deliveryId)"
            v-hasPermi="['hospital:inpatient-drug-delivery:delete']"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 表单弹窗：添加/修改 -->
  <InpatientDrugDeliveryForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { isEmpty } from '@/utils/is'
import { dateFormatter } from '@/utils/formatTime'
import download from '@/utils/download'
import { InpatientDrugDeliveryApi, InpatientDrugDelivery } from '@/api/hospital/inpatientdrugdelivery'
import InpatientDrugDeliveryForm from './InpatientDrugDeliveryForm.vue'
import { cleanHospitalQueryParams, resetQueryParams } from '@/utils/hospitalSearch'

/** 住院发药 列表 */
defineOptions({ name: 'InpatientDrugDelivery' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<InpatientDrugDelivery[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const createDefaultQueryParams = () => ({
  pageNo: 1,
  pageSize: 10,
  inpatientId: undefined,
  adviceId: undefined,
  drugId: undefined,
  drugName: undefined,
  specification: undefined,
  quantity: undefined,
  dosage: undefined,
  dosageUnit: undefined,
  usage: undefined,
  deliveryTime: [],
  pharmacistId: undefined,
  nurseId: undefined,
  createBy: undefined,
  createTime: [],
  updateBy: undefined,
  remark: undefined
})
const queryParams = reactive(createDefaultQueryParams())
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await InpatientDrugDeliveryApi.getInpatientDrugDeliveryPage(cleanHospitalQueryParams(queryParams))
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  resetQueryParams(queryParams, createDefaultQueryParams, queryFormRef)
  handleQuery()
}

/** 添加/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起删除
    await InpatientDrugDeliveryApi.deleteInpatientDrugDelivery(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除住院发药 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await InpatientDrugDeliveryApi.deleteInpatientDrugDeliveryList(checkedIds.value);
    checkedIds.value = [];
    message.success(t('common.delSuccess'))
    await getList();
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: InpatientDrugDelivery[]) => {
  checkedIds.value = records.map((item) => item.deliveryId);
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await InpatientDrugDeliveryApi.exportInpatientDrugDelivery(cleanHospitalQueryParams(queryParams))
    download.excel(data, '住院发药.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
