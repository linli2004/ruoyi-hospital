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
      <el-form-item label="医生ID" prop="doctorId">
        <el-input v-model="formData.doctorId" placeholder="请输入医生ID" />
      </el-form-item>
      <el-form-item label="主诉" prop="mainComplaint">
        <el-input v-model="formData.mainComplaint" placeholder="请输入主诉" />
      </el-form-item>
      <el-form-item label="现病史" prop="presentIllness">
        <el-input v-model="formData.presentIllness" placeholder="请输入现病史" />
      </el-form-item>
      <el-form-item label="既往史" prop="pastIllness">
        <el-input v-model="formData.pastIllness" placeholder="请输入既往史" />
      </el-form-item>
      <el-form-item label="体格检查" prop="physicalExamination">
        <el-input v-model="formData.physicalExamination" placeholder="请输入体格检查" />
      </el-form-item>
      <el-form-item label="诊断结果" prop="diagnosisResult">
        <el-input v-model="formData.diagnosisResult" placeholder="请输入诊断结果" />
      </el-form-item>
      <el-form-item label="疾病编码 ICD-10" prop="diagnosisCode">
        <el-input v-model="formData.diagnosisCode" placeholder="请输入疾病编码 ICD-10" />
      </el-form-item>
      <el-form-item label="治疗建议" prop="treatmentSuggest">
        <el-input v-model="formData.treatmentSuggest" placeholder="请输入治疗建议" />
      </el-form-item>
      <el-form-item label="复诊时间" prop="revisitTime">
        <el-date-picker
          v-model="formData.revisitTime"
          type="date"
          value-format="x"
          placeholder="选择复诊时间"
        />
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
import { OutpatientMedicalRecordApi, OutpatientMedicalRecord } from '@/api/hospital/outpatientmedicalrecord'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 门诊病历 表单 */
defineOptions({ name: 'OutpatientMedicalRecordForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  medicalRecordId: undefined,
  registrationId: undefined,
  patientId: undefined,
  doctorId: undefined,
  mainComplaint: undefined,
  presentIllness: undefined,
  pastIllness: undefined,
  physicalExamination: undefined,
  diagnosisResult: undefined,
  diagnosisCode: undefined,
  treatmentSuggest: undefined,
  revisitTime: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  registrationId: [{ required: true, message: '挂号ID不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  doctorId: [{ required: true, message: '医生ID不能为空', trigger: 'blur' }],
  mainComplaint: [{ required: true, message: '主诉不能为空', trigger: 'blur' }],
  presentIllness: [{ required: true, message: '现病史不能为空', trigger: 'blur' }],
  physicalExamination: [{ required: true, message: '体格检查不能为空', trigger: 'blur' }],
  diagnosisResult: [{ required: true, message: '诊断结果不能为空', trigger: 'blur' }],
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
      formData.value = await OutpatientMedicalRecordApi.getOutpatientMedicalRecord(id)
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
    const data = formData.value as unknown as OutpatientMedicalRecord
    if (formType.value === 'create') {
      await OutpatientMedicalRecordApi.createOutpatientMedicalRecord(data)
      message.success(t('common.createSuccess'))
    } else {
      await OutpatientMedicalRecordApi.updateOutpatientMedicalRecord(data)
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
    medicalRecordId: undefined,
    registrationId: undefined,
    patientId: undefined,
    doctorId: undefined,
    mainComplaint: undefined,
    presentIllness: undefined,
    pastIllness: undefined,
    physicalExamination: undefined,
    diagnosisResult: undefined,
    diagnosisCode: undefined,
    treatmentSuggest: undefined,
    revisitTime: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>