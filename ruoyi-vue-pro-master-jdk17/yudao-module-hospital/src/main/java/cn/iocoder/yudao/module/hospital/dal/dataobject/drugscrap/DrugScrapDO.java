package cn.iocoder.yudao.module.hospital.dal.dataobject.drugscrap;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閼筋垰鎼ч幎銉ョ熬 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_drug_scrap")
@KeySequence("biz_drug_scrap_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugScrapDO extends TenantBaseDO {

    /**
     * 閹躲儱绨綢D
     */
    @TableId
    private Long scrapId;
    /**
     * 閹躲儱绨鹃崡鏇炲娇
     */
    private String scrapNo;
    /**
     * 閼筋垰鎼D
     */
    private Long drugId;
    /**
     * 閹躲儱绨鹃弫浼村櫤
     */
    private Integer quantity;
    /**
     * 閹躲儱绨鹃崢鐔锋礈
     */
    private String scrapReason;
    /**
     * 閹躲儱绨鹃弮鍫曟？
     */
    private LocalDateTime scrapTime;
    /**
     * 閹躲儱绨炬禍鍝勬喅ID
     */
    private Long scrapUserId;
    /**
     * 鐎光剝澹掓禍鍝勬喅ID
     */
    private Long approveUserId;
    /**
     * 鐎光剝澹掗弮鍫曟？
     */
    private LocalDateTime approveTime;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

