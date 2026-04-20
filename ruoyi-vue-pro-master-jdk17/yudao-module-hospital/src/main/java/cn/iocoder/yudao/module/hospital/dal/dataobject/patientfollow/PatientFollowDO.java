package cn.iocoder.yudao.module.hospital.dal.dataobject.patientfollow;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閹綀?鍛存鐠?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_patient_follow")
@KeySequence("biz_patient_follow_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientFollowDO extends TenantBaseDO {

    /**
     * 闂呭繗顔朓D
     */
    @TableId
    private Long followId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 闂呭繗顔栭弮鍫曟？
     */
    private LocalDateTime followTime;
    /**
     * 闂呭繗顔栫猾璇茬€?0閻絻鐦?1娑撳﹪妫?2缁惧じ绗?     */
    private String followType;
    /**
     * 闂呭繗顔栭崘鍛啇
     */
    private String followContent;
    /**
     * 娑撳顐奸梾蹇氼問閺冨爼妫?     */
    private LocalDateTime nextFollowTime;
    /**
     * 闂呭繗顔栨禍鍝勬喅ID
     */
    private Long followUserId;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

