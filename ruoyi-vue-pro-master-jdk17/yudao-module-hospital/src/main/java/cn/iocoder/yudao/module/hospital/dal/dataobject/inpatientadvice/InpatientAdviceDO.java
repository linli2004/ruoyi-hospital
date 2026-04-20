package cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientadvice;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 娴ｅ繘娅岄崠璇叉Ш DO
 *
 * @author 閼哄浜惧┃鎰垳
 */
@TableName("biz_inpatient_advice")
@KeySequence("biz_inpatient_advice_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientAdviceDO extends TenantBaseDO {

    /**
     * 閸栬妲篒D
     */
    @TableId
    private Long adviceId;
    /**
     * 娴ｅ繘娅孖D
     */
    private Long inpatientId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 瀵?閸㈠崬灏伴悽鐑瓺
     */
    private Long doctorId;
    /**
     * 閸栬妲虹紓鏍у娇
     */
    private String adviceNo;
    /**
     * 閸栬妲虹猾璇茬€?0闂€鎸庢埂 1娑撳瓨妞?     */
    private String adviceType;
    /**
     * 閸栬妲洪崘鍛啇
     */
    private String adviceContent;
    /**
     * 瀵?婵妞傞梻?     */
    private LocalDateTime startTime;
    /**
     * 缂佹挻娼弮鍫曟？
     */
    private LocalDateTime endTime;
    /**
     * 閻樿埖??0瀵板懏澧界悰?1閹笛嗩攽娑?2缂佸牊顒?3娴ｆ粌绨?     */
    private String status;
    /**
     * 閹笛嗩攽閹躲倕锛婭D
     */
    private Long executeUserId;
    /**
     * 閹笛嗩攽閺冨爼妫?     */
    private LocalDateTime executeTime;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

