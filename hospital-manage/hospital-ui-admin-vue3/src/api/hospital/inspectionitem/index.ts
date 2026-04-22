import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 检验项目信息 */
export interface InspectionItem {
          itemId: number; // 检验项目ID
          itemNo?: string; // 检验项目编号
          itemName?: string; // 检验项目名称
          itemType?: string; // 检验类型
          itemPrice?: number; // 检验费用
          itemDesc: string; // 检验项目描述
          status: string; // 状态 0启用 1禁用
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 检验项目 API
export const InspectionItemApi = {
  // 查询检验项目分页
  getInspectionItemPage: async (params: any) => {
    return await request.get({ url: `/hospital/inspection-item/page`, params })
  },

  // 查询检验项目详情
  getInspectionItem: async (id: number) => {
    return await request.get({ url: `/hospital/inspection-item/get?id=` + id })
  },

  // 新增检验项目
  createInspectionItem: async (data: InspectionItem) => {
    return await request.post({ url: `/hospital/inspection-item/create`, data })
  },

  // 修改检验项目
  updateInspectionItem: async (data: InspectionItem) => {
    return await request.put({ url: `/hospital/inspection-item/update`, data })
  },

  // 删除检验项目
  deleteInspectionItem: async (id: number) => {
    return await request.delete({ url: `/hospital/inspection-item/delete?id=` + id })
  },

  /** 批量删除检验项目 */
  deleteInspectionItemList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inspection-item/delete-list?ids=${ids.join(',')}` })
  },

  // 导出检验项目 Excel
  exportInspectionItem: async (params) => {
    return await request.download({ url: `/hospital/inspection-item/export-excel`, params })
  }
}