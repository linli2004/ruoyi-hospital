package cn.iocoder.hospital.manage.xxl.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("biz_supplier")
public class SupplierDO {
    @TableId
    private Long supplierId;
    private String supplierName;
    private String supplierCode;
    private String contactPerson;
    private String contactPhone;
    private String email;
    private String address;
    private String licenseNo;
    private LocalDateTime licenceExpiry;
    private String businessScope;
    private String supplierType;
    private String status;
    private String remark;
    private Long tenantId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String creator;
    private String updater;
    private Integer deleted;
    private String phone;
    private String qualification;
    private LocalDate qualificationExpire;
    private String creditRating;
    private String createBy;
    private String updateBy;
}
