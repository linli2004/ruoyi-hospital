import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 住院护理记录信息 */
export interface InpatientNursingRecord {
          nursingId: number; // 护理ID
          inpatientId?: number; // 住院ID
          patientId?: number; // 患者ID
          nurseId?: number; // 护理人员ID
          recordTime?: string | Dayjs; // 记录时间
          temperature?: number; // 体温 ℃
          bloodPressure?: string; // 血压
          heartRate?: number; // 心率 次/分
          respiratoryRate?: number; // 呼吸频率 次/分
          nursingContent?: string; // 护理内容
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 住院护理记录 API
export const InpatientNursingRecordApi = {
  // 查询住院护理记录分页
  getInpatientNursingRecordPage: async (params: any) => {
    return await request.get({ url: `/hospital/inpatient-nursing-record/page`, params })
  },

  // 查询住院护理记录详情
  getInpatientNursingRecord: async (id: number) => {
    return await request.get({ url: `/hospital/inpatient-nursing-record/get?id=` + id })
  },

  // 新增住院护理记录
  createInpatientNursingRecord: async (data: InpatientNursingRecord) => {
    return await request.post({ url: `/hospital/inpatient-nursing-record/create`, data })
  },

  // 修改住院护理记录
  updateInpatientNursingRecord: async (data: InpatientNursingRecord) => {
    return await request.put({ url: `/hospital/inpatient-nursing-record/update`, data })
  },

  // 删除住院护理记录
  deleteInpatientNursingRecord: async (id: number) => {
    return await request.delete({ url: `/hospital/inpatient-nursing-record/delete?id=` + id })
  },

  /** 批量删除住院护理记录 */
  deleteInpatientNursingRecordList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inpatient-nursing-record/delete-list?ids=${ids.join(',')}` })
  },

  // 导出住院护理记录 Excel
  exportInpatientNursingRecord: async (params) => {
    return await request.download({ url: `/hospital/inpatient-nursing-record/export-excel`, params })
  }
}