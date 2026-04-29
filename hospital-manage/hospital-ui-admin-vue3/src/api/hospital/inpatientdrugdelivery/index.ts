import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 住院发药信息 */
export interface InpatientDrugDelivery {
          deliveryId: number; // 发药ID
          inpatientId?: number; // 住院ID
          adviceId?: number; // 医嘱ID
          drugId?: number; // 药品ID
          drugName?: string; // 药品名称
          specification?: string; // 药品规格
          quantity?: number; // 发药数量
          dosage?: number; // 剂量
          dosageUnit?: string; // 剂量单位
          usage?: string; // 用法
          deliveryTime?: string | Dayjs; // 发药时间
          pharmacistId?: number; // 发药药师ID
          nurseId?: number; // 领药护士ID
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 住院发药 API
export const InpatientDrugDeliveryApi = {
  // 查询住院发药分页
  getInpatientDrugDeliveryPage: async (params: any) => {
    return await request.get({ url: `/hospital/inpatient-drug-delivery/page`, params })
  },

  // 查询住院发药详情
  getInpatientDrugDelivery: async (id: number) => {
    return await request.get({ url: `/hospital/inpatient-drug-delivery/get?id=` + id })
  },

  // 新增住院发药
  createInpatientDrugDelivery: async (data: InpatientDrugDelivery) => {
    return await request.post({ url: `/hospital/inpatient-drug-delivery/create`, data })
  },

  // 修改住院发药
  updateInpatientDrugDelivery: async (data: InpatientDrugDelivery) => {
    return await request.put({ url: `/hospital/inpatient-drug-delivery/update`, data })
  },

  // 删除住院发药
  deleteInpatientDrugDelivery: async (id: number) => {
    return await request.delete({ url: `/hospital/inpatient-drug-delivery/delete?id=` + id })
  },

  /** 批量删除住院发药 */
  deleteInpatientDrugDeliveryList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inpatient-drug-delivery/delete-list?ids=${ids.join(',')}` })
  },

  // 导出住院发药 Excel
  exportInpatientDrugDelivery: async (params) => {
    return await request.download({ url: `/hospital/inpatient-drug-delivery/export-excel`, params })
  }
}