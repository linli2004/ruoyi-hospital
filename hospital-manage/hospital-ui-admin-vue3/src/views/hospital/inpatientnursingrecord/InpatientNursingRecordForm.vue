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
      <el-form-item label="护理人员ID" prop="nurseId">
        <el-input v-model="formData.nurseId" placeholder="请输入护理人员ID" />
      </el-form-item>
      <el-form-item label="记录时间" prop="recordTime">
        <el-date-picker
          v-model="formData.recordTime"
          type="date"
          value-format="x"
          placeholder="选择记录时间"
        />
      </el-form-item>
      <el-form-item label="体温 ℃" prop="temperature">
        <el-input v-model="formData.temperature" placeholder="请输入体温 ℃" />
      </el-form-item>
      <el-form-item label="血压" prop="bloodPressure">
        <el-input v-model="formData.bloodPressure" placeholder="请输入血压" />
      </el-form-item>
      <el-form-item label="心率 次/分" prop="heartRate">
        <el-input v-model="formData.heartRate" placeholder="请输入心率 次/分" />
      </el-form-item>
      <el-form-item label="呼吸频率 次/分" prop="respiratoryRate">
        <el-input v-model="formData.respiratoryRate" placeholder="请输入呼吸频率 次/分" />
      </el-form-item>
      <el-form-item label="护理内容" prop="nursingContent">
        <Editor v-model="formData.nursingContent" height="150px" />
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
import { InpatientNursingRecordApi, InpatientNursingRecord } from '@/api/hospital/inpatientnursingrecord'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 住院护理记录 表单 */
defineOptions({ name: 'InpatientNursingRecordForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  nursingId: undefined,
  inpatientId: undefined,
  patientId: undefined,
  nurseId: undefined,
  recordTime: undefined,
  temperature: undefined,
  bloodPressure: undefined,
  heartRate: undefined,
  respiratoryRate: undefined,
  nursingContent: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  inpatientId: [{ required: true, message: '住院ID不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  nurseId: [{ required: true, message: '护理人员ID不能为空', trigger: 'blur' }],
  recordTime: [{ required: true, message: '记录时间不能为空', trigger: 'blur' }],
  temperature: [{ required: true, message: '体温 ℃不能为空', trigger: 'blur' }],
  bloodPressure: [{ required: true, message: '血压不能为空', trigger: 'blur' }],
  heartRate: [{ required: true, message: '心率 次/分不能为空', trigger: 'blur' }],
  respiratoryRate: [{ required: true, message: '呼吸频率 次/分不能为空', trigger: 'blur' }],
  nursingContent: [{ required: true, message: '护理内容不能为空', trigger: 'blur' }],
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
      formData.value = await InpatientNursingRecordApi.getInpatientNursingRecord(id)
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
    const data = formData.value as unknown as InpatientNursingRecord
    if (formType.value === 'create') {
      await InpatientNursingRecordApi.createInpatientNursingRecord(data)
      message.success(t('common.createSuccess'))
    } else {
      await InpatientNursingRecordApi.updateInpatientNursingRecord(data)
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
    nursingId: undefined,
    inpatientId: undefined,
    patientId: undefined,
    nurseId: undefined,
    recordTime: undefined,
    temperature: undefined,
    bloodPressure: undefined,
    heartRate: undefined,
    respiratoryRate: undefined,
    nursingContent: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>