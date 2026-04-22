import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 病程记录信息 */
export interface InpatientCourseRecord {
          courseId: number; // 病程ID
          inpatientId?: number; // 住院ID
          patientId?: number; // 患者ID
          doctorId?: number; // 记录医生ID
          recordTime?: string | Dayjs; // 记录时间
          courseContent?: string; // 病程内容
          temperature: number; // 体温 ℃
          bloodPressure: string; // 血压
          heartRate: number; // 心率 次/分
          createBy?: string; // 创建者
          updateBy: string; // 更新者
          remark: string; // 备注
  }

// 病程记录 API
export const InpatientCourseRecordApi = {
  // 查询病程记录分页
  getInpatientCourseRecordPage: async (params: any) => {
    return await request.get({ url: `/hospital/inpatient-course-record/page`, params })
  },

  // 查询病程记录详情
  getInpatientCourseRecord: async (id: number) => {
    return await request.get({ url: `/hospital/inpatient-course-record/get?id=` + id })
  },

  // 新增病程记录
  createInpatientCourseRecord: async (data: InpatientCourseRecord) => {
    return await request.post({ url: `/hospital/inpatient-course-record/create`, data })
  },

  // 修改病程记录
  updateInpatientCourseRecord: async (data: InpatientCourseRecord) => {
    return await request.put({ url: `/hospital/inpatient-course-record/update`, data })
  },

  // 删除病程记录
  deleteInpatientCourseRecord: async (id: number) => {
    return await request.delete({ url: `/hospital/inpatient-course-record/delete?id=` + id })
  },

  /** 批量删除病程记录 */
  deleteInpatientCourseRecordList: async (ids: number[]) => {
    return await request.delete({ url: `/hospital/inpatient-course-record/delete-list?ids=${ids.join(',')}` })
  },

  // 导出病程记录 Excel
  exportInpatientCourseRecord: async (params) => {
    return await request.download({ url: `/hospital/inpatient-course-record/export-excel`, params })
  }
}