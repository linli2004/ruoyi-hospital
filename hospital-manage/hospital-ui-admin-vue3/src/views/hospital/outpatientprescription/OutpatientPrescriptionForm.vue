<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="病历ID" prop="medicalRecordId">
        <el-input v-model="formData.medicalRecordId" placeholder="请输入病历ID" />
      </el-form-item>
      <el-form-item label="挂号ID" prop="registrationId">
        <el-input v-model="formData.registrationId" placeholder="请输入挂号ID" />
      </el-form-item>
      <el-form-item label="患者ID" prop="patientId">
        <el-input v-model="formData.patientId" placeholder="请输入患者ID" />
      </el-form-item>
      <el-form-item label="开方医生ID" prop="doctorId">
        <el-input v-model="formData.doctorId" placeholder="请输入开方医生ID" />
      </el-form-item>
      <el-form-item label="处方编号" prop="prescriptionNo">
        <el-input v-model="formData.prescriptionNo" placeholder="请输入处方编号" />
      </el-form-item>
      <el-form-item label="处方类型 0处方药 1非处方药" prop="prescriptionType">
        <el-select v-model="formData.prescriptionType" placeholder="请选择处方类型 0处方药 1非处方药">
          <el-option label="处方药" :value="0" />
          <el-option label="非处方药" :value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="开方时间" prop="prescriptionTime">
        <el-date-picker
          v-model="formData.prescriptionTime"
          type="date"
          value-format="x"
          placeholder="选择开方时间"
        />
      </el-form-item>
      <el-form-item label="处方总金额" prop="totalAmount">
        <el-input v-model="formData.totalAmount" placeholder="请输入处方总金额" />
      </el-form-item>
      <el-form-item label="状态 0待取药 1已调配 2已取药 3作废" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">待取药</el-radio>
          <el-radio :value="1">已调配</el-radio>
          <el-radio :value="2">已取药</el-radio>
          <el-radio :value="3">作废</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="审核药师ID" prop="checkUserId">
        <el-input v-model="formData.checkUserId" placeholder="请输入审核药师ID" />
      </el-form-item>
      <el-form-item label="审核时间" prop="checkTime">
        <el-date-picker
          v-model="formData.checkTime"
          type="date"
          value-format="x"
          placeholder="选择审核时间"
        />
      </el-form-item>
      <el-form-item label="取药时间" prop="takeMedicineTime">
        <el-date-picker
          v-model="formData.takeMedicineTime"
          type="date"
          value-format="x"
          placeholder="选择取药时间"
        />
      </el-form-item>
      <el-form-item label="发药药师ID" prop="takeMedicineUserId">
        <el-input v-model="formData.takeMedicineUserId" placeholder="请输入发药药师ID" />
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
import { OutpatientPrescriptionApi, OutpatientPrescription } from '@/api/hospital/outpatientprescription'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 门诊处方 表单 */
defineOptions({ name: 'OutpatientPrescriptionForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  prescriptionId: undefined,
  medicalRecordId: undefined,
  registrationId: undefined,
  patientId: undefined,
  doctorId: undefined,
  prescriptionNo: undefined,
  prescriptionType: undefined,
  prescriptionTime: undefined,
  totalAmount: undefined,
  status: undefined,
  checkUserId: undefined,
  checkTime: undefined,
  takeMedicineTime: undefined,
  takeMedicineUserId: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  medicalRecordId: [{ required: true, message: '病历ID不能为空', trigger: 'blur' }],
  registrationId: [{ required: true, message: '挂号ID不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  doctorId: [{ required: true, message: '开方医生ID不能为空', trigger: 'blur' }],
  prescriptionNo: [{ required: true, message: '处方编号不能为空', trigger: 'blur' }],
  prescriptionType: [{ required: true, message: '处方类型 0处方药 1非处方药不能为空', trigger: 'change' }],
  prescriptionTime: [{ required: true, message: '开方时间不能为空', trigger: 'blur' }],
  totalAmount: [{ required: true, message: '处方总金额不能为空', trigger: 'blur' }],
  status: [{ required: true, message: '状态 0待取药 1已调配 2已取药 3作废不能为空', trigger: 'blur' }],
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
      formData.value = await OutpatientPrescriptionApi.getOutpatientPrescription(id)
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
    const data = formData.value as unknown as OutpatientPrescription
    if (formType.value === 'create') {
      await OutpatientPrescriptionApi.createOutpatientPrescription(data)
      message.success(t('common.createSuccess'))
    } else {
      await OutpatientPrescriptionApi.updateOutpatientPrescription(data)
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
    prescriptionId: undefined,
    medicalRecordId: undefined,
    registrationId: undefined,
    patientId: undefined,
    doctorId: undefined,
    prescriptionNo: undefined,
    prescriptionType: undefined,
    prescriptionTime: undefined,
    totalAmount: undefined,
    status: undefined,
    checkUserId: undefined,
    checkTime: undefined,
    takeMedicineTime: undefined,
    takeMedicineUserId: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>