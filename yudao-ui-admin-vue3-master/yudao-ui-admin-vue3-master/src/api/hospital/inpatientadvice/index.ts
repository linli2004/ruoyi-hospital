import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 住院医嘱信息 */
export interface InpatientAdvice {
          adviceId: number; // 医嘱ID
          inpatientId?: number; // 住院ID
          patientId?: number; // 患者ID
          doctorId?: number; // 开嘱医生ID
          adviceNo?: string; // 医嘱编号
          adviceType?: string; // 医嘱类型 0长期 1临时
          adviceContent?: string; // 医嘱内容
          startTime?: string | Dayjs; // 开始时间
          endTime: string | Dayjs; // 结束时间
          status: string; // 状态 0待执行 1执行中 2终止 3作废
          executeUserId: number; // 执行护士ID
          executeTime: string | Dayjs; // 执行时间
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 住院医嘱 API
export const InpatientAdviceApi = {
  // 查询住院医嘱分页
  getInpatientAdvicePage: async (params: any) => {
    return await request.get({ url: `/hospital/inpatient-advice/page`, params })
  },

  // 查询住院医嘱详情
  getInpatientAdvice: async (id: number) => {
    return await request.get({ url: `/hospital/inpatient-advice/get?id=` + id })
  },

  // 新增住院医嘱
  createInpatientAdvice: async (data: InpatientAdvice) => {
    return await request.post({ url: `/hospital/inpatient-advice/create`, data })
  },

  // 修改住院医嘱
  updateInpatientAdvice: async (data: InpatientAdvice) => {
    return await request.put({ url: `/hospital/inpatient-advice/update`, data })
  },

  // 删除住院医嘱
  deleteInpatientAdvice: async (id: number) => {
    return await request.delete({ url: `/hospital/inpatient-advice/delete?id=` + id })
  },

  /** 批量删除住院医嘱 */
  deleteInpatientAdviceList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inpatient-advice/delete-list?ids=${ids.join(',')}` })
  },

  // 导出住院医嘱 Excel
  exportInpatientAdvice: async (params) => {
    return await request.download({ url: `/hospital/inpatient-advice/export-excel`, params })
  }
}