<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="申请单号" prop="applyNo">
        <el-input v-model="formData.applyNo" placeholder="请输入申请单号" />
      </el-form-item>
      <el-form-item label="患者ID" prop="patientId">
        <el-input v-model="formData.patientId" placeholder="请输入患者ID" />
      </el-form-item>
      <el-form-item label="关联ID 门诊/住院ID" prop="relatedId">
        <el-input v-model="formData.relatedId" placeholder="请输入关联ID 门诊/住院ID" />
      </el-form-item>
      <el-form-item label="申请类型 0门诊 1住院" prop="applyType">
        <el-select v-model="formData.applyType" placeholder="请选择申请类型 0门诊 1住院">
          <el-option label="门诊" :value="0" />
          <el-option label="住院" :value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="申请科室ID" prop="deptId">
        <el-input v-model="formData.deptId" placeholder="请输入申请科室ID" />
      </el-form-item>
      <el-form-item label="申请医生ID" prop="doctorId">
        <el-input v-model="formData.doctorId" placeholder="请输入申请医生ID" />
      </el-form-item>
      <el-form-item label="申请时间" prop="applyTime">
        <el-date-picker
          v-model="formData.applyTime"
          type="date"
          value-format="x"
          placeholder="选择申请时间"
        />
      </el-form-item>
      <el-form-item label="检验项目" prop="inspectionItems">
        <el-input v-model="formData.inspectionItems" placeholder="请输入检验项目" />
      </el-form-item>
      <el-form-item label="检验总费用" prop="totalPrice">
        <el-input v-model="formData.totalPrice" placeholder="请输入检验总费用" />
      </el-form-item>
      <el-form-item label="状态 0待检验 1检验中 2已完成 3取消" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="0">待检验</el-radio>
          <el-radio :value="1">检验中</el-radio>
          <el-radio :value="2">已完成</el-radio>
          <el-radio :value="3">取消</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="检验人员ID" prop="inspectionUserId">
        <el-input v-model="formData.inspectionUserId" placeholder="请输入检验人员ID" />
      </el-form-item>
      <el-form-item label="检验完成时间" prop="completeTime">
        <el-date-picker
          v-model="formData.completeTime"
          type="date"
          value-format="x"
          placeholder="选择检验完成时间"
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
import { InspectionApplyApi, InspectionApply } from '@/api/hospital/inspectionapply'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 检验申请 表单 */
defineOptions({ name: 'InspectionApplyForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  applyId: undefined,
  applyNo: undefined,
  patientId: undefined,
  relatedId: undefined,
  applyType: undefined,
  deptId: undefined,
  doctorId: undefined,
  applyTime: undefined,
  inspectionItems: undefined,
  totalPrice: undefined,
  status: undefined,
  inspectionUserId: undefined,
  completeTime: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  applyNo: [{ required: true, message: '申请单号不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  relatedId: [{ required: true, message: '关联ID 门诊/住院ID不能为空', trigger: 'blur' }],
  applyType: [{ required: true, message: '申请类型 0门诊 1住院不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '申请科室ID不能为空', trigger: 'blur' }],
  doctorId: [{ required: true, message: '申请医生ID不能为空', trigger: 'blur' }],
  applyTime: [{ required: true, message: '申请时间不能为空', trigger: 'blur' }],
  inspectionItems: [{ required: true, message: '检验项目不能为空', trigger: 'blur' }],
  totalPrice: [{ required: true, message: '检验总费用不能为空', trigger: 'blur' }],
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
      formData.value = await InspectionApplyApi.getInspectionApply(id)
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
    const data = formData.value as unknown as InspectionApply
    if (formType.value === 'create') {
      await InspectionApplyApi.createInspectionApply(data)
      message.success(t('common.createSuccess'))
    } else {
      await InspectionApplyApi.updateInspectionApply(data)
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
    applyId: undefined,
    applyNo: undefined,
    patientId: undefined,
    relatedId: undefined,
    applyType: undefined,
    deptId: undefined,
    doctorId: undefined,
    applyTime: undefined,
    inspectionItems: undefined,
    totalPrice: undefined,
    status: undefined,
    inspectionUserId: undefined,
    completeTime: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>