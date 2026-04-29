<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="供应商名称" prop="supplierName">
        <el-input v-model="formData.supplierName" placeholder="请输入供应商名称" />
      </el-form-item>
      <el-form-item label="联系人" prop="contactPerson">
        <el-input v-model="formData.contactPerson" placeholder="请输入联系人" />
      </el-form-item>
      <el-form-item label="联系电话" prop="phone">
        <el-input v-model="formData.phone" placeholder="请输入联系电话" />
      </el-form-item>
      <el-form-item label="供应商地址" prop="address">
        <el-input v-model="formData.address" placeholder="请输入供应商地址" />
      </el-form-item>
      <el-form-item label="资质证书路径" prop="qualification">
        <el-input v-model="formData.qualification" placeholder="请输入资质证书路径" />
      </el-form-item>
      <el-form-item label="资质有效期" prop="qualificationExpire">
        <el-input v-model="formData.qualificationExpire" placeholder="请输入资质有效期" />
      </el-form-item>
      <el-form-item label="信用等级 0一般 1良好 2优秀" prop="creditRating">
        <el-input v-model="formData.creditRating" placeholder="请输入信用等级 0一般 1良好 2优秀" />
      </el-form-item>
      <el-form-item label="状态 0正常 1暂停 2终止" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">正常</el-radio>
          <el-radio :value="1">暂停</el-radio>
          <el-radio :value="2">终止</el-radio>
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
import { SupplierApi, Supplier } from '@/api/hospital/supplier'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 供应商 表单 */
defineOptions({ name: 'SupplierForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
type SupplierFormData = Record<string, any>
const formData = ref<SupplierFormData>({
  supplierId: undefined,
  supplierName: undefined,
  contactPerson: undefined,
  phone: undefined,
  address: undefined,
  qualification: undefined,
  qualificationExpire: undefined,
  creditRating: undefined,
  status: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  supplierName: [{ required: true, message: '供应商名称不能为空', trigger: 'blur' }],
  contactPerson: [{ required: true, message: '联系人不能为空', trigger: 'blur' }],
  phone: [{ required: true, message: '联系电话不能为空', trigger: 'blur' }],
  address: [{ required: true, message: '供应商地址不能为空', trigger: 'blur' }],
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
      formData.value = await SupplierApi.getSupplier(id)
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
    const data = formData.value as unknown as Supplier
    if (formType.value === 'create') {
      await SupplierApi.createSupplier(data)
      message.success(t('common.createSuccess'))
    } else {
      await SupplierApi.updateSupplier(data)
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
    supplierId: undefined,
    supplierName: undefined,
    contactPerson: undefined,
    phone: undefined,
    address: undefined,
    qualification: undefined,
    qualificationExpire: undefined,
    creditRating: undefined,
    status: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>
