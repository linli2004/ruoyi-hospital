import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 药品出库信息 */
export interface DrugOutbound {
          outboundId: number; // 出库ID
          outboundNo?: string; // 出库单号
          drugId?: number; // 药品ID
          outboundType?: string; // 出库类型 0门诊 1住院 2报废 3调拨
          relatedId?: number; // 关联ID
          quantity?: number; // 出库数量
          unitPrice?: number; // 出库单价
          totalPrice?: number; // 出库总金额
          outboundTime?: string | Dayjs; // 出库时间
          outboundUserId?: number; // 出库人员ID
          receiveUserId: number; // 接收人员ID
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 药品出库 API
export const DrugOutboundApi = {
  // 查询药品出库分页
  getDrugOutboundPage: async (params: any) => {
    return await request.get({ url: `/hospital/drug-outbound/page`, params })
  },

  // 查询药品出库详情
  getDrugOutbound: async (id: number) => {
    return await request.get({ url: `/hospital/drug-outbound/get?id=` + id })
  },

  // 新增药品出库
  createDrugOutbound: async (data: DrugOutbound) => {
    return await request.post({ url: `/hospital/drug-outbound/create`, data })
  },

  // 修改药品出库
  updateDrugOutbound: async (data: DrugOutbound) => {
    return await request.put({ url: `/hospital/drug-outbound/update`, data })
  },

  // 删除药品出库
  deleteDrugOutbound: async (id: number) => {
    return await request.delete({ url: `/hospital/drug-outbound/delete?id=` + id })
  },

  /** 批量删除药品出库 */
  deleteDrugOutboundList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/drug-outbound/delete-list?ids=${ids.join(',')}` })
  },

  // 导出药品出库 Excel
  exportDrugOutbound: async (params) => {
    return await request.download({ url: `/hospital/drug-outbound/export-excel`, params })
  }
}