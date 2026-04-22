import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 药品报废信息 */
export interface DrugScrap {
          scrapId: number; // 报废ID
          scrapNo?: string; // 报废单号
          drugId?: number; // 药品ID
          quantity?: number; // 报废数量
          scrapReason?: string; // 报废原因
          scrapTime?: string | Dayjs; // 报废时间
          scrapUserId?: number; // 报废人员ID
          approveUserId?: number; // 审批人员ID
          approveTime?: string | Dayjs; // 审批时间
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 药品报废 API
export const DrugScrapApi = {
  // 查询药品报废分页
  getDrugScrapPage: async (params: any) => {
    return await request.get({ url: `/hospital/drug-scrap/page`, params })
  },

  // 查询药品报废详情
  getDrugScrap: async (id: number) => {
    return await request.get({ url: `/hospital/drug-scrap/get?id=` + id })
  },

  // 新增药品报废
  createDrugScrap: async (data: DrugScrap) => {
    return await request.post({ url: `/hospital/drug-scrap/create`, data })
  },

  // 修改药品报废
  updateDrugScrap: async (data: DrugScrap) => {
    return await request.put({ url: `/hospital/drug-scrap/update`, data })
  },

  // 删除药品报废
  deleteDrugScrap: async (id: number) => {
    return await request.delete({ url: `/hospital/drug-scrap/delete?id=` + id })
  },

  /** 批量删除药品报废 */
  deleteDrugScrapList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/drug-scrap/delete-list?ids=${ids.join(',')}` })
  },

  // 导出药品报废 Excel
  exportDrugScrap: async (params) => {
    return await request.download({ url: `/hospital/drug-scrap/export-excel`, params })
  }
}