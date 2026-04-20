package cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientmedicalrecord;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 闂傘劏鐦栭惀鍛坊 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_outpatient_medical_record")
@KeySequence("biz_outpatient_medical_record_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientMedicalRecordDO extends TenantBaseDO {

    /**
     * 閻ュ懎宸籌D
     */
    @TableId
    private Long medicalRecordId;
    /**
     * 閹稿倸褰縄D
     */
    private Long registrationId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 閸栬崵鏁揑D
     */
    private Long doctorId;
    /**
     * 娑撴槒鐦?     */
    private String mainComplaint;
    /**
     * 閻滄壆姊鹃崣?     */
    private String presentIllness;
    /**
     * 閺冦垹绶氶崣?     */
    private String pastIllness;
    /**
     * 娴ｆ挻鐗稿Λ?閺?     */
    private String physicalExamination;
    /**
     * 鐠囧﹥鏌囩紒鎾寸亯
     */
    private String diagnosisResult;
    /**
     * 閻ゅ墽姊剧紓鏍垳 ICD-10
     */
    private String diagnosisCode;
    /**
     * 濞岃崵鏋熷楦款唴
     */
    private String treatmentSuggest;
    /**
     * 婢跺秷鐦栭弮鍫曟？
     */
    private LocalDateTime revisitTime;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

