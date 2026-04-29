package cn.iocoder.hospital.module.hospital.service.inspectionitem;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.hospital.module.hospital.controller.admin.inspectionitem.vo.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionitem.InspectionItemDO;
import cn.iocoder.hospital.framework.common.pojo.PageResult;
import cn.iocoder.hospital.framework.common.pojo.PageParam;

/**
 * 检验项目 Service 接口
 *
 * @author Linli
 */
public interface InspectionItemService {

    /**
     * 创建检验项目
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectionItem(@Valid InspectionItemSaveReqVO createReqVO);

    /**
     * 更新检验项目
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectionItem(@Valid InspectionItemSaveReqVO updateReqVO);

    /**
     * 删除检验项目
     *
     * @param id 编号
     */
    void deleteInspectionItem(Long id);

    /**
    * 批量删除检验项目
    *
    * @param ids 编号
    */
    void deleteInspectionItemListByIds(List<Long> ids);

    /**
     * 获得检验项目
     *
     * @param id 编号
     * @return 检验项目
     */
    InspectionItemDO getInspectionItem(Long id);

    /**
     * 获得检验项目分页
     *
     * @param pageReqVO 分页查询
     * @return 检验项目分页
     */
    PageResult<InspectionItemDO> getInspectionItemPage(InspectionItemPageReqVO pageReqVO);

}