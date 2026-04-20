import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 处方明细信息 */
export interface OutpatientPrescriptionItem {
          itemId: number; // 处方明细ID
          prescriptionId?: number; // 处方ID
          drugId?: number; // 药品ID
          drugName?: string; // 药品名称
          specification?: string; // 药品规格
          dosage?: number; // 剂量
          dosageUnit?: string; // 剂量单位
          usage?: string; // 用法
          usageFrequency?: string; // 用药频率
          course: number; // 疗程 天
          quantity?: number; // 药品数量
          unitPrice?: number; // 药品单价
          totalPrice?: number; // 明细总金额
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 处方明细 API
export const OutpatientPrescriptionItemApi = {
  // 查询处方明细分页
  getOutpatientPrescriptionItemPage: async (params: any) => {
    return await request.get({ url: `/hospital/outpatient-prescription-item/page`, params })
  },

  // 查询处方明细详情
  getOutpatientPrescriptionItem: async (id: number) => {
    return await request.get({ url: `/hospital/outpatient-prescription-item/get?id=` + id })
  },

  // 新增处方明细
  createOutpatientPrescriptionItem: async (data: OutpatientPrescriptionItem) => {
    return await request.post({ url: `/hospital/outpatient-prescription-item/create`, data })
  },

  // 修改处方明细
  updateOutpatientPrescriptionItem: async (data: OutpatientPrescriptionItem) => {
    return await request.put({ url: `/hospital/outpatient-prescription-item/update`, data })
  },

  // 删除处方明细
  deleteOutpatientPrescriptionItem: async (id: number) => {
    return await request.delete({ url: `/hospital/outpatient-prescription-item/delete?id=` + id })
  },

  /** 批量删除处方明细 */
  deleteOutpatientPrescriptionItemList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/outpatient-prescription-item/delete-list?ids=${ids.join(',')}` })
  },

  // 导出处方明细 Excel
  exportOutpatientPrescriptionItem: async (params) => {
    return await request.download({ url: `/hospital/outpatient-prescription-item/export-excel`, params })
  }
}