package cn.iocoder.hospital.module.hospital.service.inpatientcourserecord;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientcourserecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientcourserecord.InpatientCourseRecordDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 病程记录 Service 接口
 *
 * @author Linli
 */
public interface InpatientCourseRecordService {

    /**
     * 创建病程记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInpatientCourseRecord(@Valid InpatientCourseRecordSaveReqVO createReqVO);

    /**
     * 更新病程记录
     *
     * @param updateReqVO 更新信息
     */
    void updateInpatientCourseRecord(@Valid InpatientCourseRecordSaveReqVO updateReqVO);

    /**
     * 删除病程记录
     *
     * @param id 编号
     */
    void deleteInpatientCourseRecord(Long id);

    /**
    * 批量删除病程记录
    *
    * @param ids 编号
    */
    void deleteInpatientCourseRecordListByIds(List<Long> ids);

    /**
     * 获得病程记录
     *
     * @param id 编号
     * @return 病程记录
     */
    InpatientCourseRecordDO getInpatientCourseRecord(Long id);

    /**
     * 获得病程记录分页
     *
     * @param pageReqVO 分页查询
     * @return 病程记录分页
     */
    PageResult<InpatientCourseRecordDO> getInpatientCourseRecordPage(InpatientCourseRecordPageReqVO pageReqVO);

}