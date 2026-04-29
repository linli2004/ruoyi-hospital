package cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescriptionitem;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 婢跺嫭鏌熼弰搴ｇ矎 DO
 *
 * @author Linli
 */
@TableName("biz_outpatient_prescription_item")
@KeySequence("biz_outpatient_prescription_item_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閿?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientPrescriptionItemDO extends HospitalTenantBaseDO {

    /**
     * 婢跺嫭鏌熼弰搴ｇ矎ID
     */
    @TableId
    private Long itemId;
    /**
     * 婢跺嫭鏌烮D
     */
    private Long prescriptionId;
    /**
     * 閼筋垰鎼D
     */
    private Long drugId;
    /**
     * 閼筋垰鎼ч崥宥囆?
     */
    private String drugName;
    /**
     * 閼筋垰鎼х憴鍕壐
     */
    private String specification;
    /**
     * 閸撳倿鍣?
     */
    private BigDecimal dosage;
    /**
     * 閸撳倿鍣洪崡鏇氱秴
     */
    private String dosageUnit;
    /**
     * 閻劍纭?
     */
    @TableField("`usage`")
    private String usage;
    /**
     * 閻劏宓傛０鎴犲芳
     */
    private String usageFrequency;
    /**
     * 閻ゆ鈻?閿?     */
    private Integer course;
    /**
     * 閼筋垰鎼ч弫浼村櫤
     */
    private Integer quantity;
    /**
     * 閼筋垰鎼ч崡鏇氱幆
     */
    private BigDecimal unitPrice;
    /**
     * 閺勫海绮忛幀濠氬櫨閿?     */
    private BigDecimal totalPrice;
    /**
     * 婢跺洦鏁?
     */
    private String remark;

} 


