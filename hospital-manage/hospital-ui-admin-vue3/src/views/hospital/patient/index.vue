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
      <el-form-item label="患者姓名" prop="patientName">
        <el-input
          v-model="queryParams.patientName"
          placeholder="请输入患者姓名"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="性别 0女 1男 2未知" prop="gender">
        <el-select
          v-model="queryParams.gender"
          placeholder="请选择性别"
          clearable
          class="!w-240px"
        >
          <el-option label="女" :value="0" />
          <el-option label="男" :value="1" />
          <el-option label="未知" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="年龄" prop="age">
        <el-input
          v-model="queryParams.age"
          placeholder="请输入年龄"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="身份证号 加密存储" prop="idCard">
        <el-input
          v-model="queryParams.idCard"
          placeholder="请输入身份证号 加密存储"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="手机号 加密存储" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入手机号 加密存储"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="家庭住址" prop="address">
        <el-input
          v-model="queryParams.address"
          placeholder="请输入家庭住址"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="过敏史" prop="allergyHistory">
        <el-input
          v-model="queryParams.allergyHistory"
          placeholder="请输入过敏史"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="既往病史" prop="pastMedicalHistory">
        <el-input
          v-model="queryParams.pastMedicalHistory"
          placeholder="请输入既往病史"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="患者类型 0普通 1慢病 2高危" prop="patientType">
        <el-select
          v-model="queryParams.patientType"
          placeholder="请选择患者类型 0普通 1慢病 2高危"
          clearable
          class="!w-240px"
        >
          <el-option label="普通" :value="0" />
          <el-option label="慢病" :value="1" />
          <el-option label="高危" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态 0正常 1注销" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="请选择状态 0正常 1注销"
          clearable
          class="!w-240px"
        >
          <el-option label="正常" :value="0" />
          <el-option label="注销" :value="1" />
        </el-select>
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
          v-hasPermi="['hospital:patient:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['hospital:patient:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <el-button
            type="danger"
            plain
            :disabled="isEmpty(checkedIds)"
            @click="handleDeleteBatch"
            v-hasPermi="['hospital:patient:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table
        row-key="patientId"
        v-loading="loading"
        :data="list"
        :stripe="true"
        :show-overflow-tooltip="true"
        @selection-change="handleRowCheckboxChange"
    >
    <el-table-column type="selection" width="55" />
      <el-table-column label="患者ID" align="center" prop="patientId" />
      <el-table-column label="患者姓名" align="center" prop="patientName" />
      <el-table-column label="性别" align="center" prop="gender">
        <template #default="scope">
          {{ formatGender(scope.row.gender) }}
        </template>
      </el-table-column>
      <el-table-column label="年龄" align="center" prop="age" />
      <el-table-column label="身份证号 加密存储" align="center" prop="idCard" />
      <el-table-column label="手机号 加密存储" align="center" prop="phone" />
      <el-table-column label="家庭住址" align="center" prop="address" />
      <el-table-column label="过敏史" align="center" prop="allergyHistory" />
      <el-table-column label="既往病史" align="center" prop="pastMedicalHistory" />
      <el-table-column label="患者类型 0普通 1慢病 2高危" align="center" prop="patientType" />
      <el-table-column label="状态 0正常 1注销" align="center" prop="status" />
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
            @click="openForm('update', scope.row.patientId)"
            v-hasPermi="['hospital:patient:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.patientId)"
            v-hasPermi="['hospital:patient:delete']"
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
  <PatientForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { isEmpty } from '@/utils/is'
import { dateFormatter } from '@/utils/formatTime'
import download from '@/utils/download'
import { PatientApi, Patient } from '@/api/hospital/patient'
import PatientForm from './PatientForm.vue'
import { cleanHospitalQueryParams, resetQueryParams } from '@/utils/hospitalSearch'

/** 患者信息 列表 */
defineOptions({ name: 'Patient' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<Patient[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const createDefaultQueryParams = () => ({
  pageNo: 1,
  pageSize: 10,
  patientName: undefined,
  gender: undefined,
  age: undefined,
  idCard: undefined,
  phone: undefined,
  address: undefined,
  allergyHistory: undefined,
  pastMedicalHistory: undefined,
  patientType: undefined,
  status: undefined,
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
    const data = await PatientApi.getPatientPage(cleanHospitalQueryParams(queryParams))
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
    await PatientApi.deletePatient(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除患者信息 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await PatientApi.deletePatientList(checkedIds.value);
    checkedIds.value = [];
    message.success(t('common.delSuccess'))
    await getList();
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: Patient[]) => {
  checkedIds.value = records.map((item) => item.patientId);
}

const formatGender = (gender: number | string | undefined) => {
  const val = Number(gender)
  if (val === 0) return '女'
  if (val === 1) return '男'
  if (val === 2) return '未知'
  return '-'
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await PatientApi.exportPatient(cleanHospitalQueryParams(queryParams))
    download.excel(data, '患者信息.xls')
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
