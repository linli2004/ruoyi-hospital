package cn.iocoder.yudao.module.hospital.dal.dataobject.outpatientprescription;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 闂傘劏鐦栨径鍕煙 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_outpatient_prescription")
@KeySequence("biz_outpatient_prescription_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientPrescriptionDO extends TenantBaseDO {

    /**
     * 婢跺嫭鏌烮D
     */
    @TableId
    private Long prescriptionId;
    /**
     * 閻ュ懎宸籌D
     */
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
     * 瀵?閺傜懓灏伴悽鐑瓺
     */
    private Long doctorId;
    /**
     * 婢跺嫭鏌熺紓鏍у娇
     */
    private String prescriptionNo;
    /**
     * 婢跺嫭鏌熺猾璇茬€?0婢跺嫭鏌熼懡?1闂堢偛顦╅弬纭呭祩
     */
    private String prescriptionType;
    /**
     * 瀵?閺傝妞傞梻?     */
    private LocalDateTime prescriptionTime;
    /**
     * 婢跺嫭鏌熼幀濠氬櫨妫?     */
    private BigDecimal totalAmount;
    /**
     * 閻樿埖??0瀵板懎褰囬懡?1瀹歌尪鐨熼柊?2瀹告彃褰囬懡?3娴ｆ粌绨?     */
    private String status;
    /**
     * 鐎光剝鐗抽懡顖氱瑎ID
     */
    private Long checkUserId;
    /**
     * 鐎光剝鐗抽弮鍫曟？
     */
    private LocalDateTime checkTime;
    /**
     * 閸欐牞宓傞弮鍫曟？
     */
    private LocalDateTime takeMedicineTime;
    /**
     * 閸欐垼宓傞懡顖氱瑎ID
     */
    private Long takeMedicineUserId;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

