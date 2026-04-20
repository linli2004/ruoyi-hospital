package cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientregistration;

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
 * 娴ｅ繘娅岄惂鏄忣唶 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_inpatient_registration")
@KeySequence("biz_inpatient_registration_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientRegistrationDO extends TenantBaseDO {

    /**
     * 娴ｅ繘娅孖D
     */
    @TableId
    private Long inpatientId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 娴ｅ繘娅岀粔鎴濐吇ID
     */
    private Long deptId;
    /**
     * 閻ュ懎绨D
     */
    private Long bedId;
    /**
     * 娑撶粯涓嶉崠鑽ゆ晸ID
     */
    private Long doctorId;
    /**
     * 鐠愶絼鎹㈤幎銈咃紜ID
     */
    private Long nurseId;
    /**
     * 閸忋儵娅岄弮鍫曟？
     */
    private LocalDateTime admissionTime;
    /**
     * 閸忋儵娅岀拠濠冩焽
     */
    private String admissionDiagnosis;
    /**
     * 閸忋儵娅岀猾璇茬€?0闂傘劏鐦?1閹儴鐦?2鏉烆剝鐦?     */
    private String admissionType;
    /**
     * 娴ｅ繘娅岄幎濂稿櫨
     */
    private BigDecimal deposit;
    /**
     * 閻樿埖??0娴ｅ繘娅屾稉?1瀹告彃鍤梽?2鏉烆剟娅?3瀵板懐绮ㄧ粻?     */
    private String status;
    /**
     * 閸戞椽娅岄弮鍫曟？
     */
    private LocalDateTime dischargeTime;
    /**
     * 閸戞椽娅岀拠濠冩焽
     */
    private String dischargeDiagnosis;
    /**
     * 閸戞椽娅屽楦款唴
     */
    private String dischargeSuggest;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

