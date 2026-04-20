import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 门诊挂号信息 */
export interface OutpatientRegistration {
          registrationId: number; // 挂号ID
          patientId?: number; // 患者ID
          deptId?: number; // 科室ID
          doctorId?: number; // 医生ID
          registrationType?: string; // 挂号类型 0普通 1专家 2急诊
          registrationFee?: number; // 挂号费
          registrationDate?: string | Dayjs; // 挂号日期
          registrationTime?: string; // 挂号时段
          serialNumber?: number; // 就诊序号
          status?: string; // 状态 0待接诊 1接诊中 2已接诊 3取消
          cancelReason: string; // 取消原因
          registrationUserId?: number; // 挂号人员ID
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 门诊挂号 API
export const OutpatientRegistrationApi = {
  // 查询门诊挂号分页
  getOutpatientRegistrationPage: async (params: any) => {
    return await request.get({ url: `/hospital/outpatient-registration/page`, params })
  },

  // 查询门诊挂号详情
  getOutpatientRegistration: async (id: number) => {
    return await request.get({ url: `/hospital/outpatient-registration/get?id=` + id })
  },

  // 新增门诊挂号
  createOutpatientRegistration: async (data: OutpatientRegistration) => {
    return await request.post({ url: `/hospital/outpatient-registration/create`, data })
  },

  // 修改门诊挂号
  updateOutpatientRegistration: async (data: OutpatientRegistration) => {
    return await request.put({ url: `/hospital/outpatient-registration/update`, data })
  },

  // 删除门诊挂号
  deleteOutpatientRegistration: async (id: number) => {
    return await request.delete({ url: `/hospital/outpatient-registration/delete?id=` + id })
  },

  /** 批量删除门诊挂号 */
  deleteOutpatientRegistrationList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/outpatient-registration/delete-list?ids=${ids.join(',')}` })
  },

  // 导出门诊挂号 Excel
  exportOutpatientRegistration: async (params) => {
    return await request.download({ url: `/hospital/outpatient-registration/export-excel`, params })
  }
}