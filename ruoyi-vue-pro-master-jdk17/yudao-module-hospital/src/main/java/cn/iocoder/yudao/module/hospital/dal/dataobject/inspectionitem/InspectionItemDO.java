package cn.iocoder.yudao.module.hospital.dal.dataobject.inspectionitem;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 濡?妤犲矂銆嶉惄?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_inspection_item")
@KeySequence("biz_inspection_item_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectionItemDO extends TenantBaseDO {

    /**
     * 濡?妤犲矂銆嶉惄鐢€D
     */
    @TableId
    private Long itemId;
    /**
     * 濡?妤犲矂銆嶉惄顔剧椽閸?     */
    private String itemNo;
    /**
     * 濡?妤犲矂銆嶉惄顔兼倳缁?     */
    private String itemName;
    /**
     * 濡?妤犲瞼琚崹?     */
    private String itemType;
    /**
     * 濡?妤犲矁鍨傞悽?     */
    private BigDecimal itemPrice;
    /**
     * 濡?妤犲矂銆嶉惄顔藉伎鏉?     */
    private String itemDesc;
    /**
     * 閻樿埖??0閸氼垳鏁?1缁備胶鏁?     */
    private String status;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

