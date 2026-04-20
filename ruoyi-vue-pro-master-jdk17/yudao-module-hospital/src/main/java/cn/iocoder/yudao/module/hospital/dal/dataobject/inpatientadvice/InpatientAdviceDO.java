package cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientadvice;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 濞达絽绻樺▍宀勫礌鐠囧弶楔 DO
 *
 * @author 闁煎搫顑夋禍鎯р攦閹邦喚鍨?
 */
@TableName("biz_inpatient_advice")
@KeySequence("biz_inpatient_advice_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientAdviceDO extends HospitalTenantBaseDO {

    /**
     * 闁告牞顕уΣ绡扗
     */
    @TableId
    private Long adviceId;
    /**
     * 濞达絽绻樺▍瀛朌
     */
    private Long inpatientId;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 鐎?闁搞垹宕亸浼存偨閻戠摵
     */
    private Long doctorId;
    /**
     * 闁告牞顕уΣ铏圭磽閺嵮冨▏
     */
    private String adviceNo;
    /**
     * 闁告牞顕уΣ铏圭尵鐠囪尙鈧?0闂傗偓閹稿孩鍩?1濞戞挸鐡ㄥ?     */
    private String adviceType;
    /**
     * 闁告牞顕уΣ娲礃閸涱収鍟?
     */
    private String adviceContent;
    /**
     * 鐎?濠殿喖顑嗗鍌炴⒒?     */
    private LocalDateTime startTime;
    /**
     * 缂備焦鎸诲顐﹀籍閸洘锛?
     */
    private LocalDateTime endTime;
    /**
     * 闁绘鍩??0鐎垫澘鎳忔晶鐣屾偘?1闁圭瑳鍡╂斀濞?2缂備礁鐗婇?3濞达絾绮岀花?     */
    private String status;
    /**
     * 闁圭瑳鍡╂斀闁硅翰鍊曢敍濠璂
     */
    private Long executeUserId;
    /**
     * 闁圭瑳鍡╂斀闁哄啫鐖煎Λ?     */
    private LocalDateTime executeTime;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


