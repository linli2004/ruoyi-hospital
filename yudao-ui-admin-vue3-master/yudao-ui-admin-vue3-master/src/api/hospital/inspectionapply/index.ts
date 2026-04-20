import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 检验申请信息 */
export interface InspectionApply {
          applyId: number; // 申请单ID
          applyNo?: string; // 申请单号
          patientId?: number; // 患者ID
          relatedId?: number; // 关联ID 门诊/住院ID
          applyType?: string; // 申请类型 0门诊 1住院
          deptId?: number; // 申请科室ID
          doctorId?: number; // 申请医生ID
          applyTime?: string | Dayjs; // 申请时间
          inspectionItems?: string; // 检验项目
          totalPrice?: number; // 检验总费用
          status: string; // 状态 0待检验 1检验中 2已完成 3取消
          inspectionUserId: number; // 检验人员ID
          completeTime: string | Dayjs; // 检验完成时间
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 检验申请 API
export const InspectionApplyApi = {
  // 查询检验申请分页
  getInspectionApplyPage: async (params: any) => {
    return await request.get({ url: `/hospital/inspection-apply/page`, params })
  },

  // 查询检验申请详情
  getInspectionApply: async (id: number) => {
    return await request.get({ url: `/hospital/inspection-apply/get?id=` + id })
  },

  // 新增检验申请
  createInspectionApply: async (data: InspectionApply) => {
    return await request.post({ url: `/hospital/inspection-apply/create`, data })
  },

  // 修改检验申请
  updateInspectionApply: async (data: InspectionApply) => {
    return await request.put({ url: `/hospital/inspection-apply/update`, data })
  },

  // 删除检验申请
  deleteInspectionApply: async (id: number) => {
    return await request.delete({ url: `/hospital/inspection-apply/delete?id=` + id })
  },

  /** 批量删除检验申请 */
  deleteInspectionApplyList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inspection-apply/delete-list?ids=${ids.join(',')}` })
  },

  // 导出检验申请 Excel
  exportInspectionApply: async (params) => {
    return await request.download({ url: `/hospital/inspection-apply/export-excel`, params })
  }
}