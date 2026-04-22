package cn.iocoder.hospital.module.hospital.dal.dataobject.hospitalbed;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 闁汇儱鎳庣花?DO
 *
 * @author Linli
 */
@TableName("biz_hospital_bed")
@KeySequence("biz_hospital_bed_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HospitalBedDO extends HospitalTenantBaseDO {

    /**
     * 闁汇儱鎳庣花顧廌
     */
    @TableId
    private Long bedId;
    /**
     * 缂佸鍨甸绫孌
     */
    private Long deptId;
    /**
     * 闁汇儱鎳庣花銉х磽閺嵮冨▏
     */
    private String bedNo;
    /**
     * 闁汇儱鎳庣花銉х尵鐠囪尙鈧?0闁哄拋鍣??1闂佹彃绉跺Λ?2VIP
     */
    private String bedType;
    /**
     * 闁汇儱鎳庣花銉╁础閺囨氨骞?婵絽绻戝Λ?     */
    private BigDecimal bedPrice;
    /**
     * 闁绘鍩??0缂佸本妞藉Λ?1闁告濮烽弫?2婵炴垵鐗婇惁?3缂備胶绻濋幈?     */
    private String status;
    /**
     * 鐟滅増鎸告晶鐘诲箖閿?閸栴敧
     */
    private Long currentPatientId;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


