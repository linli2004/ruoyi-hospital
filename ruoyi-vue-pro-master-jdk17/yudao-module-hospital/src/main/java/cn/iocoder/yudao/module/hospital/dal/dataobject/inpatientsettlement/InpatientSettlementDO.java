package cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientsettlement;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 娴ｅ繘娅岀紒鎾剁暬 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_inpatient_settlement")
@KeySequence("biz_inpatient_settlement_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientSettlementDO extends TenantBaseDO {

    /**
     * 缂佹挾鐣籌D
     */
    @TableId
    private Long settlementId;
    /**
     * 娴ｅ繘娅孖D
     */
    private Long inpatientId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 缂佹挾鐣婚崡鏇炲娇
     */
    private String settlementNo;
    /**
     * 鎼村﹣缍呯拹?     */
    private BigDecimal bedFee;
    /**
     * 閼筋垰鎼х拹?     */
    private BigDecimal drugFee;
    /**
     * 濡?閺屻儴鍨?     */
    private BigDecimal checkFee;
    /**
     * 鐠囧﹦鏋熺拹?     */
    private BigDecimal treatmentFee;
    /**
     * 閹躲倗鎮婄拹?     */
    private BigDecimal nursingFee;
    /**
     * 閸忔湹绮拹鍦暏
     */
    private BigDecimal otherFee;
    /**
     * 閹槒鍨傞悽?     */
    private BigDecimal totalFee;
    /**
     * 瀹歌弓姘﹂幎濂稿櫨
     */
    private BigDecimal deposit;
    /**
     * 鎼存柧绮拹鍦暏
     */
    private BigDecimal payableFee;
    /**
     * 鐎圭偘绮拹鍦暏
     */
    private BigDecimal paidFee;
    /**
     * 闁?濞嗛箖鍣炬０?     */
    private BigDecimal refundFee;
    /**
     * 閺€顖欑帛閺傜懓绱?0閻滀即鍣?1瀵邦喕淇?2閺€顖欑帛鐎?3閸栬绻?     */
    private String payType;
    /**
     * 缂佹挾鐣婚弮鍫曟？
     */
    private LocalDateTime settlementTime;
    /**
     * 缂佹挾鐣绘禍鍝勬喅ID
     */
    private Long settlementUserId;
    /**
     * 閸欐垹銈ㄧ紓鏍у娇
     */
    private String invoiceNo;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

