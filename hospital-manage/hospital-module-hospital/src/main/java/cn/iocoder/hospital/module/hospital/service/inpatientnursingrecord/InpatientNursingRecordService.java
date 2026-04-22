package cn.iocoder.hospital.module.hospital.service.inpatientnursingrecord;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inpatientnursingrecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientnursingrecord.InpatientNursingRecordDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 住院护理记录 Service 接口
 *
 * @author Linli
 */
public interface InpatientNursingRecordService {

    /**
     * 创建住院护理记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInpatientNursingRecord(@Valid InpatientNursingRecordSaveReqVO createReqVO);

    /**
     * 更新住院护理记录
     *
     * @param updateReqVO 更新信息
     */
    void updateInpatientNursingRecord(@Valid InpatientNursingRecordSaveReqVO updateReqVO);

    /**
     * 删除住院护理记录
     *
     * @param id 编号
     */
    void deleteInpatientNursingRecord(Long id);

    /**
    * 批量删除住院护理记录
    *
    * @param ids 编号
    */
    void deleteInpatientNursingRecordListByIds(List<Long> ids);

    /**
     * 获得住院护理记录
     *
     * @param id 编号
     * @return 住院护理记录
     */
    InpatientNursingRecordDO getInpatientNursingRecord(Long id);

    /**
     * 获得住院护理记录分页
     *
     * @param pageReqVO 分页查询
     * @return 住院护理记录分页
     */
    PageResult<InpatientNursingRecordDO> getInpatientNursingRecordPage(InpatientNursingRecordPageReqVO pageReqVO);

}