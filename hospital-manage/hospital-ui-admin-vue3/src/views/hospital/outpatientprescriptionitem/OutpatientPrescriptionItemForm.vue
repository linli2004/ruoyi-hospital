<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="处方ID" prop="prescriptionId">
        <el-input v-model="formData.prescriptionId" placeholder="请输入处方ID" />
      </el-form-item>
      <el-form-item label="药品ID" prop="drugId">
        <el-input v-model="formData.drugId" placeholder="请输入药品ID" />
      </el-form-item>
      <el-form-item label="药品名称" prop="drugName">
        <el-input v-model="formData.drugName" placeholder="请输入药品名称" />
      </el-form-item>
      <el-form-item label="药品规格" prop="specification">
        <el-input v-model="formData.specification" placeholder="请输入药品规格" />
      </el-form-item>
      <el-form-item label="剂量" prop="dosage">
        <el-input v-model="formData.dosage" placeholder="请输入剂量" />
      </el-form-item>
      <el-form-item label="剂量单位" prop="dosageUnit">
        <el-input v-model="formData.dosageUnit" placeholder="请输入剂量单位" />
      </el-form-item>
      <el-form-item label="用法" prop="usage">
        <el-input v-model="formData.usage" placeholder="请输入用法" />
      </el-form-item>
      <el-form-item label="用药频率" prop="usageFrequency">
        <el-input v-model="formData.usageFrequency" placeholder="请输入用药频率" />
      </el-form-item>
      <el-form-item label="疗程 天" prop="course">
        <el-input v-model="formData.course" placeholder="请输入疗程 天" />
      </el-form-item>
      <el-form-item label="药品数量" prop="quantity">
        <el-input v-model="formData.quantity" placeholder="请输入药品数量" />
      </el-form-item>
      <el-form-item label="药品单价" prop="unitPrice">
        <el-input v-model="formData.unitPrice" placeholder="请输入药品单价" />
      </el-form-item>
      <el-form-item label="明细总金额" prop="totalPrice">
        <el-input v-model="formData.totalPrice" placeholder="请输入明细总金额" />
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
import { OutpatientPrescriptionItemApi, OutpatientPrescriptionItem } from '@/api/hospital/outpatientprescriptionitem'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 处方明细 表单 */
defineOptions({ name: 'OutpatientPrescriptionItemForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  itemId: undefined,
  prescriptionId: undefined,
  drugId: undefined,
  drugName: undefined,
  specification: undefined,
  dosage: undefined,
  dosageUnit: undefined,
  usage: undefined,
  usageFrequency: undefined,
  course: undefined,
  quantity: undefined,
  unitPrice: undefined,
  totalPrice: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  prescriptionId: [{ required: true, message: '处方ID不能为空', trigger: 'blur' }],
  drugId: [{ required: true, message: '药品ID不能为空', trigger: 'blur' }],
  drugName: [{ required: true, message: '药品名称不能为空', trigger: 'blur' }],
  specification: [{ required: true, message: '药品规格不能为空', trigger: 'blur' }],
  dosage: [{ required: true, message: '剂量不能为空', trigger: 'blur' }],
  dosageUnit: [{ required: true, message: '剂量单位不能为空', trigger: 'blur' }],
  usage: [{ required: true, message: '用法不能为空', trigger: 'blur' }],
  usageFrequency: [{ required: true, message: '用药频率不能为空', trigger: 'blur' }],
  quantity: [{ required: true, message: '药品数量不能为空', trigger: 'blur' }],
  unitPrice: [{ required: true, message: '药品单价不能为空', trigger: 'blur' }],
  totalPrice: [{ required: true, message: '明细总金额不能为空', trigger: 'blur' }],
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
      formData.value = await OutpatientPrescriptionItemApi.getOutpatientPrescriptionItem(id)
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
    const data = formData.value as unknown as OutpatientPrescriptionItem
    if (formType.value === 'create') {
      await OutpatientPrescriptionItemApi.createOutpatientPrescriptionItem(data)
      message.success(t('common.createSuccess'))
    } else {
      await OutpatientPrescriptionItemApi.updateOutpatientPrescriptionItem(data)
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
    itemId: undefined,
    prescriptionId: undefined,
    drugId: undefined,
    drugName: undefined,
    specification: undefined,
    dosage: undefined,
    dosageUnit: undefined,
    usage: undefined,
    usageFrequency: undefined,
    course: undefined,
    quantity: undefined,
    unitPrice: undefined,
    totalPrice: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>