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
      <el-form-item label="患者ID" prop="patientId">
        <el-input
          v-model="queryParams.patientId"
          placeholder="请输入患者ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="结算单号" prop="settlementNo">
        <el-input
          v-model="queryParams.settlementNo"
          placeholder="请输入结算单号"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="床位费" prop="bedFee">
        <el-input
          v-model="queryParams.bedFee"
          placeholder="请输入床位费"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="药品费" prop="drugFee">
        <el-input
          v-model="queryParams.drugFee"
          placeholder="请输入药品费"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="检查费" prop="checkFee">
        <el-input
          v-model="queryParams.checkFee"
          placeholder="请输入检查费"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="诊疗费" prop="treatmentFee">
        <el-input
          v-model="queryParams.treatmentFee"
          placeholder="请输入诊疗费"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="护理费" prop="nursingFee">
        <el-input
          v-model="queryParams.nursingFee"
          placeholder="请输入护理费"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="其他费用" prop="otherFee">
        <el-input
          v-model="queryParams.otherFee"
          placeholder="请输入其他费用"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="总费用" prop="totalFee">
        <el-input
          v-model="queryParams.totalFee"
          placeholder="请输入总费用"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="已交押金" prop="deposit">
        <el-input
          v-model="queryParams.deposit"
          placeholder="请输入已交押金"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="应付费用" prop="payableFee">
        <el-input
          v-model="queryParams.payableFee"
          placeholder="请输入应付费用"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="实付费用" prop="paidFee">
        <el-input
          v-model="queryParams.paidFee"
          placeholder="请输入实付费用"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="退款金额" prop="refundFee">
        <el-input
          v-model="queryParams.refundFee"
          placeholder="请输入退款金额"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="支付方式 0现金 1微信 2支付宝 3医保" prop="payType">
        <el-select
          v-model="queryParams.payType"
          placeholder="请选择支付方式 0现金 1微信 2支付宝 3医保"
          clearable
          class="!w-240px"
        >
          <el-option label="现金" :value="0" />
          <el-option label="微信" :value="1" />
          <el-option label="支付宝" :value="2" />
          <el-option label="医保" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="结算时间" prop="settlementTime">
        <el-date-picker
          v-model="queryParams.settlementTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="结算人员ID" prop="settlementUserId">
        <el-input
          v-model="queryParams.settlementUserId"
          placeholder="请输入结算人员ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="发票编号" prop="invoiceNo">
        <el-input
          v-model="queryParams.invoiceNo"
          placeholder="请输入发票编号"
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
          v-hasPermi="['hospital:inpatient-settlement:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['hospital:inpatient-settlement:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <el-button
            type="danger"
            plain
            :disabled="isEmpty(checkedIds)"
            @click="handleDeleteBatch"
            v-hasPermi="['hospital:inpatient-settlement:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table
        row-key="settlementId"
        v-loading="loading"
        :data="list"
        :stripe="true"
        :show-overflow-tooltip="true"
        @selection-change="handleRowCheckboxChange"
    >
    <el-table-column type="selection" width="55" />
      <el-table-column label="结算ID" align="center" prop="settlementId" />
      <el-table-column label="住院ID" align="center" prop="inpatientId" />
      <el-table-column label="患者ID" align="center" prop="patientId" />
      <el-table-column label="结算单号" align="center" prop="settlementNo" />
      <el-table-column label="床位费" align="center" prop="bedFee" />
      <el-table-column label="药品费" align="center" prop="drugFee" />
      <el-table-column label="检查费" align="center" prop="checkFee" />
      <el-table-column label="诊疗费" align="center" prop="treatmentFee" />
      <el-table-column label="护理费" align="center" prop="nursingFee" />
      <el-table-column label="其他费用" align="center" prop="otherFee" />
      <el-table-column label="总费用" align="center" prop="totalFee" />
      <el-table-column label="已交押金" align="center" prop="deposit" />
      <el-table-column label="应付费用" align="center" prop="payableFee" />
      <el-table-column label="实付费用" align="center" prop="paidFee" />
      <el-table-column label="退款金额" align="center" prop="refundFee" />
      <el-table-column label="支付方式 0现金 1微信 2支付宝 3医保" align="center" prop="payType" />
      <el-table-column
        label="结算时间"
        align="center"
        prop="settlementTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="结算人员ID" align="center" prop="settlementUserId" />
      <el-table-column label="发票编号" align="center" prop="invoiceNo" />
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
            @click="openForm('update', scope.row.settlementId)"
            v-hasPermi="['hospital:inpatient-settlement:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.settlementId)"
            v-hasPermi="['hospital:inpatient-settlement:delete']"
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
  <InpatientSettlementForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { isEmpty } from '@/utils/is'
import { dateFormatter } from '@/utils/formatTime'
import download from '@/utils/download'
import { InpatientSettlementApi, InpatientSettlement } from '@/api/hospital/inpatientsettlement'
import InpatientSettlementForm from './InpatientSettlementForm.vue'
import { cleanHospitalQueryParams, resetQueryParams } from '@/utils/hospitalSearch'

/** 住院结算 列表 */
defineOptions({ name: 'InpatientSettlement' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<InpatientSettlement[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const createDefaultQueryParams = () => ({
  pageNo: 1,
  pageSize: 10,
  inpatientId: undefined,
  patientId: undefined,
  settlementNo: undefined,
  bedFee: undefined,
  drugFee: undefined,
  checkFee: undefined,
  treatmentFee: undefined,
  nursingFee: undefined,
  otherFee: undefined,
  totalFee: undefined,
  deposit: undefined,
  payableFee: undefined,
  paidFee: undefined,
  refundFee: undefined,
  payType: undefined,
  settlementTime: [],
  settlementUserId: undefined,
  invoiceNo: undefined,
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
    const data = await InpatientSettlementApi.getInpatientSettlementPage(cleanHospitalQueryParams(queryParams))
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
    await InpatientSettlementApi.deleteInpatientSettlement(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除住院结算 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await InpatientSettlementApi.deleteInpatientSettlementList(checkedIds.value);
    checkedIds.value = [];
    message.success(t('common.delSuccess'))
    await getList();
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: InpatientSettlement[]) => {
  checkedIds.value = records.map((item) => item.settlementId);
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await InpatientSettlementApi.exportInpatientSettlement(cleanHospitalQueryParams(queryParams))
    download.excel(data, '住院结算.xls')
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
