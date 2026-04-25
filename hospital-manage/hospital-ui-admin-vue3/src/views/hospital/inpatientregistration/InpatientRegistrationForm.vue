<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="患者ID" prop="patientId">
        <el-input v-model="formData.patientId" placeholder="请输入患者ID" />
      </el-form-item>
      <el-form-item label="住院科室ID" prop="deptId">
        <el-input v-model="formData.deptId" placeholder="请输入住院科室ID" />
      </el-form-item>
      <el-form-item label="病床ID" prop="bedId">
        <el-input v-model="formData.bedId" placeholder="请输入病床ID" />
      </el-form-item>
      <el-form-item label="主治医生ID" prop="doctorId">
        <el-input v-model="formData.doctorId" placeholder="请输入主治医生ID" />
      </el-form-item>
      <el-form-item label="责任护士ID" prop="nurseId">
        <el-input v-model="formData.nurseId" placeholder="请输入责任护士ID" />
      </el-form-item>
      <el-form-item label="入院时间" prop="admissionTime">
        <el-date-picker
          v-model="formData.admissionTime"
          type="date"
          value-format="x"
          placeholder="选择入院时间"
        />
      </el-form-item>
      <el-form-item label="入院诊断" prop="admissionDiagnosis">
        <el-input v-model="formData.admissionDiagnosis" placeholder="请输入入院诊断" />
      </el-form-item>
      <el-form-item label="入院类型 0门诊 1急诊 2转诊" prop="admissionType">
        <el-select v-model="formData.admissionType" placeholder="请选择入院类型 0门诊 1急诊 2转诊">
          <el-option label="门诊" :value="0" />
          <el-option label="急诊" :value="1" />
          <el-option label="转诊" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="住院押金" prop="deposit">
        <el-input v-model="formData.deposit" placeholder="请输入住院押金" />
      </el-form-item>
      <el-form-item label="状态 0住院中 1已出院 2转院 3待结算" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">住院中</el-radio>
          <el-radio :value="1">已出院</el-radio>
          <el-radio :value="2">转院</el-radio>
          <el-radio :value="3">待结算</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="出院时间" prop="dischargeTime">
        <el-date-picker
          v-model="formData.dischargeTime"
          type="date"
          value-format="x"
          placeholder="选择出院时间"
        />
      </el-form-item>
      <el-form-item label="出院诊断" prop="dischargeDiagnosis">
        <el-input v-model="formData.dischargeDiagnosis" placeholder="请输入出院诊断" />
      </el-form-item>
      <el-form-item label="出院建议" prop="dischargeSuggest">
        <el-input v-model="formData.dischargeSuggest" placeholder="请输入出院建议" />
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
import { InpatientRegistrationApi, InpatientRegistration } from '@/api/hospital/inpatientregistration'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 住院登记 表单 */
defineOptions({ name: 'InpatientRegistrationForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  inpatientId: undefined,
  patientId: undefined,
  deptId: undefined,
  bedId: undefined,
  doctorId: undefined,
  nurseId: undefined,
  admissionTime: undefined,
  admissionDiagnosis: undefined,
  admissionType: undefined,
  deposit: undefined,
  status: undefined,
  dischargeTime: undefined,
  dischargeDiagnosis: undefined,
  dischargeSuggest: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '住院科室ID不能为空', trigger: 'blur' }],
  bedId: [{ required: true, message: '病床ID不能为空', trigger: 'blur' }],
  doctorId: [{ required: true, message: '主治医生ID不能为空', trigger: 'blur' }],
  nurseId: [{ required: true, message: '责任护士ID不能为空', trigger: 'blur' }],
  admissionTime: [{ required: true, message: '入院时间不能为空', trigger: 'blur' }],
  admissionDiagnosis: [{ required: true, message: '入院诊断不能为空', trigger: 'blur' }],
  admissionType: [{ required: true, message: '入院类型 0门诊 1急诊 2转诊不能为空', trigger: 'change' }],
  deposit: [{ required: true, message: '住院押金不能为空', trigger: 'blur' }],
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
      formData.value = await InpatientRegistrationApi.getInpatientRegistration(id)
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
    const data = formData.value as unknown as InpatientRegistration
    if (formType.value === 'create') {
      await InpatientRegistrationApi.createInpatientRegistration(data)
      message.success(t('common.createSuccess'))
    } else {
      await InpatientRegistrationApi.updateInpatientRegistration(data)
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
    inpatientId: undefined,
    patientId: undefined,
    deptId: undefined,
    bedId: undefined,
    doctorId: undefined,
    nurseId: undefined,
    admissionTime: undefined,
    admissionDiagnosis: undefined,
    admissionType: undefined,
    deposit: undefined,
    status: undefined,
    dischargeTime: undefined,
    dischargeDiagnosis: undefined,
    dischargeSuggest: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>