<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="入库单号" prop="inboundNo">
        <el-input v-model="formData.inboundNo" placeholder="请输入入库单号" />
      </el-form-item>
      <el-form-item label="药品ID" prop="drugId">
        <el-input v-model="formData.drugId" placeholder="请输入药品ID" />
      </el-form-item>
      <el-form-item label="供应商ID" prop="supplierId">
        <el-input v-model="formData.supplierId" placeholder="请输入供应商ID" />
      </el-form-item>
      <el-form-item label="入库数量" prop="quantity">
        <el-input v-model="formData.quantity" placeholder="请输入入库数量" />
      </el-form-item>
      <el-form-item label="入库单价" prop="unitPrice">
        <el-input v-model="formData.unitPrice" placeholder="请输入入库单价" />
      </el-form-item>
      <el-form-item label="入库总金额" prop="totalPrice">
        <el-input v-model="formData.totalPrice" placeholder="请输入入库总金额" />
      </el-form-item>
      <el-form-item label="入库时间" prop="inboundTime">
        <el-date-picker
          v-model="formData.inboundTime"
          type="date"
          value-format="x"
          placeholder="选择入库时间"
        />
      </el-form-item>
      <el-form-item label="药品有效期" prop="expireDate">
        <el-date-picker
          v-model="formData.expireDate"
          type="date"
          value-format="x"
          placeholder="选择药品有效期"
        />
      </el-form-item>
      <el-form-item label="入库人员ID" prop="inboundUserId">
        <el-input v-model="formData.inboundUserId" placeholder="请输入入库人员ID" />
      </el-form-item>
      <el-form-item label="审核人员ID" prop="checkUserId">
        <el-input v-model="formData.checkUserId" placeholder="请输入审核人员ID" />
      </el-form-item>
      <el-form-item label="审核时间" prop="checkTime">
        <el-date-picker
          v-model="formData.checkTime"
          type="date"
          value-format="x"
          placeholder="选择审核时间"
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
import { DrugInboundApi, DrugInbound } from '@/api/hospital/druginbound'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 药品入库 表单 */
defineOptions({ name: 'DrugInboundForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  inboundId: undefined,
  inboundNo: undefined,
  drugId: undefined,
  supplierId: undefined,
  quantity: undefined,
  unitPrice: undefined,
  totalPrice: undefined,
  inboundTime: undefined,
  expireDate: undefined,
  inboundUserId: undefined,
  checkUserId: undefined,
  checkTime: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  inboundNo: [{ required: true, message: '入库单号不能为空', trigger: 'blur' }],
  drugId: [{ required: true, message: '药品ID不能为空', trigger: 'blur' }],
  supplierId: [{ required: true, message: '供应商ID不能为空', trigger: 'blur' }],
  quantity: [{ required: true, message: '入库数量不能为空', trigger: 'blur' }],
  unitPrice: [{ required: true, message: '入库单价不能为空', trigger: 'blur' }],
  totalPrice: [{ required: true, message: '入库总金额不能为空', trigger: 'blur' }],
  inboundTime: [{ required: true, message: '入库时间不能为空', trigger: 'blur' }],
  expireDate: [{ required: true, message: '药品有效期不能为空', trigger: 'blur' }],
  inboundUserId: [{ required: true, message: '入库人员ID不能为空', trigger: 'blur' }],
  checkUserId: [{ required: true, message: '审核人员ID不能为空', trigger: 'blur' }],
  checkTime: [{ required: true, message: '审核时间不能为空', trigger: 'blur' }],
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
      formData.value = await DrugInboundApi.getDrugInbound(id)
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
    const data = formData.value as unknown as DrugInbound
    if (formType.value === 'create') {
      await DrugInboundApi.createDrugInbound(data)
      message.success(t('common.createSuccess'))
    } else {
      await DrugInboundApi.updateDrugInbound(data)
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
    inboundId: undefined,
    inboundNo: undefined,
    drugId: undefined,
    supplierId: undefined,
    quantity: undefined,
    unitPrice: undefined,
    totalPrice: undefined,
    inboundTime: undefined,
    expireDate: undefined,
    inboundUserId: undefined,
    checkUserId: undefined,
    checkTime: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>