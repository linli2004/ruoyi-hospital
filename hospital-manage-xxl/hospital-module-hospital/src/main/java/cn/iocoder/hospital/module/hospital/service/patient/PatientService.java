package cn.iocoder.hospital.module.hospital.service.patient;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.patient.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.patient.PatientDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 患者信息 Service 接口
 *
 * @author Linli
 */
public interface PatientService {

    /**
     * 创建患者信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatient(@Valid PatientSaveReqVO createReqVO);

    /**
     * 更新患者信息
     *
     * @param updateReqVO 更新信息
     */
    void updatePatient(@Valid PatientSaveReqVO updateReqVO);

    /**
     * 删除患者信息
     *
     * @param id 编号
     */
    void deletePatient(Long id);

    /**
    * 批量删除患者信息
    *
    * @param ids 编号
    */
    void deletePatientListByIds(List<Long> ids);

    /**
     * 获得患者信息
     *
     * @param id 编号
     * @return 患者信息
     */
    PatientDO getPatient(Long id);

    /**
     * 获得患者信息分页
     *
     * @param pageReqVO 分页查询
     * @return 患者信息分页
     */
    PageResult<PatientDO> getPatientPage(PatientPageReqVO pageReqVO);

}