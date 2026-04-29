package cn.iocoder.hospital.module.hospital.service.patientfollow;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.patientfollow.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.patientfollow.PatientFollowDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 患者随访 Service 接口
 *
 * @author Linli
 */
public interface PatientFollowService {

    /**
     * 创建患者随访
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatientFollow(@Valid PatientFollowSaveReqVO createReqVO);

    /**
     * 更新患者随访
     *
     * @param updateReqVO 更新信息
     */
    void updatePatientFollow(@Valid PatientFollowSaveReqVO updateReqVO);

    /**
     * 删除患者随访
     *
     * @param id 编号
     */
    void deletePatientFollow(Long id);

    /**
    * 批量删除患者随访
    *
    * @param ids 编号
    */
    void deletePatientFollowListByIds(List<Long> ids);

    /**
     * 获得患者随访
     *
     * @param id 编号
     * @return 患者随访
     */
    PatientFollowDO getPatientFollow(Long id);

    /**
     * 获得患者随访分页
     *
     * @param pageReqVO 分页查询
     * @return 患者随访分页
     */
    PageResult<PatientFollowDO> getPatientFollowPage(PatientFollowPageReqVO pageReqVO);

}