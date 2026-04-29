package cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionreport;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 婵?濡ょ姴鏈慨銈夊川?DO
 *
 * @author Linli
 */
@TableName("biz_inspection_report")
@KeySequence("biz_inspection_report_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectionReportDO extends HospitalTenantBaseDO {

    /**
     * 闁硅翰鍎遍幉顡廌
     */
    @TableId
    private Long reportId;
    /**
     * 闁汇垹鐤囬顒勫础閺冪稘
     */
    private Long applyId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 婵?濡ょ姴鐭傞妴宥夋儎閻⑩偓D
     */
    private Long itemId;
    /**
     * 婵?濡ょ姴鐭傞妴宥夋儎椤斿吋鍊崇紒?     */
    private String itemName;
    /**
     * 婵?濡ょ姴鐬肩划銊╁几?     */
    private String inspectionResult;
    /**
     * 闁告瑥鍊?閸愵厼鐦遍柛?     */
    private String referenceRange;
    /**
     * 缂備焦鎸婚悘澶屾嫚鐎涙ɑ顫?
     */
    private String resultDesc;
    /**
     * 闁硅翰鍎遍幉锟犲籍閸洘锛?
     */
    private LocalDateTime reportTime;
    /**
     * 閻庡厜鍓濋悧铏閸濆嫭鍠匢D
     */
    private Long checkUserId;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


