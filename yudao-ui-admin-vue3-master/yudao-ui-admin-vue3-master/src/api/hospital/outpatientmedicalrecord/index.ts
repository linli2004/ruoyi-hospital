import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 门诊病历信息 */
export interface OutpatientMedicalRecord {
          medicalRecordId: number; // 病历ID
          registrationId?: number; // 挂号ID
          patientId?: number; // 患者ID
          doctorId?: number; // 医生ID
          mainComplaint?: string; // 主诉
          presentIllness?: string; // 现病史
          pastIllness: string; // 既往史
          physicalExamination?: string; // 体格检查
          diagnosisResult?: string; // 诊断结果
          diagnosisCode: string; // 疾病编码 ICD-10
          treatmentSuggest: string; // 治疗建议
          revisitTime: string | Dayjs; // 复诊时间
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 门诊病历 API
export const OutpatientMedicalRecordApi = {
  // 查询门诊病历分页
  getOutpatientMedicalRecordPage: async (params: any) => {
    return await request.get({ url: `/hospital/outpatient-medical-record/page`, params })
  },

  // 查询门诊病历详情
  getOutpatientMedicalRecord: async (id: number) => {
    return await request.get({ url: `/hospital/outpatient-medical-record/get?id=` + id })
  },

  // 新增门诊病历
  createOutpatientMedicalRecord: async (data: OutpatientMedicalRecord) => {
    return await request.post({ url: `/hospital/outpatient-medical-record/create`, data })
  },

  // 修改门诊病历
  updateOutpatientMedicalRecord: async (data: OutpatientMedicalRecord) => {
    return await request.put({ url: `/hospital/outpatient-medical-record/update`, data })
  },

  // 删除门诊病历
  deleteOutpatientMedicalRecord: async (id: number) => {
    return await request.delete({ url: `/hospital/outpatient-medical-record/delete?id=` + id })
  },

  /** 批量删除门诊病历 */
  deleteOutpatientMedicalRecordList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/outpatient-medical-record/delete-list?ids=${ids.join(',')}` })
  },

  // 导出门诊病历 Excel
  exportOutpatientMedicalRecord: async (params) => {
    return await request.download({ url: `/hospital/outpatient-medical-record/export-excel`, params })
  }
}