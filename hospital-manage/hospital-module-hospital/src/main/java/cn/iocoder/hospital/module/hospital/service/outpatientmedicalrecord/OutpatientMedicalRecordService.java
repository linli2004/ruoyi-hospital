package cn.iocoder.hospital.module.hospital.service.outpatientmedicalrecord;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.outpatientmedicalrecord.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientmedicalrecord.OutpatientMedicalRecordDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 门诊病历 Service 接口
 *
 * @author Linli
 */
public interface OutpatientMedicalRecordService {

    /**
     * 创建门诊病历
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOutpatientMedicalRecord(@Valid OutpatientMedicalRecordSaveReqVO createReqVO);

    /**
     * 更新门诊病历
     *
     * @param updateReqVO 更新信息
     */
    void updateOutpatientMedicalRecord(@Valid OutpatientMedicalRecordSaveReqVO updateReqVO);

    /**
     * 删除门诊病历
     *
     * @param id 编号
     */
    void deleteOutpatientMedicalRecord(Long id);

    /**
    * 批量删除门诊病历
    *
    * @param ids 编号
    */
    void deleteOutpatientMedicalRecordListByIds(List<Long> ids);

    /**
     * 获得门诊病历
     *
     * @param id 编号
     * @return 门诊病历
     */
    OutpatientMedicalRecordDO getOutpatientMedicalRecord(Long id);

    /**
     * 获得门诊病历分页
     *
     * @param pageReqVO 分页查询
     * @return 门诊病历分页
     */
    PageResult<OutpatientMedicalRecordDO> getOutpatientMedicalRecordPage(OutpatientMedicalRecordPageReqVO pageReqVO);

}