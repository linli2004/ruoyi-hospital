package cn.iocoder.hospital.module.hospital.dal.dataobject.base;

import com.baomidou.mybatisplus.annotation.TableField;
import cn.iocoder.hospital.framework.tenant.core.db.TenantBaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * hospital 模块专用基础 DO，兼容 create_by / update_by 字段。
 */
@Data
@EqualsAndHashCode(callSuper = true)
public abstract class HospitalTenantBaseDO extends TenantBaseDO {

    @TableField("create_by")
    private String createBy;

    @TableField("update_by")
    private String updateBy;

}
