<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="患者姓名" prop="patientName">
        <el-input v-model="formData.patientName" placeholder="请输入患者姓名" />
      </el-form-item>
      <el-form-item label="性别 0女 1男 2未知" prop="gender">
        <el-select v-model="formData.gender" placeholder="请选择性别" class="w-1/1">
          <el-option label="女" :value="0" />
          <el-option label="男" :value="1" />
          <el-option label="未知" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="年龄" prop="age">
        <el-input v-model="formData.age" placeholder="请输入年龄" />
      </el-form-item>
      <el-form-item label="身份证号 加密存储" prop="idCard">
        <el-input v-model="formData.idCard" placeholder="请输入身份证号 加密存储" />
      </el-form-item>
      <el-form-item label="手机号 加密存储" prop="phone">
        <el-input v-model="formData.phone" placeholder="请输入手机号 加密存储" />
      </el-form-item>
      <el-form-item label="家庭住址" prop="address">
        <el-input v-model="formData.address" placeholder="请输入家庭住址" />
      </el-form-item>
      <el-form-item label="过敏史" prop="allergyHistory">
        <el-input v-model="formData.allergyHistory" placeholder="请输入过敏史" />
      </el-form-item>
      <el-form-item label="既往病史" prop="pastMedicalHistory">
        <el-input v-model="formData.pastMedicalHistory" placeholder="请输入既往病史" />
      </el-form-item>
      <el-form-item label="患者类型 0普通 1慢病 2高危" prop="patientType">
        <el-select v-model="formData.patientType" placeholder="请选择患者类型 0普通 1慢病 2高危">
          <el-option label="普通" :value="0" />
          <el-option label="慢病" :value="1" />
          <el-option label="高危" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态 0正常 1注销" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">正常</el-radio>
          <el-radio :value="1">注销</el-radio>
        </el-radio-group>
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
import { PatientApi, Patient } from '@/api/hospital/patient'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 患者信息 表单 */
defineOptions({ name: 'PatientForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
type PatientFormData = Partial<Patient>
const formData = ref<PatientFormData>({
  patientId: undefined,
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
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  patientName: [{ required: true, message: '患者姓名不能为空', trigger: 'blur' }],
  gender: [{ required: true, message: '性别不能为空', trigger: 'change' }],
  age: [{ required: true, message: '年龄不能为空', trigger: 'blur' }],
  idCard: [{ required: true, message: '身份证号 加密存储不能为空', trigger: 'blur' }],
  phone: [{ required: true, message: '手机号 加密存储不能为空', trigger: 'blur' }],
  patientType: [{ required: true, message: '患者类型 0普通 1慢病 2高危不能为空', trigger: 'change' }],
  status: [{ required: true, message: '状态 0正常 1注销不能为空', trigger: 'blur' }],
  createBy: [{ required: true, message: '创建者不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref

/** 打开弹窗 */
const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = t('action.' + type)
  formType.value = type
  resetForm()
  // 新增时，自动填充创建者为当前登录用户
  if (type === 'create') {
    formData.value.createBy = userStore.getUser.nickname || 'admin'
  }
  // 修改时，设置数据
  if (id) {
    formLoading.value = true
    try {
      formData.value = await PatientApi.getPatient(id)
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
    const data = formData.value as unknown as Patient
    if (formType.value === 'create') {
      await PatientApi.createPatient(data)
      message.success(t('common.createSuccess'))
    } else {
      await PatientApi.updatePatient(data)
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
    patientId: undefined,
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
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>
