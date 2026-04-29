import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 供应商信息 */
export interface Supplier {
          supplierId: number; // 供应商ID
          supplierName?: string; // 供应商名称
          contactPerson?: string; // 联系人
          phone?: string; // 联系电话
          address?: string; // 供应商地址
          qualification: string; // 资质证书路径
          qualificationExpire: string | Dayjs; // 资质有效期
          creditRating: string; // 信用等级 0一般 1良好 2优秀
          status: string; // 状态 0正常 1暂停 2终止
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 供应商 API
export const SupplierApi = {
  // 查询供应商分页
  getSupplierPage: async (params: any) => {
    return await request.get({ url: `/hospital/supplier/page`, params })
  },

  // 查询供应商详情
  getSupplier: async (id: number) => {
    return await request.get({ url: `/hospital/supplier/get?id=` + id })
  },

  // 新增供应商
  createSupplier: async (data: Supplier) => {
    return await request.post({ url: `/hospital/supplier/create`, data })
  },

  // 修改供应商
  updateSupplier: async (data: Supplier) => {
    return await request.put({ url: `/hospital/supplier/update`, data })
  },

  // 删除供应商
  deleteSupplier: async (id: number) => {
    return await request.delete({ url: `/hospital/supplier/delete?id=` + id })
  },

  /** 批量删除供应商 */
  deleteSupplierList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/supplier/delete-list?ids=${ids.join(',')}` })
  },

  // 导出供应商 Excel
  exportSupplier: async (params) => {
    return await request.download({ url: `/hospital/supplier/export-excel`, params })
  }
}