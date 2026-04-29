package cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientdrugdelivery;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 娴ｅ繘娅岄崣鎴ｅ祩 DO
 *
 * @author Linli
 */
@TableName("biz_inpatient_drug_delivery")
@KeySequence("biz_inpatient_drug_delivery_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閿?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientDrugDeliveryDO extends HospitalTenantBaseDO {

    /**
     * 閸欐垼宓侷D
     */
    @TableId
    private Long deliveryId;
    /**
     * 娴ｅ繘娅孖D
     */
    private Long inpatientId;
    /**
     * 閸栬妲篒D
     */
    private Long adviceId;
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
     * 閸欐垼宓傞弫浼村櫤
     */
    private Integer quantity;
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
     * 閸欐垼宓傞弮鍫曟？
     */
    private LocalDateTime deliveryTime;
    /**
     * 閸欐垼宓傞懡顖氱瑎ID
     */
    private Long pharmacistId;
    /**
     * 妫板棜宓傞幎銈咃紜ID
     */
    private Long nurseId;
    /**
     * 婢跺洦鏁?
     */
    private String remark;

} 


