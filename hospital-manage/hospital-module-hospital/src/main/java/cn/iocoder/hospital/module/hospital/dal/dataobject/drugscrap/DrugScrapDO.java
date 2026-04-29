package cn.iocoder.hospital.module.hospital.dal.dataobject.drugscrap;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁肩瓔鍨伴幖褔骞庨妷銉х啲 DO
 *
 * @author Linli
 */
@TableName("biz_drug_scrap")
@KeySequence("biz_drug_scrap_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugScrapDO extends HospitalTenantBaseDO {

    /**
     * 闁硅翰鍎辩花缍
     */
    @TableId
    private Long scrapId;
    /**
     * 闁硅翰鍎辩花楣冨础閺囩偛濞?
     */
    private String scrapNo;
    /**
     * 闁肩瓔鍨伴幖顪廌
     */
    private Long drugId;
    /**
     * 闁硅翰鍎辩花楣冨极娴兼潙娅?
     */
    private Integer quantity;
    /**
     * 闁硅翰鍎辩花楣冨储閻旈攱绀?
     */
    private String scrapReason;
    /**
     * 闁硅翰鍎辩花楣冨籍閸洘锛?
     */
    private LocalDateTime scrapTime;
    /**
     * 闁硅翰鍎辩花鐐閸濆嫭鍠匢D
     */
    private Long scrapUserId;
    /**
     * 閻庡厜鍓濇竟鎺撶閸濆嫭鍠匢D
     */
    private Long approveUserId;
    /**
     * 閻庡厜鍓濇竟鎺楀籍閸洘锛?
     */
    private LocalDateTime approveTime;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


