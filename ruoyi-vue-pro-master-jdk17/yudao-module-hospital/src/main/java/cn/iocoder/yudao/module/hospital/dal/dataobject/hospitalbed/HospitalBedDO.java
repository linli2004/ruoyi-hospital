package cn.iocoder.yudao.module.hospital.dal.dataobject.hospitalbed;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閻ュ懎绨?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_hospital_bed")
@KeySequence("biz_hospital_bed_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HospitalBedDO extends TenantBaseDO {

    /**
     * 閻ュ懎绨D
     */
    @TableId
    private Long bedId;
    /**
     * 缁夋垵顓籌D
     */
    private Long deptId;
    /**
     * 閻ュ懎绨ョ紓鏍у娇
     */
    private String bedNo;
    /**
     * 閻ュ懎绨ョ猾璇茬€?0閺咁噣??1闁插秶妫?2VIP
     */
    private String bedType;
    /**
     * 閻ュ懎绨ラ崡鏇氱幆 濮ｅ繑妫?     */
    private BigDecimal bedPrice;
    /**
     * 閻樿埖??0缁屾椽妫?1閸楃姷鏁?2濞戝牊鐦?3缂佺繝鎱?     */
    private String status;
    /**
     * 瑜版挸澧犻幃锝?鍖
     */
    private Long currentPatientId;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

