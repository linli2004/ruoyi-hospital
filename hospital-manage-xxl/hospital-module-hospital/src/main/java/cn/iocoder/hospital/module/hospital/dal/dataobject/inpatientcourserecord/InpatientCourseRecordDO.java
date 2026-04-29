package cn.iocoder.hospital.module.hospital.dal.dataobject.inpatientcourserecord;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁汇儱鎳愰埢鑲╂媼閺夎法绉?DO
 *
 * @author Linli
 */
@TableName("biz_inpatient_course_record")
@KeySequence("biz_inpatient_course_record_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientCourseRecordDO extends HospitalTenantBaseDO {

    /**
     * 闁汇儱鎳愰埢绯廌
     */
    @TableId
    private Long courseId;
    /**
     * 濞达絽绻樺▍瀛朌
     */
    private Long inpatientId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 閻犱焦婢樼紞宥夊礌閼姐倖鏅窱D
     */
    private Long doctorId;
    /**
     * 閻犱焦婢樼紞宥夊籍閸洘锛?
     */
    private LocalDateTime recordTime;
    /**
     * 闁汇儱鎳愰埢濂稿礃閸涱収鍟?
     */
    private String courseContent;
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
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


