import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 住院结算信息 */
export interface InpatientSettlement {
          settlementId: number; // 结算ID
          inpatientId?: number; // 住院ID
          patientId?: number; // 患者ID
          settlementNo?: string; // 结算单号
          bedFee: number; // 床位费
          drugFee: number; // 药品费
          checkFee: number; // 检查费
          treatmentFee: number; // 诊疗费
          nursingFee: number; // 护理费
          otherFee: number; // 其他费用
          totalFee: number; // 总费用
          deposit: number; // 已交押金
          payableFee: number; // 应付费用
          paidFee: number; // 实付费用
          refundFee: number; // 退款金额
          payType?: string; // 支付方式 0现金 1微信 2支付宝 3医保
          settlementTime?: string | Dayjs; // 结算时间
          settlementUserId?: number; // 结算人员ID
          invoiceNo: string; // 发票编号
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 住院结算 API
export const InpatientSettlementApi = {
  // 查询住院结算分页
  getInpatientSettlementPage: async (params: any) => {
    return await request.get({ url: `/hospital/inpatient-settlement/page`, params })
  },

  // 查询住院结算详情
  getInpatientSettlement: async (id: number) => {
    return await request.get({ url: `/hospital/inpatient-settlement/get?id=` + id })
  },

  // 新增住院结算
  createInpatientSettlement: async (data: InpatientSettlement) => {
    return await request.post({ url: `/hospital/inpatient-settlement/create`, data })
  },

  // 修改住院结算
  updateInpatientSettlement: async (data: InpatientSettlement) => {
    return await request.put({ url: `/hospital/inpatient-settlement/update`, data })
  },

  // 删除住院结算
  deleteInpatientSettlement: async (id: number) => {
    return await request.delete({ url: `/hospital/inpatient-settlement/delete?id=` + id })
  },

  /** 批量删除住院结算 */
  deleteInpatientSettlementList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inpatient-settlement/delete-list?ids=${ids.join(',')}` })
  },

  // 导出住院结算 Excel
  exportInpatientSettlement: async (params) => {
    return await request.download({ url: `/hospital/inpatient-settlement/export-excel`, params })
  }
}