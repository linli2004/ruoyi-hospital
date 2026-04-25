<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="药品编号" prop="drugNo">
        <el-input v-model="formData.drugNo" placeholder="请输入药品编号" />
      </el-form-item>
      <el-form-item label="药品名称" prop="drugName">
        <el-input v-model="formData.drugName" placeholder="请输入药品名称" />
      </el-form-item>
      <el-form-item label="药品规格" prop="specification">
        <el-input v-model="formData.specification" placeholder="请输入药品规格" />
      </el-form-item>
      <el-form-item label="生产厂家" prop="manufacturer">
        <el-input v-model="formData.manufacturer" placeholder="请输入生产厂家" />
      </el-form-item>
      <el-form-item label="剂型" prop="dosageForm">
        <el-input v-model="formData.dosageForm" placeholder="请输入剂型" />
      </el-form-item>
      <el-form-item label="药品类别" prop="drugType">
        <el-select v-model="formData.drugType" placeholder="请选择药品类别">
          <el-option label="西药" value="西药" />
          <el-option label="中成药" value="中成药" />
          <el-option label="中药材" value="中药材" />
          <el-option label="医用耗材" value="医用耗材" />
        </el-select>
      </el-form-item>
      <el-form-item label="单位" prop="unit">
        <el-input v-model="formData.unit" placeholder="请输入单位" />
      </el-form-item>
      <el-form-item label="单价" prop="unitPrice">
        <el-input v-model="formData.unitPrice" placeholder="请输入单价" />
      </el-form-item>
      <el-form-item label="库存数量" prop="stock">
        <el-input v-model="formData.stock" placeholder="请输入库存数量" />
      </el-form-item>
      <el-form-item label="库存预警阈值" prop="warningStock">
        <el-input v-model="formData.warningStock" placeholder="请输入库存预警阈值" />
      </el-form-item>
      <el-form-item label="有效期" prop="expireDate">
        <el-date-picker
          v-model="formData.expireDate"
          type="date"
          value-format="x"
          placeholder="选择有效期"
        />
      </el-form-item>
      <el-form-item label="过敏提示" prop="allergyTips">
        <el-input v-model="formData.allergyTips" placeholder="请输入过敏提示" />
      </el-form-item>
      <el-form-item label="状态 0正常 1下架 2过期" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">正常</el-radio>
          <el-radio :value="1">下架</el-radio>
          <el-radio :value="2">过期</el-radio>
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
import { DrugApi, Drug } from '@/api/hospital/drug'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 药品 表单 */
defineOptions({ name: 'DrugForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
type DrugFormData = Record<string, any>
const formData = ref<DrugFormData>({
  drugId: undefined,
  drugNo: undefined,
  drugName: undefined,
  specification: undefined,
  manufacturer: undefined,
  dosageForm: undefined,
  drugType: undefined,
  unit: undefined,
  unitPrice: undefined,
  stock: undefined,
  warningStock: undefined,
  expireDate: undefined,
  allergyTips: undefined,
  status: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  drugNo: [{ required: true, message: '药品编号不能为空', trigger: 'blur' }],
  drugName: [{ required: true, message: '药品名称不能为空', trigger: 'blur' }],
  specification: [{ required: true, message: '药品规格不能为空', trigger: 'blur' }],
  manufacturer: [{ required: true, message: '生产厂家不能为空', trigger: 'blur' }],
  dosageForm: [{ required: true, message: '剂型不能为空', trigger: 'blur' }],
  drugType: [{ required: true, message: '药品类别不能为空', trigger: 'change' }],
  unit: [{ required: true, message: '单位不能为空', trigger: 'blur' }],
  unitPrice: [{ required: true, message: '单价不能为空', trigger: 'blur' }],
  stock: [{ required: true, message: '库存数量不能为空', trigger: 'blur' }],
  warningStock: [{ required: true, message: '库存预警阈值不能为空', trigger: 'blur' }],
  expireDate: [{ required: true, message: '有效期不能为空', trigger: 'blur' }],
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
      formData.value = await DrugApi.getDrug(id)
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
    const data = formData.value as unknown as Drug
    if (formType.value === 'create') {
      await DrugApi.createDrug(data)
      message.success(t('common.createSuccess'))
    } else {
      await DrugApi.updateDrug(data)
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
    drugId: undefined,
    drugNo: undefined,
    drugName: undefined,
    specification: undefined,
    manufacturer: undefined,
    dosageForm: undefined,
    drugType: undefined,
    unit: undefined,
    unitPrice: undefined,
    stock: undefined,
    warningStock: undefined,
    expireDate: undefined,
    allergyTips: undefined,
    status: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>
