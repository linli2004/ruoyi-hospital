package cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientcharge;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 闂傘劏鐦栭弨鎯板瀭 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_outpatient_charge")
@KeySequence("biz_outpatient_charge_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientChargeDO extends TenantBaseDO {

    /**
     * 閺€鎯板瀭ID
     */
    @TableId
    private Long chargeId;
    /**
     * 閹稿倸褰縄D
     */
    private Long registrationId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 閺€鎯板瀭閸楁洖褰?     */
    private String chargeNo;
    /**
     * 閹稿倸褰跨拹?     */
    private BigDecimal registrationFee;
    /**
     * 閼筋垰鎼х拹?     */
    private BigDecimal drugFee;
    /**
     * 濡?閺屻儴鍨?     */
    private BigDecimal checkFee;
    /**
     * 閹槒鍨傞悽?     */
    private BigDecimal totalFee;
    /**
     * 閺€顖欑帛閺傜懓绱?0閻滀即鍣?1瀵邦喕淇?2閺€顖欑帛鐎?3閸栬绻?     */
    private String payType;
    /**
     * 閺€顖欑帛閻樿埖??0閺堫亝鏁禒?1瀹稿弶鏁禒?2瀹告煡??濞?     */
    private String payStatus;
    /**
     * 閺€顖欑帛閺冨爼妫?     */
    private LocalDateTime payTime;
    /**
     * 闁?濞嗙偓妞傞梻?     */
    private LocalDateTime refundTime;
    /**
     * 闁?濞嗘儳甯崶?     */
    private String refundReason;
    /**
     * 閺€鎯板瀭娴滃搫鎲矷D
     */
    private Long chargeUserId;
    /**
     * 閸欐垹銈ㄧ紓鏍у娇
     */
    private String invoiceNo;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

