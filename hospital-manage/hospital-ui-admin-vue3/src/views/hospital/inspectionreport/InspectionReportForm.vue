<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="申请单ID" prop="applyId">
        <el-input v-model="formData.applyId" placeholder="请输入申请单ID" />
      </el-form-item>
      <el-form-item label="患者ID" prop="patientId">
        <el-input v-model="formData.patientId" placeholder="请输入患者ID" />
      </el-form-item>
      <el-form-item label="检验项目ID" prop="itemId">
        <el-input v-model="formData.itemId" placeholder="请输入检验项目ID" />
      </el-form-item>
      <el-form-item label="检验项目名称" prop="itemName">
        <el-input v-model="formData.itemName" placeholder="请输入检验项目名称" />
      </el-form-item>
      <el-form-item label="检验结果" prop="inspectionResult">
        <el-input v-model="formData.inspectionResult" placeholder="请输入检验结果" />
      </el-form-item>
      <el-form-item label="参考范围" prop="referenceRange">
        <el-input v-model="formData.referenceRange" placeholder="请输入参考范围" />
      </el-form-item>
      <el-form-item label="结果说明" prop="resultDesc">
        <el-input v-model="formData.resultDesc" placeholder="请输入结果说明" />
      </el-form-item>
      <el-form-item label="报告时间" prop="reportTime">
        <el-date-picker
          v-model="formData.reportTime"
          type="date"
          value-format="x"
          placeholder="选择报告时间"
        />
      </el-form-item>
      <el-form-item label="审核人员ID" prop="checkUserId">
        <el-input v-model="formData.checkUserId" placeholder="请输入审核人员ID" />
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
import { InspectionReportApi, InspectionReport } from '@/api/hospital/inspectionreport'
import { useUserStoreWithOut } from '@/store/modules/user'

/** 检验报告 表单 */
defineOptions({ name: 'InspectionReportForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const userStore = useUserStoreWithOut() // 用户存储

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  reportId: undefined,
  applyId: undefined,
  patientId: undefined,
  itemId: undefined,
  itemName: undefined,
  inspectionResult: undefined,
  referenceRange: undefined,
  resultDesc: undefined,
  reportTime: undefined,
  checkUserId: undefined,
  createBy: undefined,
  updateBy: undefined,
  remark: undefined
})
const formRules = reactive({
  applyId: [{ required: true, message: '申请单ID不能为空', trigger: 'blur' }],
  patientId: [{ required: true, message: '患者ID不能为空', trigger: 'blur' }],
  itemId: [{ required: true, message: '检验项目ID不能为空', trigger: 'blur' }],
  itemName: [{ required: true, message: '检验项目名称不能为空', trigger: 'blur' }],
  inspectionResult: [{ required: true, message: '检验结果不能为空', trigger: 'blur' }],
  reportTime: [{ required: true, message: '报告时间不能为空', trigger: 'blur' }],
  checkUserId: [{ required: true, message: '审核人员ID不能为空', trigger: 'blur' }],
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
      formData.value = await InspectionReportApi.getInspectionReport(id)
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
    const data = formData.value as unknown as InspectionReport
    if (formType.value === 'create') {
      await InspectionReportApi.createInspectionReport(data)
      message.success(t('common.createSuccess'))
    } else {
      await InspectionReportApi.updateInspectionReport(data)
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
    reportId: undefined,
    applyId: undefined,
    patientId: undefined,
    itemId: undefined,
    itemName: undefined,
    inspectionResult: undefined,
    referenceRange: undefined,
    resultDesc: undefined,
    reportTime: undefined,
    checkUserId: undefined,
    createBy: undefined,
    updateBy: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>