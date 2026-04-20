import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 住院登记信息 */
export interface InpatientRegistration {
          inpatientId: number; // 住院ID
          patientId?: number; // 患者ID
          deptId?: number; // 住院科室ID
          bedId?: number; // 病床ID
          doctorId?: number; // 主治医生ID
          nurseId?: number; // 责任护士ID
          admissionTime?: string | Dayjs; // 入院时间
          admissionDiagnosis?: string; // 入院诊断
          admissionType?: string; // 入院类型 0门诊 1急诊 2转诊
          deposit?: number; // 住院押金
          status: string; // 状态 0住院中 1已出院 2转院 3待结算
          dischargeTime: string | Dayjs; // 出院时间
          dischargeDiagnosis: string; // 出院诊断
          dischargeSuggest: string; // 出院建议
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 住院登记 API
export const InpatientRegistrationApi = {
  // 查询住院登记分页
  getInpatientRegistrationPage: async (params: any) => {
    return await request.get({ url: `/hospital/inpatient-registration/page`, params })
  },

  // 查询住院登记详情
  getInpatientRegistration: async (id: number) => {
    return await request.get({ url: `/hospital/inpatient-registration/get?id=` + id })
  },

  // 新增住院登记
  createInpatientRegistration: async (data: InpatientRegistration) => {
    return await request.post({ url: `/hospital/inpatient-registration/create`, data })
  },

  // 修改住院登记
  updateInpatientRegistration: async (data: InpatientRegistration) => {
    return await request.put({ url: `/hospital/inpatient-registration/update`, data })
  },

  // 删除住院登记
  deleteInpatientRegistration: async (id: number) => {
    return await request.delete({ url: `/hospital/inpatient-registration/delete?id=` + id })
  },

  /** 批量删除住院登记 */
  deleteInpatientRegistrationList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inpatient-registration/delete-list?ids=${ids.join(',')}` })
  },

  // 导出住院登记 Excel
  exportInpatientRegistration: async (params) => {
    return await request.download({ url: `/hospital/inpatient-registration/export-excel`, params })
  }
}