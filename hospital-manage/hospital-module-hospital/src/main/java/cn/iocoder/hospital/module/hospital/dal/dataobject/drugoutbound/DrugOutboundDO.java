package cn.iocoder.hospital.module.hospital.dal.dataobject.drugoutbound;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁肩瓔鍨伴幖褔宕欓崫鍕皑 DO
 *
 * @author Linli
 */
@TableName("biz_drug_outbound")
@KeySequence("biz_drug_outbound_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugOutboundDO extends HospitalTenantBaseDO {

    /**
     * 闁告垵鎼花鐩淒
     */
    @TableId
    private Long outboundId;
    /**
     * 闁告垵鎼花閬嶅础閺囩偛濞?
     */
    private String outboundNo;
    /**
     * 闁肩瓔鍨伴幖顪廌
     */
    private Long drugId;
    /**
     * 闁告垵鎼花杈╃尵鐠囪尙鈧?0闂傚倶鍔忛惁?1濞达絽绻樺▍?2闁硅翰鍎辩花?3閻犲鍟€?     */
    private String outboundType;
    /**
     * 闁稿繐鐤囨禒鍦汥
     */
    private Long relatedId;
    /**
     * 闁告垵鎼花閬嶅极娴兼潙娅?
     */
    private Integer quantity;
    /**
     * 闁告垵鎼花閬嶅础閺囨氨骞?
     */
    private BigDecimal unitPrice;
    /**
     * 闁告垵鎼花閬嶅箑婵犳艾娅ㄥΛ?     */
    private BigDecimal totalPrice;
    /**
     * 闁告垵鎼花閬嶅籍閸洘锛?
     */
    private LocalDateTime outboundTime;
    /**
     * 闁告垵鎼花杈ㄧ閸濆嫭鍠匢D
     */
    private Long outboundUserId;
    /**
     * 闁规亽鍎查弫瑙勭閸濆嫭鍠匢D
     */
    private Long receiveUserId;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


