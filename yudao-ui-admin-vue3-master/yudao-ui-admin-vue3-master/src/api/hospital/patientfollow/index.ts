import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 患者随访信息 */
export interface PatientFollow {
          followId: number; // 随访ID
          patientId?: number; // 患者ID
          followTime?: string | Dayjs; // 随访时间
          followType?: string; // 随访类型 0电话 1上门 2线上
          followContent?: string; // 随访内容
          nextFollowTime: string | Dayjs; // 下次随访时间
          followUserId?: number; // 随访人员ID
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 患者随访 API
export const PatientFollowApi = {
  // 查询患者随访分页
  getPatientFollowPage: async (params: any) => {
    return await request.get({ url: `/hospital/patient-follow/page`, params })
  },

  // 查询患者随访详情
  getPatientFollow: async (id: number) => {
    return await request.get({ url: `/hospital/patient-follow/get?id=` + id })
  },

  // 新增患者随访
  createPatientFollow: async (data: PatientFollow) => {
    return await request.post({ url: `/hospital/patient-follow/create`, data })
  },

  // 修改患者随访
  updatePatientFollow: async (data: PatientFollow) => {
    return await request.put({ url: `/hospital/patient-follow/update`, data })
  },

  // 删除患者随访
  deletePatientFollow: async (id: number) => {
    return await request.delete({ url: `/hospital/patient-follow/delete?id=` + id })
  },

  /** 批量删除患者随访 */
  deletePatientFollowList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/patient-follow/delete-list?ids=${ids.join(',')}` })
  },

  // 导出患者随访 Excel
  exportPatientFollow: async (params) => {
    return await request.download({ url: `/hospital/patient-follow/export-excel`, params })
  }
}