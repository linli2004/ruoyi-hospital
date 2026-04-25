<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="出库单号" prop="outboundNo">
        <el-input v-model="formData.outboundNo" placeholder="请输入出库单号" />
      </el-form-item>
      <el-form-item label="药品ID" prop="drugId">
        <el-input v-model="formData.drugId" placeholder="请输入药品ID" />
      </el-form-item>
      <el-form-item label="出库类型 0门诊 1住院 2报废 3调拨" prop="outboundType">
        <el-select v-model="formData.outboundType" placeholder="请选择出库类型 0门诊 1住院 2报废 3调拨">
          <el-option label="门诊" :value="0" />
          <el-option label="住院" :value="1" />
          <el-option label="报废" :value="2" />
          <el-option label="调拨" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="关联ID" prop="relatedId">
        <el-input v-model="formData.relatedId" placeholder="请输入关联ID" />
      </el-form-item>
      <el-form-item label="出库数量" prop="quantity">
        <el-input v-model="formData.quantity" placeholder="请输入出库数量" />
      </el-form-item>
      <el-form-item label="出库单价" prop="unitPrice">
        <el-input v-model="formData.unitPrice" placeholder="请输入出库单价" />
      </el-form-item>
      <el-form-item label="出库总金额" prop="totalPrice">
        <el-input v-model="formData.totalPrice" placeholder="请输入出库总金额" />
      </el-form-item>
      <el-form-item label="出库时间" prop="outboundTime">
        <el-date-picker
          v-model="formData.outboundTime"
          type="date"
          value-format="x"
          placeholder="选择出库时间"
        />
      </el-form-item>
      <el-form-item label="出库人员ID" prop="outboundUserId">
        <el-input v-model="formData.outboundUserId" placeholder="请输入出库人员ID" />
      </el-form-item>
      <el-form-item label="接收人员ID" prop="receiveUserId">
        <el-input v-model="formData.receiveUserId" placeholder="请输入接收人员ID" />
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
import { DrugOutboundApi, DrugOutbound } from '@/api/hospital/drugoutbound'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 药品出库 表单 */
defineOptions({ name: 'DrugOutboundForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  outboundId: undefined,
  outboundNo: undefined,
  drugId: undefined,
  outboundType: undefined,
  relatedId: undefined,
  quantity: undefined,
  unitPrice: undefined,
  totalPrice: undefined,
  outboundTime: undefined,
  outboundUserId: undefined,
  receiveUserId: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  outboundNo: [{ required: true, message: '出库单号不能为空', trigger: 'blur' }],
  drugId: [{ required: true, message: '药品ID不能为空', trigger: 'blur' }],
  outboundType: [{ required: true, message: '出库类型 0门诊 1住院 2报废 3调拨不能为空', trigger: 'change' }],
  relatedId: [{ required: true, message: '关联ID不能为空', trigger: 'blur' }],
  quantity: [{ required: true, message: '出库数量不能为空', trigger: 'blur' }],
  unitPrice: [{ required: true, message: '出库单价不能为空', trigger: 'blur' }],
  totalPrice: [{ required: true, message: '出库总金额不能为空', trigger: 'blur' }],
  outboundTime: [{ required: true, message: '出库时间不能为空', trigger: 'blur' }],
  outboundUserId: [{ required: true, message: '出库人员ID不能为空', trigger: 'blur' }],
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
      formData.value = await DrugOutboundApi.getDrugOutbound(id)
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
    const data = formData.value as unknown as DrugOutbound
    if (formType.value === 'create') {
      await DrugOutboundApi.createDrugOutbound(data)
      message.success(t('common.createSuccess'))
    } else {
      await DrugOutboundApi.updateDrugOutbound(data)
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
    outboundId: undefined,
    outboundNo: undefined,
    drugId: undefined,
    outboundType: undefined,
    relatedId: undefined,
    quantity: undefined,
    unitPrice: undefined,
    totalPrice: undefined,
    outboundTime: undefined,
    outboundUserId: undefined,
    receiveUserId: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>