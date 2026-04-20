package cn.iocoder.yudao.module.hospital.dal.dataobject.inspectionapply;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 濡?妤犲瞼鏁电拠?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_inspection_apply")
@KeySequence("biz_inspection_apply_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectionApplyDO extends TenantBaseDO {

    /**
     * 閻㈠疇顕崡鏃綝
     */
    @TableId
    private Long applyId;
    /**
     * 閻㈠疇顕崡鏇炲娇
     */
    private String applyNo;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 閸忓疇浠圛D 闂傘劏鐦?娴ｅ繘娅孖D
     */
    private Long relatedId;
    /**
     * 閻㈠疇顕猾璇茬€?0闂傘劏鐦?1娴ｅ繘娅?     */
    private String applyType;
    /**
     * 閻㈠疇顕粔鎴濐吇ID
     */
    private Long deptId;
    /**
     * 閻㈠疇顕崠鑽ゆ晸ID
     */
    private Long doctorId;
    /**
     * 閻㈠疇顕弮鍫曟？
     */
    private LocalDateTime applyTime;
    /**
     * 濡?妤犲矂銆嶉惄?     */
    private String inspectionItems;
    /**
     * 濡?妤犲本?鏄忓瀭閻?     */
    private BigDecimal totalPrice;
    /**
     * 閻樿埖??0瀵板懏顥呮?1濡?妤犲奔鑵?2瀹告彃鐣幋?3閸欐牗绉?     */
    private String status;
    /**
     * 濡?妤犲奔姹夐崨妤璂
     */
    private Long inspectionUserId;
    /**
     * 濡?妤犲苯鐣幋鎰闂?     */
    private LocalDateTime completeTime;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

