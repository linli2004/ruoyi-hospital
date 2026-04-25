<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="报废单号" prop="scrapNo">
        <el-input v-model="formData.scrapNo" placeholder="请输入报废单号" />
      </el-form-item>
      <el-form-item label="药品ID" prop="drugId">
        <el-input v-model="formData.drugId" placeholder="请输入药品ID" />
      </el-form-item>
      <el-form-item label="报废数量" prop="quantity">
        <el-input v-model="formData.quantity" placeholder="请输入报废数量" />
      </el-form-item>
      <el-form-item label="报废原因" prop="scrapReason">
        <el-input v-model="formData.scrapReason" placeholder="请输入报废原因" />
      </el-form-item>
      <el-form-item label="报废时间" prop="scrapTime">
        <el-date-picker
          v-model="formData.scrapTime"
          type="date"
          value-format="x"
          placeholder="选择报废时间"
        />
      </el-form-item>
      <el-form-item label="报废人员ID" prop="scrapUserId">
        <el-input v-model="formData.scrapUserId" placeholder="请输入报废人员ID" />
      </el-form-item>
      <el-form-item label="审批人员ID" prop="approveUserId">
        <el-input v-model="formData.approveUserId" placeholder="请输入审批人员ID" />
      </el-form-item>
      <el-form-item label="审批时间" prop="approveTime">
        <el-date-picker
          v-model="formData.approveTime"
          type="date"
          value-format="x"
          placeholder="选择审批时间"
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
import { DrugScrapApi, DrugScrap } from '@/api/hospital/drugscrap'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 药品报废 表单 */
defineOptions({ name: 'DrugScrapForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  scrapId: undefined,
  scrapNo: undefined,
  drugId: undefined,
  quantity: undefined,
  scrapReason: undefined,
  scrapTime: undefined,
  scrapUserId: undefined,
  approveUserId: undefined,
  approveTime: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  scrapNo: [{ required: true, message: '报废单号不能为空', trigger: 'blur' }],
  drugId: [{ required: true, message: '药品ID不能为空', trigger: 'blur' }],
  quantity: [{ required: true, message: '报废数量不能为空', trigger: 'blur' }],
  scrapReason: [{ required: true, message: '报废原因不能为空', trigger: 'blur' }],
  scrapTime: [{ required: true, message: '报废时间不能为空', trigger: 'blur' }],
  scrapUserId: [{ required: true, message: '报废人员ID不能为空', trigger: 'blur' }],
  approveUserId: [{ required: true, message: '审批人员ID不能为空', trigger: 'blur' }],
  approveTime: [{ required: true, message: '审批时间不能为空', trigger: 'blur' }],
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
      formData.value = await DrugScrapApi.getDrugScrap(id)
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
    const data = formData.value as unknown as DrugScrap
    if (formType.value === 'create') {
      await DrugScrapApi.createDrugScrap(data)
      message.success(t('common.createSuccess'))
    } else {
      await DrugScrapApi.updateDrugScrap(data)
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
    scrapId: undefined,
    scrapNo: undefined,
    drugId: undefined,
    quantity: undefined,
    scrapReason: undefined,
    scrapTime: undefined,
    scrapUserId: undefined,
    approveUserId: undefined,
    approveTime: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>