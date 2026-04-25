<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="挂号ID" prop="registrationId">
        <el-input v-model="formData.registrationId" placeholder="请输入挂号ID" />
      </el-form-item>
      <el-form-item label="患者ID" prop="patientId">
        <el-input v-model="formData.patientId" placeholder="请输入患者ID" />
      </el-form-item>
      <el-form-item label="收费单号" prop="chargeNo">
        <el-input v-model="formData.chargeNo" placeholder="请输入收费单号" />
      </el-form-item>
      <el-form-item label="挂号费" prop="registrationFee">
        <el-input v-model="formData.registrationFee" placeholder="请输入挂号费" />
      </el-form-item>
      <el-form-item label="药品费" prop="drugFee">
        <el-input v-model="formData.drugFee" placeholder="请输入药品费" />
      </el-form-item>
      <el-form-item label="检查费" prop="checkFee">
        <el-input v-model="formData.checkFee" placeholder="请输入检查费" />
      </el-form-item>
      <el-form-item label="总费用" prop="totalFee">
        <el-input v-model="formData.totalFee" placeholder="请输入总费用" />
      </el-form-item>
      <el-form-item label="支付方式 0现金 1微信 2支付宝 3医保" prop="payType">
        <el-select v-model="formData.payType" placeholder="请选择支付方式 0现金 1微信 2支付宝 3医保">
          <el-option label="现金" :value="0" />
          <el-option label="微信" :value="1" />
          <el-option label="支付宝" :value="2" />
          <el-option label="医保" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="支付状态 0未支付 1已支付 2已退款" prop="payStatus">
        <el-radio-group v-model="formData.payStatus">
          <el-radio :value="0">未支付</el-radio>
          <el-radio :value="1">已支付</el-radio>
          <el-radio :value="2">已退款</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="支付时间" prop="payTime">
        <el-date-picker
          v-model="formData.payTime"
          type="date"
          value-format="x"
          placeholder="选择支付时间"
        />
      </el-form-item>
      <el-form-item label="退款时间" prop="refundTime">
        <el-date-picker
          v-model="formData.refundTime"
          type="date"
          value-format="x"
          placeholder="选择退款时间"
        />
      </el-form-item>
      <el-form-item label="退款原因" prop="refundReason">
        <el-input v-model="formData.refundReason" placeholder="请输入退款原因" />
      </el-form-item>
      <el-form-item label="收费人员ID" prop="chargeUserId">
        <el-input v-model="formData.chargeUserId" placeholder="请输入收费人员ID" />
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
import { OutpatientChargeApi, OutpatientCharge } from '@/api/hospital/outpatientcharge'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 门诊收费 表单 */
defineOptions({ name: 'OutpatientChargeForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  chargeId: undefined,
  registrationId: undefined,
  patientId: undefined,
  chargeNo: undefined,
  registrationFee: undefined,
  drugFee: undefined,
  checkFee: undefined,
  totalFee: undefined,
  payType: undefined,
  payStatus: undefined,
  payTime: undefined,
  refundTime: undefined,
  refundReason: undefined,
  chargeUserId: undefined,
  invoiceNo: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  registrationId: [{ required: true, message: '挂号ID不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  chargeNo: [{ required: true, message: '收费单号不能为空', trigger: 'blur' }],
  payType: [{ required: true, message: '支付方式 0现金 1微信 2支付宝 3医保不能为空', trigger: 'change' }],
  chargeUserId: [{ required: true, message: '收费人员ID不能为空', trigger: 'blur' }],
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
      formData.value = await OutpatientChargeApi.getOutpatientCharge(id)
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
    const data = formData.value as unknown as OutpatientCharge
    if (formType.value === 'create') {
      await OutpatientChargeApi.createOutpatientCharge(data)
      message.success(t('common.createSuccess'))
    } else {
      await OutpatientChargeApi.updateOutpatientCharge(data)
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
    chargeId: undefined,
    registrationId: undefined,
    patientId: undefined,
    chargeNo: undefined,
    registrationFee: undefined,
    drugFee: undefined,
    checkFee: undefined,
    totalFee: undefined,
    payType: undefined,
    payStatus: undefined,
    payTime: undefined,
    refundTime: undefined,
    refundReason: undefined,
    chargeUserId: undefined,
    invoiceNo: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>