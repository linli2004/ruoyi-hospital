package cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientnursingrecord;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 濞达絽绻樺▍宀勫箮閵堝洦鍊為悹浣规緲缂?DO
 *
 * @author Linli
 */
@TableName("biz_inpatient_nursing_record")
@KeySequence("biz_inpatient_nursing_record_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientNursingRecordDO extends HospitalTenantBaseDO {

    /**
     * 闁硅翰鍊楅幃濂岲
     */
    @TableId
    private Long nursingId;
    /**
     * 濞达絽绻樺▍瀛朌
     */
    private Long inpatientId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 闁硅翰鍊楅幃濠冪閸濆嫭鍠匢D
     */
    private Long nurseId;
    /**
     * 閻犱焦婢樼紞宥夊籍閸洘锛?
     */
    private LocalDateTime recordTime;
    /**
     * 濞达絾鎸绘穱?闁?     */
    private BigDecimal temperature;
    /**
     * 閻?闁?     */
    private String bloodPressure;
    /**
     * 闊洤鍟板?婵?闁?     */
    private Integer heartRate;
    /**
     * 闁告稓鍘ч幆娑欙紣閹寸姴鑺?婵?闁?     */
    private Integer respiratoryRate;
    /**
     * 闁硅翰鍊楅幃濠囧礃閸涱収鍟?
     */
    private String nursingContent;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


