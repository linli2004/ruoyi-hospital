import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 门诊收费信息 */
export interface OutpatientCharge {
          chargeId: number; // 收费ID
          registrationId?: number; // 挂号ID
          patientId?: number; // 患者ID
          chargeNo?: string; // 收费单号
          registrationFee: number; // 挂号费
          drugFee: number; // 药品费
          checkFee: number; // 检查费
          totalFee: number; // 总费用
          payType?: string; // 支付方式 0现金 1微信 2支付宝 3医保
          payStatus: string; // 支付状态 0未支付 1已支付 2已退款
          payTime: string | Dayjs; // 支付时间
          refundTime: string | Dayjs; // 退款时间
          refundReason: string; // 退款原因
          chargeUserId?: number; // 收费人员ID
          invoiceNo: string; // 发票编号
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 门诊收费 API
export const OutpatientChargeApi = {
  // 查询门诊收费分页
  getOutpatientChargePage: async (params: any) => {
    return await request.get({ url: `/hospital/outpatient-charge/page`, params })
  },

  // 查询门诊收费详情
  getOutpatientCharge: async (id: number) => {
    return await request.get({ url: `/hospital/outpatient-charge/get?id=` + id })
  },

  // 新增门诊收费
  createOutpatientCharge: async (data: OutpatientCharge) => {
    return await request.post({ url: `/hospital/outpatient-charge/create`, data })
  },

  // 修改门诊收费
  updateOutpatientCharge: async (data: OutpatientCharge) => {
    return await request.put({ url: `/hospital/outpatient-charge/update`, data })
  },

  // 删除门诊收费
  deleteOutpatientCharge: async (id: number) => {
    return await request.delete({ url: `/hospital/outpatient-charge/delete?id=` + id })
  },

  /** 批量删除门诊收费 */
  deleteOutpatientChargeList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/outpatient-charge/delete-list?ids=${ids.join(',')}` })
  },

  // 导出门诊收费 Excel
  exportOutpatientCharge: async (params) => {
    return await request.download({ url: `/hospital/outpatient-charge/export-excel`, params })
  }
}