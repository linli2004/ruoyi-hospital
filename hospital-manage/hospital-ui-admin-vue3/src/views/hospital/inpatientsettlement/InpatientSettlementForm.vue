<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="住院ID" prop="inpatientId">
        <el-input v-model="formData.inpatientId" placeholder="请输入住院ID" />
      </el-form-item>
      <el-form-item label="患者ID" prop="patientId">
        <el-input v-model="formData.patientId" placeholder="请输入患者ID" />
      </el-form-item>
      <el-form-item label="结算单号" prop="settlementNo">
        <el-input v-model="formData.settlementNo" placeholder="请输入结算单号" />
      </el-form-item>
      <el-form-item label="床位费" prop="bedFee">
        <el-input v-model="formData.bedFee" placeholder="请输入床位费" />
      </el-form-item>
      <el-form-item label="药品费" prop="drugFee">
        <el-input v-model="formData.drugFee" placeholder="请输入药品费" />
      </el-form-item>
      <el-form-item label="检查费" prop="checkFee">
        <el-input v-model="formData.checkFee" placeholder="请输入检查费" />
      </el-form-item>
      <el-form-item label="诊疗费" prop="treatmentFee">
        <el-input v-model="formData.treatmentFee" placeholder="请输入诊疗费" />
      </el-form-item>
      <el-form-item label="护理费" prop="nursingFee">
        <el-input v-model="formData.nursingFee" placeholder="请输入护理费" />
      </el-form-item>
      <el-form-item label="其他费用" prop="otherFee">
        <el-input v-model="formData.otherFee" placeholder="请输入其他费用" />
      </el-form-item>
      <el-form-item label="总费用" prop="totalFee">
        <el-input v-model="formData.totalFee" placeholder="请输入总费用" />
      </el-form-item>
      <el-form-item label="已交押金" prop="deposit">
        <el-input v-model="formData.deposit" placeholder="请输入已交押金" />
      </el-form-item>
      <el-form-item label="应付费用" prop="payableFee">
        <el-input v-model="formData.payableFee" placeholder="请输入应付费用" />
      </el-form-item>
      <el-form-item label="实付费用" prop="paidFee">
        <el-input v-model="formData.paidFee" placeholder="请输入实付费用" />
      </el-form-item>
      <el-form-item label="退款金额" prop="refundFee">
        <el-input v-model="formData.refundFee" placeholder="请输入退款金额" />
      </el-form-item>
      <el-form-item label="支付方式 0现金 1微信 2支付宝 3医保" prop="payType">
        <el-select v-model="formData.payType" placeholder="请选择支付方式 0现金 1微信 2支付宝 3医保">
          <el-option label="现金" :value="0" />
          <el-option label="微信" :value="1" />
          <el-option label="支付宝" :value="2" />
          <el-option label="医保" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="结算时间" prop="settlementTime">
        <el-date-picker
          v-model="formData.settlementTime"
          type="date"
          value-format="x"
          placeholder="选择结算时间"
        />
      </el-form-item>
      <el-form-item label="结算人员ID" prop="settlementUserId">
        <el-input v-model="formData.settlementUserId" placeholder="请输入结算人员ID" />
      </el-form-item>
      <el-form-item label="发票编号" prop="invoiceNo">
        <el-input v-model="formData.invoiceNo" placeholder="请输入发票编号" />
      </el-form-item>
      <el-form-item label="创建者" prop="createBy">
        <el-input v-model="formData.createBy" placeholder="请输入创建者" />
      </el-form-item>
      <el-form-item label="更新者" prop="updateBy">
        <el-input v-model="formData.updateBy" placeholder="请输入更新者" />
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="formData.remark" placeholder="请输入备注" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { InpatientSettlementApi, InpatientSettlement } from '@/api/hospital/inpatientsettlement'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 住院结算 表单 */
defineOptions({ name: 'InpatientSettlementForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  settlementId: undefined,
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
  settlementTime: undefined,
  settlementUserId: undefined,
  invoiceNo: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  inpatientId: [{ required: true, message: '住院ID不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  settlementNo: [{ required: true, message: '结算单号不能为空', trigger: 'blur' }],
  payType: [{ required: true, message: '支付方式 0现金 1微信 2支付宝 3医保不能为空', trigger: 'change' }],
  settlementTime: [{ required: true, message: '结算时间不能为空', trigger: 'blur' }],
  settlementUserId: [{ required: true, message: '结算人员ID不能为空', trigger: 'blur' }],
  createBy: [{ required: true, message: '创建者不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref

/** 打开弹窗 */
const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = t('action.' + type)
  formType.value = type
  resetForm()
  // 修改时，设置数据
  if (id) {
    formLoading.value = true
    try {
      formData.value = await InpatientSettlementApi.getInpatientSettlement(id)
    } finally {
      formLoading.value = false
    }
  }
}
defineExpose({ open }) // 提供 open 方法，用于打开弹窗

/** 提交表单 */
const emit = defineEmits(['success']) // 定义 success 事件，用于操作成功后的回调
const submitForm = async () => {
  // 校验表单
  await formRef.value.validate()
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as InpatientSettlement
    if (formType.value === 'create') {
      await InpatientSettlementApi.createInpatientSettlement(data)
      message.success(t('common.createSuccess'))
    } else {
      await InpatientSettlementApi.updateInpatientSettlement(data)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    settlementId: undefined,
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
    settlementTime: undefined,
    settlementUserId: undefined,
    invoiceNo: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>