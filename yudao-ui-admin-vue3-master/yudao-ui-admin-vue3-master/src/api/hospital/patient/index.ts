import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 患者信息信息 */
export interface Patient {
          patientId: number; // 患者ID
          patientName?: string; // 患者姓名
          gender?: string; // 性别 0女 1男 2未知
          age?: number; // 年龄
          idCard?: string; // 身份证号 加密存储
          phone?: string; // 手机号 加密存储
          address: string; // 家庭住址
          allergyHistory: string; // 过敏史
          pastMedicalHistory: string; // 既往病史
          patientType?: string; // 患者类型 0普通 1慢病 2高危
          status?: string; // 状态 0正常 1注销
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 患者信息 API
export const PatientApi = {
  // 查询患者信息分页
  getPatientPage: async (params: any) => {
    return await request.get({ url: `/hospital/patient/page`, params })
  },

  // 查询患者信息详情
  getPatient: async (id: number) => {
    return await request.get({ url: `/hospital/patient/get?id=` + id })
  },

  // 新增患者信息
  createPatient: async (data: Patient) => {
    return await request.post({ url: `/hospital/patient/create`, data })
  },

  // 修改患者信息
  updatePatient: async (data: Patient) => {
    return await request.put({ url: `/hospital/patient/update`, data })
  },

  // 删除患者信息
  deletePatient: async (id: number) => {
    return await request.delete({ url: `/hospital/patient/delete?id=` + id })
  },

  /** 批量删除患者信息 */
  deletePatientList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/patient/delete-list?ids=${ids.join(',')}` })
  },

  // 导出患者信息 Excel
  exportPatient: async (params) => {
    return await request.download({ url: `/hospital/patient/export-excel`, params })
  }
}