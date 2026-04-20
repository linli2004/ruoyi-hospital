package cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientregistration;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 闂傘劏鐦栭幐鍌氬娇 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_outpatient_registration")
@KeySequence("biz_outpatient_registration_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientRegistrationDO extends TenantBaseDO {

    /**
     * 閹稿倸褰縄D
     */
    @TableId
    private Long registrationId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 缁夋垵顓籌D
     */
    private Long deptId;
    /**
     * 閸栬崵鏁揑D
     */
    private Long doctorId;
    /**
     * 閹稿倸褰跨猾璇茬€?0閺咁噣??1娑撴挸顔?2閹儴鐦?     */
    private String registrationType;
    /**
     * 閹稿倸褰跨拹?     */
    private BigDecimal registrationFee;
    /**
     * 閹稿倸褰块弮銉︽埂
     */
    private LocalDate registrationDate;
    /**
     * 閹稿倸褰块弮鑸殿唽
     */
    private String registrationTime;
    /**
     * 鐏忚精鐦栨惔蹇撳娇
     */
    private Integer serialNumber;
    /**
     * 閻樿埖??0瀵板懏甯寸拠?1閹恒儴鐦栨稉?2瀹稿弶甯寸拠?3閸欐牗绉?     */
    private String status;
    /**
     * 閸欐牗绉烽崢鐔锋礈
     */
    private String cancelReason;
    /**
     * 閹稿倸褰挎禍鍝勬喅ID
     */
    private Long registrationUserId;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

