import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 药品信息 */
export interface Drug {
          drugId: number; // 药品ID
          drugNo?: string; // 药品编号
          drugName?: string; // 药品名称
          specification?: string; // 药品规格
          manufacturer?: string; // 生产厂家
          dosageForm?: string; // 剂型
          drugType?: string; // 药品类别
          unit?: string; // 单位
          unitPrice?: number; // 单价
          stock?: number; // 库存数量
          warningStock?: number; // 库存预警阈值
          expireDate?: string | Dayjs; // 有效期
          allergyTips: string; // 过敏提示
          status: string; // 状态 0正常 1下架 2过期
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 药品 API
export const DrugApi = {
  // 查询药品分页
  getDrugPage: async (params: any) => {
    return await request.get({ url: `/hospital/drug/page`, params })
  },

  // 查询药品详情
  getDrug: async (id: number) => {
    return await request.get({ url: `/hospital/drug/get?id=` + id })
  },

  // 新增药品
  createDrug: async (data: Drug) => {
    return await request.post({ url: `/hospital/drug/create`, data })
  },

  // 修改药品
  updateDrug: async (data: Drug) => {
    return await request.put({ url: `/hospital/drug/update`, data })
  },

  // 删除药品
  deleteDrug: async (id: number) => {
    return await request.delete({ url: `/hospital/drug/delete?id=` + id })
  },

  /** 批量删除药品 */
  deleteDrugList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/drug/delete-list?ids=${ids.join(',')}` })
  },

  // 导出药品 Excel
  exportDrug: async (params) => {
    return await request.download({ url: `/hospital/drug/export-excel`, params })
  }
}