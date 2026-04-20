package cn.iocoder.yudao.module.hospital.dal.dataobject.inspectionreport;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 濡?妤犲本濮ら崨?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_inspection_report")
@KeySequence("biz_inspection_report_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectionReportDO extends TenantBaseDO {

    /**
     * 閹躲儱鎲D
     */
    @TableId
    private Long reportId;
    /**
     * 閻㈠疇顕崡鏃綝
     */
    private Long applyId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 濡?妤犲矂銆嶉惄鐢€D
     */
    private Long itemId;
    /**
     * 濡?妤犲矂銆嶉惄顔兼倳缁?     */
    private String itemName;
    /**
     * 濡?妤犲瞼绮ㄩ弸?     */
    private String inspectionResult;
    /**
     * 閸欏倽?鍐瘱閸?     */
    private String referenceRange;
    /**
     * 缂佹挻鐏夌拠瀛樻
     */
    private String resultDesc;
    /**
     * 閹躲儱鎲￠弮鍫曟？
     */
    private LocalDateTime reportTime;
    /**
     * 鐎光剝鐗虫禍鍝勬喅ID
     */
    private Long checkUserId;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

