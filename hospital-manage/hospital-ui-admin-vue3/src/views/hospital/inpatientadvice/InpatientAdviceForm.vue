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
      <el-form-item label="开嘱医生ID" prop="doctorId">
        <el-input v-model="formData.doctorId" placeholder="请输入开嘱医生ID" />
      </el-form-item>
      <el-form-item label="医嘱编号" prop="adviceNo">
        <el-input v-model="formData.adviceNo" placeholder="请输入医嘱编号" />
      </el-form-item>
      <el-form-item label="医嘱类型 0长期 1临时" prop="adviceType">
        <el-select v-model="formData.adviceType" placeholder="请选择医嘱类型 0长期 1临时">
          <el-option label="长期" :value="0" />
          <el-option label="临时" :value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="医嘱内容" prop="adviceContent">
        <Editor v-model="formData.adviceContent" height="150px" />
      </el-form-item>
      <el-form-item label="开始时间" prop="startTime">
        <el-date-picker
          v-model="formData.startTime"
          type="date"
          value-format="x"
          placeholder="选择开始时间"
        />
      </el-form-item>
      <el-form-item label="结束时间" prop="endTime">
        <el-date-picker
          v-model="formData.endTime"
          type="date"
          value-format="x"
          placeholder="选择结束时间"
        />
      </el-form-item>
      <el-form-item label="状态 0待执行 1执行中 2终止 3作废" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">待执行</el-radio>
          <el-radio :value="1">执行中</el-radio>
          <el-radio :value="2">终止</el-radio>
          <el-radio :value="3">作废</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="执行护士ID" prop="executeUserId">
        <el-input v-model="formData.executeUserId" placeholder="请输入执行护士ID" />
      </el-form-item>
      <el-form-item label="执行时间" prop="executeTime">
        <el-date-picker
          v-model="formData.executeTime"
          type="date"
          value-format="x"
          placeholder="选择执行时间"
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
import { InpatientAdviceApi, InpatientAdvice } from '@/api/hospital/inpatientadvice'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 住院医嘱 表单 */
defineOptions({ name: 'InpatientAdviceForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  adviceId: undefined,
  inpatientId: undefined,
  patientId: undefined,
  doctorId: undefined,
  adviceNo: undefined,
  adviceType: undefined,
  adviceContent: undefined,
  startTime: undefined,
  endTime: undefined,
  status: undefined,
  executeUserId: undefined,
  executeTime: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  inpatientId: [{ required: true, message: '住院ID不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  doctorId: [{ required: true, message: '开嘱医生ID不能为空', trigger: 'blur' }],
  adviceNo: [{ required: true, message: '医嘱编号不能为空', trigger: 'blur' }],
  adviceType: [{ required: true, message: '医嘱类型 0长期 1临时不能为空', trigger: 'change' }],
  adviceContent: [{ required: true, message: '医嘱内容不能为空', trigger: 'blur' }],
  startTime: [{ required: true, message: '开始时间不能为空', trigger: 'blur' }],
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
      formData.value = await InpatientAdviceApi.getInpatientAdvice(id)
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
    const data = formData.value as unknown as InpatientAdvice
    if (formType.value === 'create') {
      await InpatientAdviceApi.createInpatientAdvice(data)
      message.success(t('common.createSuccess'))
    } else {
      await InpatientAdviceApi.updateInpatientAdvice(data)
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
    adviceId: undefined,
    inpatientId: undefined,
    patientId: undefined,
    doctorId: undefined,
    adviceNo: undefined,
    adviceType: undefined,
    adviceContent: undefined,
    startTime: undefined,
    endTime: undefined,
    status: undefined,
    executeUserId: undefined,
    executeTime: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>