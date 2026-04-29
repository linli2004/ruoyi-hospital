package cn.iocoder.hospital.module.hospital.dal.dataobject.drug;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁肩瓔鍨伴幖?DO
 *
 * @author Linli
 */
@TableName("biz_drug")
@KeySequence("biz_drug_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugDO extends HospitalTenantBaseDO {

    /**
     * 闁肩瓔鍨伴幖顪廌
     */
    @TableId
    private Long drugId;
    /**
     * 闁肩瓔鍨伴幖褏绱撻弽褍濞?
     */
    private String drugNo;
    /**
     * 闁肩瓔鍨伴幖褔宕ュ鍥?     */
    private String drugName;
    /**
     * 闁肩瓔鍨伴幖褏鎲撮崟顒傚
     */
    private String specification;
    /**
     * 闁汇垻鍠嶆鍥储閸屾凹鍟€
     */
    private String manufacturer;
    /**
     * 闁告挸鍊搁悗?     */
    private String dosageForm;
    /**
     * 闁肩瓔鍨伴幖褏鐚剧拠鎻掔劶
     */
    private String drugType;
    /**
     * 闁告娲戠紞?     */
    private String unit;
    /**
     * 闁告娲戦悳?     */
    private BigDecimal unitPrice;
    /**
     * 閹煎瓨鎸搁悺銊╁极娴兼潙娅?
     */
    private Integer stock;
    /**
     * 閹煎瓨鎸搁悺銊︼紣閸曨噮鍔呴梻鍐ㄧ墕??     */
    private Integer warningStock;
    /**
     * 闁哄牆顦伴弲銉╁嫉?     */
    private LocalDate expireDate;
    /**
     * 閺夆晛娲﹂弲閬嶅箵閹邦喓浠?
     */
    private String allergyTips;
    /**
     * 闁绘鍩??0婵繐绲介悥?1濞戞挸顑嗛悘?2閺夆晛娲﹀﹢?     */
    private String status;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


