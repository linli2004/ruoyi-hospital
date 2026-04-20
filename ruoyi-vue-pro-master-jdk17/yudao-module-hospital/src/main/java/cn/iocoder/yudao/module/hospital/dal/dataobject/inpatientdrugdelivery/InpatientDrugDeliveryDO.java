package cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientdrugdelivery;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 浣忛櫌鍙戣嵂 DO
 *
 * @author 鏋楁紦
 */
@TableName("biz_inpatient_drug_delivery")
@KeySequence("biz_inpatient_drug_delivery_seq") // 鐢ㄤ簬 Oracle銆丳ostgreSQL銆並ingbase銆丏B2銆丠2 鏁版嵁搴撶殑涓婚敭鑷銆傚鏋滄槸 MySQL 绛夋暟鎹簱锛屽彲涓嶅啓锟?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientDrugDeliveryDO extends TenantBaseDO {

    /**
     * 鍙戣嵂ID
     */
    @TableId
    private Long deliveryId;
    /**
     * 浣忛櫌ID
     */
    private Long inpatientId;
    /**
     * 鍖诲槺ID
     */
    private Long adviceId;
    /**
     * 鑽搧ID
     */
    private Long drugId;
    /**
     * 鑽搧鍚嶇О
     */
    private String drugName;
    /**
     * 鑽搧瑙勬牸
     */
    private String specification;
    /**
     * 鍙戣嵂鏁伴噺
     */
    private Integer quantity;
    /**
     * 鍓傞噺
     */
    private BigDecimal dosage;
    /**
     * 鍓傞噺鍗曚綅
     */
    private String dosageUnit;
    /**
     * 鐢ㄦ硶
     */
    @TableField("`usage`")
    private String usage;
    /**
     * 鍙戣嵂鏃堕棿
     */
    private LocalDateTime deliveryTime;
    /**
     * 鍙戣嵂鑽笀ID
     */
    private Long pharmacistId;
    /**
     * 棰嗚嵂鎶ゅ＋ID
     */
    private Long nurseId;
    /**
     * 澶囨敞
     */
    private String remark;

} 

