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
      <el-form-item label="随访时间" prop="followTime">
        <el-date-picker
          v-model="formData.followTime"
          type="date"
          value-format="x"
          placeholder="选择随访时间"
        />
      </el-form-item>
      <el-form-item label="随访类型 0电话 1上门 2线上" prop="followType">
        <el-select v-model="formData.followType" placeholder="请选择随访类型 0电话 1上门 2线上">
          <el-option label="电话" :value="0" />
          <el-option label="上门" :value="1" />
          <el-option label="线上" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="随访内容" prop="followContent">
        <Editor v-model="formData.followContent" height="150px" />
      </el-form-item>
      <el-form-item label="下次随访时间" prop="nextFollowTime">
        <el-date-picker
          v-model="formData.nextFollowTime"
          type="date"
          value-format="x"
          placeholder="选择下次随访时间"
        />
      </el-form-item>
      <el-form-item label="随访人员ID" prop="followUserId">
        <el-input v-model="formData.followUserId" placeholder="请输入随访人员ID" />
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
import { PatientFollowApi, PatientFollow } from '@/api/hospital/patientfollow'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 患者随访 表单 */
defineOptions({ name: 'PatientFollowForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  followId: undefined,
  patientId: undefined,
  followTime: undefined,
  followType: undefined,
  followContent: undefined,
  nextFollowTime: undefined,
  followUserId: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  followTime: [{ required: true, message: '随访时间不能为空', trigger: 'blur' }],
  followType: [{ required: true, message: '随访类型 0电话 1上门 2线上不能为空', trigger: 'change' }],
  followContent: [{ required: true, message: '随访内容不能为空', trigger: 'blur' }],
  followUserId: [{ required: true, message: '随访人员ID不能为空', trigger: 'blur' }],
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
      formData.value = await PatientFollowApi.getPatientFollow(id)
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
    const data = formData.value as unknown as PatientFollow
    if (formType.value === 'create') {
      await PatientFollowApi.createPatientFollow(data)
      message.success(t('common.createSuccess'))
    } else {
      await PatientFollowApi.updatePatientFollow(data)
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
    followId: undefined,
    patientId: undefined,
    followTime: undefined,
    followType: undefined,
    followContent: undefined,
    nextFollowTime: undefined,
    followUserId: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>