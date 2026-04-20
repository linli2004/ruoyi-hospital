package cn.iocoder.yudao.module.hospital.dal.dataobject.druginbound;

import lombok.*;

import java.time.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閼筋垰鎼ч崗銉ョ氨 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_drug_inbound")
@KeySequence("biz_drug_inbound_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugInboundDO extends TenantBaseDO {

    /**
     * 閸忋儱绨盜D
     */
    @TableId
    private Long inboundId;
    /**
     * 閸忋儱绨遍崡鏇炲娇
     */
    private String inboundNo;
    /**
     * 閼筋垰鎼D
     */
    private Long drugId;
    /**
     * 娓氭稑绨查崯鍜篋
     */
    private Long supplierId;
    /**
     * 閸忋儱绨遍弫浼村櫤
     */
    private Integer quantity;
    /**
     * 閸忋儱绨遍崡鏇氱幆
     */
    private BigDecimal unitPrice;
    /**
     * 閸忋儱绨遍幀濠氬櫨妫?     */
    private BigDecimal totalPrice;
    /**
     * 閸忋儱绨遍弮鍫曟？
     */
    private LocalDateTime inboundTime;
    /**
     * 閼筋垰鎼ч張澶嬫櫏閺?     */
    private LocalDate expireDate;
    /**
     * 閸忋儱绨辨禍鍝勬喅ID
     */
    private Long inboundUserId;
    /**
     * 鐎光剝鐗虫禍鍝勬喅ID
     */
    private Long checkUserId;
    /**
     * 鐎光剝鐗抽弮鍫曟？
     */
    private LocalDateTime checkTime;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

