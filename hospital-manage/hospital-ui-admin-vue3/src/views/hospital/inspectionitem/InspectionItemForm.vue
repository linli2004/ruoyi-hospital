<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="检验项目编号" prop="itemNo">
        <el-input v-model="formData.itemNo" placeholder="请输入检验项目编号" />
      </el-form-item>
      <el-form-item label="检验项目名称" prop="itemName">
        <el-input v-model="formData.itemName" placeholder="请输入检验项目名称" />
      </el-form-item>
      <el-form-item label="检验类型" prop="itemType">
        <el-select v-model="formData.itemType" placeholder="请选择检验类型">
          <el-option label="常规检验" value="常规检验" />
          <el-option label="生化检验" value="生化检验" />
          <el-option label="免疫检验" value="免疫检验" />
          <el-option label="病理检验" value="病理检验" />
        </el-select>
      </el-form-item>
      <el-form-item label="检验费用" prop="itemPrice">
        <el-input v-model="formData.itemPrice" placeholder="请输入检验费用" />
      </el-form-item>
      <el-form-item label="检验项目描述" prop="itemDesc">
        <el-input v-model="formData.itemDesc" placeholder="请输入检验项目描述" />
      </el-form-item>
      <el-form-item label="状态 0启用 1禁用" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">启用</el-radio>
          <el-radio :value="1">禁用</el-radio>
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
import { InspectionItemApi, InspectionItem } from '@/api/hospital/inspectionitem'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 检验项目 表单 */
defineOptions({ name: 'InspectionItemForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  itemId: undefined,
  itemNo: undefined,
  itemName: undefined,
  itemType: undefined,
  itemPrice: undefined,
  itemDesc: undefined,
  status: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  itemNo: [{ required: true, message: '检验项目编号不能为空', trigger: 'blur' }],
  itemName: [{ required: true, message: '检验项目名称不能为空', trigger: 'blur' }],
  itemType: [{ required: true, message: '检验类型不能为空', trigger: 'change' }],
  itemPrice: [{ required: true, message: '检验费用不能为空', trigger: 'blur' }],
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
      formData.value = await InspectionItemApi.getInspectionItem(id)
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
    const data = formData.value as unknown as InspectionItem
    if (formType.value === 'create') {
      await InspectionItemApi.createInspectionItem(data)
      message.success(t('common.createSuccess'))
    } else {
      await InspectionItemApi.updateInspectionItem(data)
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
    itemNo: undefined,
    itemName: undefined,
    itemType: undefined,
    itemPrice: undefined,
    itemDesc: undefined,
    status: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>