package cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientsettlement;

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
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 濞达絽绻樺▍宀€绱掗幘鍓佹毈 DO
 *
 * @author Linli
 */
@TableName("biz_inpatient_settlement")
@KeySequence("biz_inpatient_settlement_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientSettlementDO extends HospitalTenantBaseDO {

    /**
     * 缂備焦鎸鹃悾绫孌
     */
    @TableId
    private Long settlementId;
    /**
     * 濞达絽绻樺▍瀛朌
     */
    private Long inpatientId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 缂備焦鎸鹃悾濠氬础閺囩偛濞?
     */
    private String settlementNo;
    /**
     * 閹兼潙锕ｇ紞鍛嫻?     */
    private BigDecimal bedFee;
    /**
     * 闁肩瓔鍨伴幖褏鎷?     */
    private BigDecimal drugFee;
    /**
     * 婵?闁哄被鍎撮崹?     */
    private BigDecimal checkFee;
    /**
     * 閻犲洤锕﹂弸鐔烘嫻?     */
    private BigDecimal treatmentFee;
    /**
     * 闁硅翰鍊楅幃濠勬嫻?     */
    private BigDecimal nursingFee;
    /**
     * 闁稿繑婀圭划顒傛嫻閸︻厽鏆?
     */
    private BigDecimal otherFee;
    /**
     * 闁诡剚妲掗崹鍌炴偨?     */
    private BigDecimal totalFee;
    /**
     * 鐎规瓕寮撳锕傚箮婵傜娅?
     */
    private BigDecimal deposit;
    /**
     * 閹煎瓨鏌х划顖滄嫻閸︻厽鏆?
     */
    private BigDecimal payableFee;
    /**
     * 閻庡湱鍋樼划顖滄嫻閸︻厽鏆?
     */
    private BigDecimal paidFee;
    /**
     * 闂?婵炲棝绠栭崳鐐紣?     */
    private BigDecimal refundFee;
    /**
     * 闁衡偓椤栨瑧甯涢柡鍌滄嚀缁?0闁绘粈鍗抽崳?1鐎甸偊鍠曟穱?2闁衡偓椤栨瑧甯涢悗?3闁告牞顔婄换?     */
    private String payType;
    /**
     * 缂備焦鎸鹃悾濠氬籍閸洘锛?
     */
    private LocalDateTime settlementTime;
    /**
     * 缂備焦鎸鹃悾缁樼閸濆嫭鍠匢D
     */
    private Long settlementUserId;
    /**
     * 闁告瑦鍨归妶銊х磽閺嵮冨▏
     */
    private String invoiceNo;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


