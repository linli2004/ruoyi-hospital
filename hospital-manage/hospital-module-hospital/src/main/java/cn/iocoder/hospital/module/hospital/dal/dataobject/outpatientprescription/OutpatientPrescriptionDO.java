package cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientprescription;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闂傚倶鍔忛惁鏍ㄥ緞閸曨剚鐓?DO
 *
 * @author Linli
 */
@TableName("biz_outpatient_prescription")
@KeySequence("biz_outpatient_prescription_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientPrescriptionDO extends HospitalTenantBaseDO {

    /**
     * 濠㈣泛瀚弻鐑瓺
     */
    @TableId
    private Long prescriptionId;
    /**
     * 闁汇儱鎳庡绫孌
     */
    private Long medicalRecordId;
    /**
     * 闁圭鍊歌ぐ绺凞
     */
    private Long registrationId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 鐎?闁哄倻鎳撶亸浼存偨閻戠摵
     */
    private Long doctorId;
    /**
     * 濠㈣泛瀚弻鐔虹磽閺嵮冨▏
     */
    private String prescriptionNo;
    /**
     * 濠㈣泛瀚弻鐔虹尵鐠囪尙鈧?0濠㈣泛瀚弻鐔兼嚒?1闂傚牏鍋涢ˇ鈺呭棘绾懎绁?
     */
    private String prescriptionType;
    /**
     * 鐎?闁哄倽顫夊鍌炴⒒?     */
    private LocalDateTime prescriptionTime;
    /**
     * 濠㈣泛瀚弻鐔煎箑婵犳艾娅ㄥΛ?     */
    private BigDecimal totalAmount;
    /**
     * 闁绘鍩??0鐎垫澘鎳庤ぐ鍥嚒?1鐎规瓕灏惃鐔兼煀?2鐎瑰憡褰冭ぐ鍥嚒?3濞达絾绮岀花?     */
    private String status;
    /**
     * 閻庡厜鍓濋悧鎶芥嚒椤栨氨鐟嶪D
     */
    private Long checkUserId;
    /**
     * 閻庡厜鍓濋悧鎶藉籍閸洘锛?
     */
    private LocalDateTime checkTime;
    /**
     * 闁告瑦鐗炲畵鍌炲籍閸洘锛?
     */
    private LocalDateTime takeMedicineTime;
    /**
     * 闁告瑦鍨煎畵鍌炴嚒椤栨氨鐟嶪D
     */
    private Long takeMedicineUserId;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


