import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 病床信息 */
export interface Bed {
          bedId: number; // 病床ID
          deptId?: number; // 科室ID
          bedNo?: string; // 病床编号
          bedType?: string; // 病床类型 0普通 1重症 2VIP
          bedPrice?: number; // 病床单价 每日
          status: string; // 状态 0空闲 1占用 2消毒 3维修
          currentPatientId: number; // 当前患者ID
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 病床 API
export const BedApi = {
  // 查询病床分页
  getBedPage: async (params: any) => {
    return await request.get({ url: `/hospital/bed/page`, params })
  },

  // 查询病床详情
  getBed: async (id: number) => {
    return await request.get({ url: `/hospital/bed/get?id=` + id })
  },

  // 新增病床
  createBed: async (data: Bed) => {
    return await request.post({ url: `/hospital/bed/create`, data })
  },

  // 修改病床
  updateBed: async (data: Bed) => {
    return await request.put({ url: `/hospital/bed/update`, data })
  },

  // 删除病床
  deleteBed: async (id: number) => {
    return await request.delete({ url: `/hospital/bed/delete?id=` + id })
  },

  /** 批量删除病床 */
  deleteBedList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/bed/delete-list?ids=${ids.join(',')}` })
  },

  // 导出病床 Excel
  exportBed: async (params) => {
    return await request.download({ url: `/hospital/bed/export-excel`, params })
  }
}