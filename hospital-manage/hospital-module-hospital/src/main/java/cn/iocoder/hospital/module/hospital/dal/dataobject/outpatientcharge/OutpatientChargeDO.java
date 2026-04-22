package cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientcharge;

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
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闂傚倶鍔忛惁鏍绩閹澘鐎?DO
 *
 * @author Linli
 */
@TableName("biz_outpatient_charge")
@KeySequence("biz_outpatient_charge_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientChargeDO extends HospitalTenantBaseDO {

    /**
     * 闁衡偓閹澘鐎璉D
     */
    @TableId
    private Long chargeId;
    /**
     * 闁圭鍊歌ぐ绺凞
     */
    private Long registrationId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 闁衡偓閹澘鐎柛妤佹礀瑜?     */
    private String chargeNo;
    /**
     * 闁圭鍊歌ぐ璺ㄦ嫻?     */
    private BigDecimal registrationFee;
    /**
     * 闁肩瓔鍨伴幖褏鎷?     */
    private BigDecimal drugFee;
    /**
     * 婵?闁哄被鍎撮崹?     */
    private BigDecimal checkFee;
    /**
     * 闁诡剚妲掗崹鍌炴偨?     */
    private BigDecimal totalFee;
    /**
     * 闁衡偓椤栨瑧甯涢柡鍌滄嚀缁?0闁绘粈鍗抽崳?1鐎甸偊鍠曟穱?2闁衡偓椤栨瑧甯涢悗?3闁告牞顔婄换?     */
    private String payType;
    /**
     * 闁衡偓椤栨瑧甯涢柣妯垮煐??0闁哄牜浜濋弫顔界?1鐎圭寮堕弫顔界?2鐎瑰憡鐓??婵?     */
    private String payStatus;
    /**
     * 闁衡偓椤栨瑧甯涢柡鍐ㄧ埣濡?     */
    private LocalDateTime payTime;
    /**
     * 闂?婵炲棛鍋撳鍌炴⒒?     */
    private LocalDateTime refundTime;
    /**
     * 闂?婵炲棙鍎崇敮顐﹀炊?     */
    private String refundReason;
    /**
     * 闁衡偓閹澘鐎ù婊冩惈閹茬煼D
     */
    private Long chargeUserId;
    /**
     * 闁告瑦鍨归妶銊х磽閺嵮冨▏
     */
    private String invoiceNo;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


