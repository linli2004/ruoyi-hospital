package cn.iocoder.yudao.module.hospital.dal.dataobject.supplier;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 娓氭稑绨查崯?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_supplier")
@KeySequence("biz_supplier_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDO extends TenantBaseDO {

    /**
     * 娓氭稑绨查崯鍜篋
     */
    @TableId
    private Long supplierId;
    /**
     * 娓氭稑绨查崯鍡楁倳缁?     */
    private String supplierName;
    /**
     * 閼辨梻閮存禍?     */
    private String contactPerson;
    /**
     * 閼辨梻閮撮悽浣冪樈
     */
    private String phone;
    /**
     * 娓氭稑绨查崯鍡楁勾閸?
     */
    private String address;
    /**
     * 鐠у嫯宸濈拠浣峰姛鐠侯垰绶?     */
    private String qualification;
    /**
     * 鐠у嫯宸濋張澶嬫櫏閺?     */
    private LocalDate qualificationExpire;
    /**
     * 娣囷紕鏁ょ粵澶岄獓 0娑?閼?1閼诡垰銈?2娴兼顫?     */
    private String creditRating;
    /**
     * 閻樿埖??0濮濓絽鐖?1閺嗗倸浠?2缂佸牊顒?     */
    private String status;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

