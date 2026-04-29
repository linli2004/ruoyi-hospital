package cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionitem;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 婵?濡ょ姴鐭傞妴宥夋儎?DO
 *
 * @author Linli
 */
@TableName("biz_inspection_item")
@KeySequence("biz_inspection_item_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectionItemDO extends HospitalTenantBaseDO {

    /**
     * 婵?濡ょ姴鐭傞妴宥夋儎閻⑩偓D
     */
    @TableId
    private Long itemId;
    /**
     * 婵?濡ょ姴鐭傞妴宥夋儎椤斿墽妞介柛?     */
    private String itemNo;
    /**
     * 婵?濡ょ姴鐭傞妴宥夋儎椤斿吋鍊崇紒?     */
    private String itemName;
    /**
     * 婵?濡ょ姴鐬肩悮顐﹀垂?     */
    private String itemType;
    /**
     * 婵?濡ょ姴鐭侀崹鍌炴偨?     */
    private BigDecimal itemPrice;
    /**
     * 婵?濡ょ姴鐭傞妴宥夋儎椤旇棄浼庨弶?     */
    private String itemDesc;
    /**
     * 闁绘鍩??0闁告凹鍨抽弫?1缂佸倷鑳堕弫?     */
    private String status;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


