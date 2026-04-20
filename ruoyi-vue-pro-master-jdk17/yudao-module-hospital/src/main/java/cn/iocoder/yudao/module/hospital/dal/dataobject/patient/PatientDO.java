package cn.iocoder.yudao.module.hospital.dal.dataobject.patient;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閹綀?鍛繆閹?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_patient")
@KeySequence("biz_patient_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientDO extends TenantBaseDO {

    /**
     * 閹綀?鍖
     */
    @TableId
    private Long patientId;
    /**
     * 閹綀?鍛潣閸?     */
    private String patientName;
    /**
     * 閹冨焼 0婵?1閻?2閺堫亞鐓?     */
    private String gender;
    /**
     * 楠炴挳绶?     */
    private Integer age;
    /**
     * 闊偂鍞ょ拠浣稿娇 閸旂姴鐦戠€涙ê鍋?     */
    private String idCard;
    /**
     * 閹靛婧€閸?閸旂姴鐦戠€涙ê鍋?     */
    private String phone;
    /**
     * 鐎硅泛娑垫担蹇撴絻
     */
    private String address;
    /**
     * 鏉╁洦鏅遍崣?     */
    private String allergyHistory;
    /**
     * 閺冦垹绶氶惀鍛蕉
     */
    private String pastMedicalHistory;
    /**
     * 閹綀?鍛閸?0閺咁噣??1閹便垻姊?2妤傛ê宓?     */
    private String patientType;
    /**
     * 閻樿埖??0濮濓絽鐖?1濞夈劑鏀?     */
    private String status;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

