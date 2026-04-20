package cn.iocoder.yudao.module.hospital.dal.dataobject.drugoutbound;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閼筋垰鎼ч崙鍝勭氨 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_drug_outbound")
@KeySequence("biz_drug_outbound_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugOutboundDO extends TenantBaseDO {

    /**
     * 閸戝搫绨盜D
     */
    @TableId
    private Long outboundId;
    /**
     * 閸戝搫绨遍崡鏇炲娇
     */
    private String outboundNo;
    /**
     * 閼筋垰鎼D
     */
    private Long drugId;
    /**
     * 閸戝搫绨辩猾璇茬€?0闂傘劏鐦?1娴ｅ繘娅?2閹躲儱绨?3鐠嬪啯瀚?     */
    private String outboundType;
    /**
     * 閸忓疇浠圛D
     */
    private Long relatedId;
    /**
     * 閸戝搫绨遍弫浼村櫤
     */
    private Integer quantity;
    /**
     * 閸戝搫绨遍崡鏇氱幆
     */
    private BigDecimal unitPrice;
    /**
     * 閸戝搫绨遍幀濠氬櫨妫?     */
    private BigDecimal totalPrice;
    /**
     * 閸戝搫绨遍弮鍫曟？
     */
    private LocalDateTime outboundTime;
    /**
     * 閸戝搫绨辨禍鍝勬喅ID
     */
    private Long outboundUserId;
    /**
     * 閹恒儲鏁规禍鍝勬喅ID
     */
    private Long receiveUserId;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

