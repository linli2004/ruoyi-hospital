package cn.iocoder.yudao.module.hospital.dal.dataobject.drug;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閼筋垰鎼?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_drug")
@KeySequence("biz_drug_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugDO extends TenantBaseDO {

    /**
     * 閼筋垰鎼D
     */
    @TableId
    private Long drugId;
    /**
     * 閼筋垰鎼х紓鏍у娇
     */
    private String drugNo;
    /**
     * 閼筋垰鎼ч崥宥囆?     */
    private String drugName;
    /**
     * 閼筋垰鎼х憴鍕壐
     */
    private String specification;
    /**
     * 閻㈢喍楠囬崢鍌氼啀
     */
    private String manufacturer;
    /**
     * 閸撳倸鐎?     */
    private String dosageForm;
    /**
     * 閼筋垰鎼х猾璇插焼
     */
    private String drugType;
    /**
     * 閸楁洑缍?     */
    private String unit;
    /**
     * 閸楁洑鐜?     */
    private BigDecimal unitPrice;
    /**
     * 鎼存挸鐡ㄩ弫浼村櫤
     */
    private Integer stock;
    /**
     * 鎼存挸鐡ㄦ０鍕劅闂冨牆??     */
    private Integer warningStock;
    /**
     * 閺堝鏅ラ張?     */
    private LocalDate expireDate;
    /**
     * 鏉╁洦鏅遍幓鎰仛
     */
    private String allergyTips;
    /**
     * 閻樿埖??0濮濓絽鐖?1娑撳鐏?2鏉╁洦婀?     */
    private String status;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

