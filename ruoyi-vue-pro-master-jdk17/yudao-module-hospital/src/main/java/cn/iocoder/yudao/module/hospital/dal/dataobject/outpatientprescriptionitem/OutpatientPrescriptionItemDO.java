package cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientprescriptionitem;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 澶勬柟鏄庣粏 DO
 *
 * @author 鏋楁紦
 */
@TableName("biz_outpatient_prescription_item")
@KeySequence("biz_outpatient_prescription_item_seq") // 鐢ㄤ簬 Oracle銆丳ostgreSQL銆並ingbase銆丏B2銆丠2 鏁版嵁搴撶殑涓婚敭鑷銆傚鏋滄槸 MySQL 绛夋暟鎹簱锛屽彲涓嶅啓锟?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientPrescriptionItemDO extends TenantBaseDO {

    /**
     * 澶勬柟鏄庣粏ID
     */
    @TableId
    private Long itemId;
    /**
     * 澶勬柟ID
     */
    private Long prescriptionId;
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
     * 鐢ㄨ嵂棰戠巼
     */
    private String usageFrequency;
    /**
     * 鐤楃▼ 锟?     */
    private Integer course;
    /**
     * 鑽搧鏁伴噺
     */
    private Integer quantity;
    /**
     * 鑽搧鍗曚环
     */
    private BigDecimal unitPrice;
    /**
     * 鏄庣粏鎬婚噾锟?     */
    private BigDecimal totalPrice;
    /**
     * 澶囨敞
     */
    private String remark;

} 

