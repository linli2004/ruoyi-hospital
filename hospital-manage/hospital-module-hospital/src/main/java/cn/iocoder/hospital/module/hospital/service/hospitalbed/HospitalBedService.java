package cn.iocoder.hospital.module.hospital.service.hospitalbed;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.hospitalbed.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.hospitalbed.HospitalBedDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 病床 Service 接口
 *
 * @author Linli
 */
public interface HospitalBedService {

    /**
     * 创建病床
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBed(@Valid HospitalBedSaveReqVO createReqVO);

    /**
     * 更新病床
     *
     * @param updateReqVO 更新信息
     */
    void updateBed(@Valid HospitalBedSaveReqVO updateReqVO);

    /**
     * 删除病床
     *
     * @param id 编号
     */
    void deleteBed(Long id);

    /**
    * 批量删除病床
    *
    * @param ids 编号
    */
    void deleteBedListByIds(List<Long> ids);

    /**
     * 获得病床
     *
     * @param id 编号
     * @return 病床
     */
    HospitalBedDO getBed(Long id);

    /**
     * 获得病床分页
     *
     * @param pageReqVO 分页查询
     * @return 病床分页
     */
    PageResult<HospitalBedDO> getBedPage(HospitalBedPageReqVO pageReqVO);

}