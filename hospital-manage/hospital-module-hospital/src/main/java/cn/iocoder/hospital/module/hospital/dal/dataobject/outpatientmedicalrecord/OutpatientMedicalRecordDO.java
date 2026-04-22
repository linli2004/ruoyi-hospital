package cn.iocoder.hospital.module.hospital.dal.dataobject.outpatientmedicalrecord;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闂傚倶鍔忛惁鏍儉閸涱厼鍧?DO
 *
 * @author Linli
 */
@TableName("biz_outpatient_medical_record")
@KeySequence("biz_outpatient_medical_record_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutpatientMedicalRecordDO extends HospitalTenantBaseDO {

    /**
     * 闁汇儱鎳庡绫孌
     */
    @TableId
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
     * 闁告牞宕甸弫鎻慏
     */
    private Long doctorId;
    /**
     * 濞戞挻妲掗惁?     */
    private String mainComplaint;
    /**
     * 闁绘粍澹嗗楣冨矗?     */
    private String presentIllness;
    /**
     * 闁哄啨鍨圭欢姘跺矗?     */
    private String pastIllness;
    /**
     * 濞达絾鎸婚悧绋课?闁?     */
    private String physicalExamination;
    /**
     * 閻犲洤锕ラ弻鍥╃磼閹惧浜?
     */
    private String diagnosisResult;
    /**
     * 闁汇倕澧藉鍓х磽閺嶎偆鍨?ICD-10
     */
    private String diagnosisCode;
    /**
     * 婵炲矁宕甸弸鐔奉嚈妤︽鍞?
     */
    private String treatmentSuggest;
    /**
     * 濠㈣泛绉烽惁鏍籍閸洘锛?
     */
    private LocalDateTime revisitTime;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


