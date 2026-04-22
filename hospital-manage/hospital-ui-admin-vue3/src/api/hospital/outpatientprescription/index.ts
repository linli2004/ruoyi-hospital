import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 门诊处方信息 */
export interface OutpatientPrescription {
          prescriptionId: number; // 处方ID
          medicalRecordId?: number; // 病历ID
          registrationId?: number; // 挂号ID
          patientId?: number; // 患者ID
          doctorId?: number; // 开方医生ID
          prescriptionNo?: string; // 处方编号
          prescriptionType?: string; // 处方类型 0处方药 1非处方药
          prescriptionTime?: string | Dayjs; // 开方时间
          totalAmount?: number; // 处方总金额
          status?: string; // 状态 0待取药 1已调配 2已取药 3作废
          checkUserId: number; // 审核药师ID
          checkTime: string | Dayjs; // 审核时间
          takeMedicineTime: string | Dayjs; // 取药时间
          takeMedicineUserId: number; // 发药药师ID
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 门诊处方 API
export const OutpatientPrescriptionApi = {
  // 查询门诊处方分页
  getOutpatientPrescriptionPage: async (params: any) => {
    return await request.get({ url: `/hospital/outpatient-prescription/page`, params })
  },

  // 查询门诊处方详情
  getOutpatientPrescription: async (id: number) => {
    return await request.get({ url: `/hospital/outpatient-prescription/get?id=` + id })
  },

  // 新增门诊处方
  createOutpatientPrescription: async (data: OutpatientPrescription) => {
    return await request.post({ url: `/hospital/outpatient-prescription/create`, data })
  },

  // 修改门诊处方
  updateOutpatientPrescription: async (data: OutpatientPrescription) => {
    return await request.put({ url: `/hospital/outpatient-prescription/update`, data })
  },

  // 删除门诊处方
  deleteOutpatientPrescription: async (id: number) => {
    return await request.delete({ url: `/hospital/outpatient-prescription/delete?id=` + id })
  },

  /** 批量删除门诊处方 */
  deleteOutpatientPrescriptionList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/outpatient-prescription/delete-list?ids=${ids.join(',')}` })
  },

  // 导出门诊处方 Excel
  exportOutpatientPrescription: async (params) => {
    return await request.download({ url: `/hospital/outpatient-prescription/export-excel`, params })
  }
}