import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 检验报告信息 */
export interface InspectionReport {
          reportId: number; // 报告ID
          applyId?: number; // 申请单ID
          patientId?: number; // 患者ID
          itemId?: number; // 检验项目ID
          itemName?: string; // 检验项目名称
          inspectionResult?: string; // 检验结果
          referenceRange: string; // 参考范围
          resultDesc: string; // 结果说明
          reportTime?: string | Dayjs; // 报告时间
          checkUserId?: number; // 审核人员ID
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 检验报告 API
export const InspectionReportApi = {
  // 查询检验报告分页
  getInspectionReportPage: async (params: any) => {
    return await request.get({ url: `/hospital/inspection-report/page`, params })
  },

  // 查询检验报告详情
  getInspectionReport: async (id: number) => {
    return await request.get({ url: `/hospital/inspection-report/get?id=` + id })
  },

  // 新增检验报告
  createInspectionReport: async (data: InspectionReport) => {
    return await request.post({ url: `/hospital/inspection-report/create`, data })
  },

  // 修改检验报告
  updateInspectionReport: async (data: InspectionReport) => {
    return await request.put({ url: `/hospital/inspection-report/update`, data })
  },

  // 删除检验报告
  deleteInspectionReport: async (id: number) => {
    return await request.delete({ url: `/hospital/inspection-report/delete?id=` + id })
  },

  /** 批量删除检验报告 */
  deleteInspectionReportList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inspection-report/delete-list?ids=${ids.join(',')}` })
  },

  // 导出检验报告 Excel
  exportInspectionReport: async (params) => {
    return await request.download({ url: `/hospital/inspection-report/export-excel`, params })
  }
}