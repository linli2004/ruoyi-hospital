package cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientregistration;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闂傚倶鍔忛惁鏍箰閸屾艾濞?DO
 *
 * @author Linli
 */
@TableName("biz_outpatient_registration")
@KeySequence("biz_outpatient_registration_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientRegistrationDO extends HospitalTenantBaseDO {

    /**
     * 闁圭鍊歌ぐ绺凞
     */
    @TableId
    private Long registrationId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 缂佸鍨甸绫孌
     */
    private Long deptId;
    /**
     * 闁告牞宕甸弫鎻慏
     */
    private Long doctorId;
    /**
     * 闁圭鍊歌ぐ璺ㄧ尵鐠囪尙鈧?0闁哄拋鍣??1濞戞挻鎸搁?2闁诡兙鍎撮惁?     */
    private String registrationType;
    /**
     * 闁圭鍊歌ぐ璺ㄦ嫻?     */
    private BigDecimal registrationFee;
    /**
     * 闁圭鍊歌ぐ鍧楀籍閵夛附鍩?
     */
    private LocalDate registrationDate;
    /**
     * 闁圭鍊歌ぐ鍧楀籍閼告鍞?
     */
    private String registrationTime;
    /**
     * 閻忓繗绮鹃惁鏍ㄦ償韫囨挸濞?
     */
    private Integer serialNumber;
    /**
     * 闁绘鍩??0鐎垫澘鎳忕敮瀵告嫚?1闁规亽鍎撮惁鏍ㄧ▔?2鐎圭寮剁敮瀵告嫚?3闁告瑦鐗楃粔?     */
    private String status;
    /**
     * 闁告瑦鐗楃粔鐑藉储閻旈攱绀?
     */
    private String cancelReason;
    /**
     * 闁圭鍊歌ぐ鎸庣閸濆嫭鍠匢D
     */
    private Long registrationUserId;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


