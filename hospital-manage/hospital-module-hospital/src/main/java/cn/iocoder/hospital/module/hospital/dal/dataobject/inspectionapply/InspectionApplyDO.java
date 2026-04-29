package cn.iocoder.hospital.module.hospital.dal.dataobject.inspectionapply;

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
 * 婵?濡ょ姴鐬奸弫鐢垫嫚?DO
 *
 * @author Linli
 */
@TableName("biz_inspection_apply")
@KeySequence("biz_inspection_apply_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectionApplyDO extends HospitalTenantBaseDO {

    /**
     * 闁汇垹鐤囬顒勫础閺冪稘
     */
    @TableId
    private Long applyId;
    /**
     * 闁汇垹鐤囬顒勫础閺囩偛濞?
     */
    private String applyNo;
    /**
     * 闁诡噯缍€?閸栴敧
     */
    private Long patientId;
    /**
     * 闁稿繐鐤囨禒鍦汥 闂傚倶鍔忛惁?濞达絽绻樺▍瀛朌
     */
    private Long relatedId;
    /**
     * 闁汇垹鐤囬顒傜尵鐠囪尙鈧?0闂傚倶鍔忛惁?1濞达絽绻樺▍?     */
    private String applyType;
    /**
     * 闁汇垹鐤囬顒傜矓閹存繍鍚嘔D
     */
    private Long deptId;
    /**
     * 闁汇垹鐤囬顒勫礌閼姐倖鏅窱D
     */
    private Long doctorId;
    /**
     * 闁汇垹鐤囬顒勫籍閸洘锛?
     */
    private LocalDateTime applyTime;
    /**
     * 婵?濡ょ姴鐭傞妴宥夋儎?     */
    private String inspectionItems;
    /**
     * 婵?濡ょ姴鏈?閺勫繐鐎柣?     */
    private BigDecimal totalPrice;
    /**
     * 闁绘鍩??0鐎垫澘鎳忛ˉ鍛殽?1婵?濡ょ姴濂旈懙?2鐎瑰憡褰冮悾顒勫箣?3闁告瑦鐗楃粔?     */
    private String status;
    /**
     * 婵?濡ょ姴濂斿Ч澶愬川濡ょ拏
     */
    private Long inspectionUserId;
    /**
     * 婵?濡ょ姴鑻悾顒勫箣閹邦厽顦ч梻?     */
    private LocalDateTime completeTime;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


