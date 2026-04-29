package cn.iocoder.hospital.module.hospital.dal.dataobject.patientfollow;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁诡噯缍€?閸涘瓨顓归悹?DO
 *
 * @author Linli
 */
@TableName("biz_patient_follow")
@KeySequence("biz_patient_follow_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientFollowDO extends HospitalTenantBaseDO {

    /**
     * 闂傚懎绻楅鏈揇
     */
    @TableId
    private Long followId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 闂傚懎绻楅鏍籍閸洘锛?
     */
    private LocalDateTime followTime;
    /**
     * 闂傚懎绻楅鏍尵鐠囪尙鈧?0闁活澀绲婚惁?1濞戞挸锕Λ?2缂佹儳銇樼粭?     */
    private String followType;
    /**
     * 闂傚懎绻楅鏍礃閸涱収鍟?
     */
    private String followContent;
    /**
     * 濞戞挸顑嗛濂告⒕韫囨凹鍟忛柡鍐ㄧ埣濡?     */
    private LocalDateTime nextFollowTime;
    /**
     * 闂傚懎绻楅鏍ㄧ閸濆嫭鍠匢D
     */
    private Long followUserId;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


