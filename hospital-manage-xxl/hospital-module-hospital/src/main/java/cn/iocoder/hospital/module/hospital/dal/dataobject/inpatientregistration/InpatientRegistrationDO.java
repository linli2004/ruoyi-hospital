package cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientregistration;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 濞达絽绻樺▍宀勬儌閺勫浚鍞?DO
 *
 * @author Linli
 */
@TableName("biz_inpatient_registration")
@KeySequence("biz_inpatient_registration_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientRegistrationDO extends HospitalTenantBaseDO {

    /**
     * 濞达絽绻樺▍瀛朌
     */
    @TableId
    private Long inpatientId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 濞达絽绻樺▍宀€绮旈幋婵愬悋ID
     */
    private Long deptId;
    /**
     * 闁汇儱鎳庣花顧廌
     */
    private Long bedId;
    /**
     * 濞戞挾绮稉宥夊礌閼姐倖鏅窱D
     */
    private Long doctorId;
    /**
     * 閻犳劧绲奸幑銏ゅ箮閵堝拑绱淚D
     */
    private Long nurseId;
    /**
     * 闁稿繈鍎靛▍宀勫籍閸洘锛?
     */
    private LocalDateTime admissionTime;
    /**
     * 闁稿繈鍎靛▍宀€鎷犳繝鍐╃劷
     */
    private String admissionDiagnosis;
    /**
     * 闁稿繈鍎靛▍宀€鐚剧拠鑼偓?0闂傚倶鍔忛惁?1闁诡兙鍎撮惁?2閺夌儐鍓濋惁?     */
    private String admissionType;
    /**
     * 濞达絽绻樺▍宀勫箮婵傜娅?
     */
    private BigDecimal deposit;
    /**
     * 闁绘鍩??0濞达絽绻樺▍灞剧▔?1鐎瑰憡褰冮崵顓㈡⒔?2閺夌儐鍓熷▍?3鐎垫澘鎳愮划銊х不?     */
    private String status;
    /**
     * 闁告垶妞藉▍宀勫籍閸洘锛?
     */
    private LocalDateTime dischargeTime;
    /**
     * 闁告垶妞藉▍宀€鎷犳繝鍐╃劷
     */
    private String dischargeDiagnosis;
    /**
     * 闁告垶妞藉▍灞筋嚈妤︽鍞?
     */
    private String dischargeSuggest;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


