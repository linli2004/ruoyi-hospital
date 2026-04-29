package cn.iocoder.hospital.module.hospital.dal.dataobject.patient;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁诡噯缍€?閸涱兛绻嗛柟?DO
 *
 * @author Linli
 */
@TableName("biz_patient")
@KeySequence("biz_patient_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientDO extends HospitalTenantBaseDO {

    /**
     * 闁诡噯缍€?閸栴敧
     */
    @TableId
    private Long patientId;
    /**
     * 闁诡噯缍€?閸涱収娼ｉ柛?     */
    private String patientName;
    /**
     * 闁诡儸鍐ㄧ劶 0濠?1闁?2闁哄牜浜為悡?     */
    private String gender;
    /**
     * 妤犵偞鎸崇欢?     */
    private Integer age;
    /**
     * 闂婎剦鍋傞崬銈囨嫚娴ｇ濞?闁告梻濮撮惁鎴犫偓娑櫭崑?     */
    private String idCard;
    /**
     * 闁归潧顑嗗┃鈧柛?闁告梻濮撮惁鎴犫偓娑櫭崑?     */
    private String phone;
    /**
     * 閻庣娉涘☉鍨媴韫囨挻绲?
     */
    private String address;
    /**
     * 閺夆晛娲﹂弲閬嶅矗?     */
    private String allergyHistory;
    /**
     * 闁哄啨鍨圭欢姘舵儉閸涱厼钑?
     */
    private String pastMedicalHistory;
    /**
     * 闁诡噯缍€?閸涱垵顫﹂柛?0闁哄拋鍣??1闁逛究鍨诲?2濡ゅ倹锚瀹?     */
    private String patientType;
    /**
     * 闁绘鍩??0婵繐绲介悥?1婵炲鍔戦弨?     */
    private String status;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


