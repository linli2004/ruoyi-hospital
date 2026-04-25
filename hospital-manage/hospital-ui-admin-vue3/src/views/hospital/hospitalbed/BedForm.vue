<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="科室ID" prop="deptId">
        <el-input v-model="formData.deptId" placeholder="请输入科室ID" />
      </el-form-item>
      <el-form-item label="病床编号" prop="bedNo">
        <el-input v-model="formData.bedNo" placeholder="请输入病床编号" />
      </el-form-item>
      <el-form-item label="病床类型 0普通 1重症 2VIP" prop="bedType">
        <el-select v-model="formData.bedType" placeholder="请选择病床类型 0普通 1重症 2VIP">
          <el-option label="普通" :value="0" />
          <el-option label="重症" :value="1" />
          <el-option label="VIP" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="病床单价 每日" prop="bedPrice">
        <el-input v-model="formData.bedPrice" placeholder="请输入病床单价 每日" />
      </el-form-item>
      <el-form-item label="状态 0空闲 1占用 2消毒 3维修" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">空闲</el-radio>
          <el-radio :value="1">占用</el-radio>
          <el-radio :value="2">消毒</el-radio>
          <el-radio :value="3">维修</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="当前患者ID" prop="currentPatientId">
        <el-input v-model="formData.currentPatientId" placeholder="请输入当前患者ID" />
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
import { BedApi, Bed } from '@/api/hospital/hospitalbed'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 病床 表单 */
defineOptions({ name: 'BedForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  bedId: undefined,
  deptId: undefined,
  bedNo: undefined,
  bedType: undefined,
  bedPrice: undefined,
  status: undefined,
  currentPatientId: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  deptId: [{ required: true, message: '科室ID不能为空', trigger: 'blur' }],
  bedNo: [{ required: true, message: '病床编号不能为空', trigger: 'blur' }],
  bedType: [{ required: true, message: '病床类型 0普通 1重症 2VIP不能为空', trigger: 'change' }],
  bedPrice: [{ required: true, message: '病床单价 每日不能为空', trigger: 'blur' }],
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
      formData.value = await BedApi.getBed(id)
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
    const data = formData.value as unknown as Bed
    if (formType.value === 'create') {
      await BedApi.createBed(data)
      message.success(t('common.createSuccess'))
    } else {
      await BedApi.updateBed(data)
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
    bedId: undefined,
    deptId: undefined,
    bedNo: undefined,
    bedType: undefined,
    bedPrice: undefined,
    status: undefined,
    currentPatientId: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>