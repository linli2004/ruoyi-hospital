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
      <el-form-item label="申请单号" prop="applyNo">
        <el-input
          v-model="queryParams.applyNo"
          placeholder="请输入申请单号"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="患者ID" prop="patientId">
        <el-input
          v-model="queryParams.patientId"
          placeholder="请输入患者ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="关联ID 门诊/住院ID" prop="relatedId">
        <el-input
          v-model="queryParams.relatedId"
          placeholder="请输入关联ID 门诊/住院ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="申请类型 0门诊 1住院" prop="applyType">
        <el-select
          v-model="queryParams.applyType"
          placeholder="请选择申请类型 0门诊 1住院"
          clearable
          class="!w-240px"
        >
          <el-option label="门诊" :value="0" />
          <el-option label="住院" :value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="申请科室ID" prop="deptId">
        <el-input
          v-model="queryParams.deptId"
          placeholder="请输入申请科室ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="申请医生ID" prop="doctorId">
        <el-input
          v-model="queryParams.doctorId"
          placeholder="请输入申请医生ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="申请时间" prop="applyTime">
        <el-date-picker
          v-model="queryParams.applyTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="检验项目" prop="inspectionItems">
        <el-input
          v-model="queryParams.inspectionItems"
          placeholder="请输入检验项目"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="检验总费用" prop="totalPrice">
        <el-input
          v-model="queryParams.totalPrice"
          placeholder="请输入检验总费用"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="状态 0待检验 1检验中 2已完成 3取消" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="请选择状态 0待检验 1检验中 2已完成 3取消"
          clearable
          class="!w-240px"
        >
          <el-option label="待检验" :value="0" />
          <el-option label="检验中" :value="1" />
          <el-option label="已完成" :value="2" />
          <el-option label="取消" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="检验人员ID" prop="inspectionUserId">
        <el-input
          v-model="queryParams.inspectionUserId"
          placeholder="请输入检验人员ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="检验完成时间" prop="completeTime">
        <el-date-picker
          v-model="queryParams.completeTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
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
          v-hasPermi="['hospital:inspection-apply:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['hospital:inspection-apply:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <el-button
            type="danger"
            plain
            :disabled="isEmpty(checkedIds)"
            @click="handleDeleteBatch"
            v-hasPermi="['hospital:inspection-apply:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table
        row-key="applyId"
        v-loading="loading"
        :data="list"
        :stripe="true"
        :show-overflow-tooltip="true"
        @selection-change="handleRowCheckboxChange"
    >
    <el-table-column type="selection" width="55" />
      <el-table-column label="申请单ID" align="center" prop="applyId" />
      <el-table-column label="申请单号" align="center" prop="applyNo" />
      <el-table-column label="患者ID" align="center" prop="patientId" />
      <el-table-column label="关联ID 门诊/住院ID" align="center" prop="relatedId" />
      <el-table-column label="申请类型 0门诊 1住院" align="center" prop="applyType" />
      <el-table-column label="申请科室ID" align="center" prop="deptId" />
      <el-table-column label="申请医生ID" align="center" prop="doctorId" />
      <el-table-column
        label="申请时间"
        align="center"
        prop="applyTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="检验项目" align="center" prop="inspectionItems" />
      <el-table-column label="检验总费用" align="center" prop="totalPrice" />
      <el-table-column label="状态 0待检验 1检验中 2已完成 3取消" align="center" prop="status" />
      <el-table-column label="检验人员ID" align="center" prop="inspectionUserId" />
      <el-table-column
        label="检验完成时间"
        align="center"
        prop="completeTime"
        :formatter="dateFormatter"
        width="180px"
      />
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
            @click="openForm('update', scope.row.applyId)"
            v-hasPermi="['hospital:inspection-apply:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.applyId)"
            v-hasPermi="['hospital:inspection-apply:delete']"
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
  <InspectionApplyForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { isEmpty } from '@/utils/is'
import { dateFormatter } from '@/utils/formatTime'
import download from '@/utils/download'
import { InspectionApplyApi, InspectionApply } from '@/api/hospital/inspectionapply'
import InspectionApplyForm from './InspectionApplyForm.vue'
import { cleanHospitalQueryParams, resetQueryParams } from '@/utils/hospitalSearch'

/** 检验申请 列表 */
defineOptions({ name: 'InspectionApply' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<InspectionApply[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const createDefaultQueryParams = () => ({
  pageNo: 1,
  pageSize: 10,
  applyNo: undefined,
  patientId: undefined,
  relatedId: undefined,
  applyType: undefined,
  deptId: undefined,
  doctorId: undefined,
  applyTime: [],
  inspectionItems: undefined,
  totalPrice: undefined,
  status: undefined,
  inspectionUserId: undefined,
  completeTime: [],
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
    const data = await InspectionApplyApi.getInspectionApplyPage(cleanHospitalQueryParams(queryParams))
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
    await InspectionApplyApi.deleteInspectionApply(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除检验申请 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await InspectionApplyApi.deleteInspectionApplyList(checkedIds.value);
    checkedIds.value = [];
    message.success(t('common.delSuccess'))
    await getList();
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: InspectionApply[]) => {
  checkedIds.value = records.map((item) => item.applyId);
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await InspectionApplyApi.exportInspectionApply(cleanHospitalQueryParams(queryParams))
    download.excel(data, '检验申请.xls')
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
