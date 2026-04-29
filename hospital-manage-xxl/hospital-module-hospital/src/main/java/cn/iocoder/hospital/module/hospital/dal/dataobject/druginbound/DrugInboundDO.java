package cn.iocoder.hospital.module.hospital.dal.dataobject.druginbound;

import lombok.*;

import java.time.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁肩瓔鍨伴幖褔宕楅妷銉ф皑 DO
 *
 * @author Linli
 */
@TableName("biz_drug_inbound")
@KeySequence("biz_drug_inbound_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugInboundDO extends HospitalTenantBaseDO {

    /**
     * 闁稿繈鍎辩花鐩淒
     */
    @TableId
    private Long inboundId;
    /**
     * 闁稿繈鍎辩花閬嶅础閺囩偛濞?
     */
    private String inboundNo;
    /**
     * 闁肩瓔鍨伴幖顪廌
     */
    private Long drugId;
    /**
     * 濞撴碍绋戠花鏌ュ疮閸滅瘚
     */
    private Long supplierId;
    /**
     * 闁稿繈鍎辩花閬嶅极娴兼潙娅?
     */
    private Integer quantity;
    /**
     * 闁稿繈鍎辩花閬嶅础閺囨氨骞?
     */
    private BigDecimal unitPrice;
    /**
     * 闁稿繈鍎辩花閬嶅箑婵犳艾娅ㄥΛ?     */
    private BigDecimal totalPrice;
    /**
     * 闁稿繈鍎辩花閬嶅籍閸洘锛?
     */
    private LocalDateTime inboundTime;
    /**
     * 闁肩瓔鍨伴幖褔寮垫径瀣珡闁?     */
    private LocalDate expireDate;
    /**
     * 闁稿繈鍎辩花杈ㄧ閸濆嫭鍠匢D
     */
    private Long inboundUserId;
    /**
     * 閻庡厜鍓濋悧铏閸濆嫭鍠匢D
     */
    private Long checkUserId;
    /**
     * 閻庡厜鍓濋悧鎶藉籍閸洘锛?
     */
    private LocalDateTime checkTime;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


