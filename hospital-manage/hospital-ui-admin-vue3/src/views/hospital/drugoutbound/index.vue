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
      <el-form-item label="出库单号" prop="outboundNo">
        <el-input
          v-model="queryParams.outboundNo"
          placeholder="请输入出库单号"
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
      <el-form-item label="出库类型 0门诊 1住院 2报废 3调拨" prop="outboundType">
        <el-select
          v-model="queryParams.outboundType"
          placeholder="请选择出库类型 0门诊 1住院 2报废 3调拨"
          clearable
          class="!w-240px"
        >
          <el-option label="门诊" :value="0" />
          <el-option label="住院" :value="1" />
          <el-option label="报废" :value="2" />
          <el-option label="调拨" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="关联ID" prop="relatedId">
        <el-input
          v-model="queryParams.relatedId"
          placeholder="请输入关联ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="出库数量" prop="quantity">
        <el-input
          v-model="queryParams.quantity"
          placeholder="请输入出库数量"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="出库单价" prop="unitPrice">
        <el-input
          v-model="queryParams.unitPrice"
          placeholder="请输入出库单价"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="出库总金额" prop="totalPrice">
        <el-input
          v-model="queryParams.totalPrice"
          placeholder="请输入出库总金额"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="出库时间" prop="outboundTime">
        <el-date-picker
          v-model="queryParams.outboundTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="出库人员ID" prop="outboundUserId">
        <el-input
          v-model="queryParams.outboundUserId"
          placeholder="请输入出库人员ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="接收人员ID" prop="receiveUserId">
        <el-input
          v-model="queryParams.receiveUserId"
          placeholder="请输入接收人员ID"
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
          v-hasPermi="['hospital:drug-outbound:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['hospital:drug-outbound:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <el-button
            type="danger"
            plain
            :disabled="isEmpty(checkedIds)"
            @click="handleDeleteBatch"
            v-hasPermi="['hospital:drug-outbound:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table
        row-key="outboundId"
        v-loading="loading"
        :data="list"
        :stripe="true"
        :show-overflow-tooltip="true"
        @selection-change="handleRowCheckboxChange"
    >
    <el-table-column type="selection" width="55" />
      <el-table-column label="出库ID" align="center" prop="outboundId" />
      <el-table-column label="出库单号" align="center" prop="outboundNo" />
      <el-table-column label="药品ID" align="center" prop="drugId" />
      <el-table-column label="出库类型 0门诊 1住院 2报废 3调拨" align="center" prop="outboundType" />
      <el-table-column label="关联ID" align="center" prop="relatedId" />
      <el-table-column label="出库数量" align="center" prop="quantity" />
      <el-table-column label="出库单价" align="center" prop="unitPrice" />
      <el-table-column label="出库总金额" align="center" prop="totalPrice" />
      <el-table-column
        label="出库时间"
        align="center"
        prop="outboundTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="出库人员ID" align="center" prop="outboundUserId" />
      <el-table-column label="接收人员ID" align="center" prop="receiveUserId" />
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
            @click="openForm('update', scope.row.outboundId)"
            v-hasPermi="['hospital:drug-outbound:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.outboundId)"
            v-hasPermi="['hospital:drug-outbound:delete']"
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
  <DrugOutboundForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { isEmpty } from '@/utils/is'
import { dateFormatter } from '@/utils/formatTime'
import download from '@/utils/download'
import { DrugOutboundApi, DrugOutbound } from '@/api/hospital/drugoutbound'
import DrugOutboundForm from './DrugOutboundForm.vue'
import { cleanHospitalQueryParams, resetQueryParams } from '@/utils/hospitalSearch'

/** 药品出库 列表 */
defineOptions({ name: 'DrugOutbound' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<DrugOutbound[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const createDefaultQueryParams = () => ({
  pageNo: 1,
  pageSize: 10,
  outboundNo: undefined,
  drugId: undefined,
  outboundType: undefined,
  relatedId: undefined,
  quantity: undefined,
  unitPrice: undefined,
  totalPrice: undefined,
  outboundTime: [],
  outboundUserId: undefined,
  receiveUserId: undefined,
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
    const data = await DrugOutboundApi.getDrugOutboundPage(cleanHospitalQueryParams(queryParams))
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
    await DrugOutboundApi.deleteDrugOutbound(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除药品出库 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await DrugOutboundApi.deleteDrugOutboundList(checkedIds.value);
    checkedIds.value = [];
    message.success(t('common.delSuccess'))
    await getList();
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: DrugOutbound[]) => {
  checkedIds.value = records.map((item) => item.outboundId);
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await DrugOutboundApi.exportDrugOutbound(cleanHospitalQueryParams(queryParams))
    download.excel(data, '药品出库.xls')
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
