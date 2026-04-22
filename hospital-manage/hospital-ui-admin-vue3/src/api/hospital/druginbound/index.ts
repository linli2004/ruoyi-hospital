import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 药品入库信息 */
export interface DrugInbound {
          inboundId: number; // 入库ID
          inboundNo?: string; // 入库单号
          drugId?: number; // 药品ID
          supplierId?: number; // 供应商ID
          quantity?: number; // 入库数量
          unitPrice?: number; // 入库单价
          totalPrice?: number; // 入库总金额
          inboundTime?: string | Dayjs; // 入库时间
          expireDate?: string | Dayjs; // 药品有效期
          inboundUserId?: number; // 入库人员ID
          checkUserId?: number; // 审核人员ID
          checkTime?: string | Dayjs; // 审核时间
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 药品入库 API
export const DrugInboundApi = {
  // 查询药品入库分页
  getDrugInboundPage: async (params: any) => {
    return await request.get({ url: `/hospital/drug-inbound/page`, params })
  },

  // 查询药品入库详情
  getDrugInbound: async (id: number) => {
    return await request.get({ url: `/hospital/drug-inbound/get?id=` + id })
  },

  // 新增药品入库
  createDrugInbound: async (data: DrugInbound) => {
    return await request.post({ url: `/hospital/drug-inbound/create`, data })
  },

  // 修改药品入库
  updateDrugInbound: async (data: DrugInbound) => {
    return await request.put({ url: `/hospital/drug-inbound/update`, data })
  },

  // 删除药品入库
  deleteDrugInbound: async (id: number) => {
    return await request.delete({ url: `/hospital/drug-inbound/delete?id=` + id })
  },

  /** 批量删除药品入库 */
  deleteDrugInboundList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/drug-inbound/delete-list?ids=${ids.join(',')}` })
  },

  // 导出药品入库 Excel
  exportDrugInbound: async (params) => {
    return await request.download({ url: `/hospital/drug-inbound/export-excel`, params })
  }
}