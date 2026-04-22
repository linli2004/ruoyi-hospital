package cn.iocoder.hospital.module.hospital.dal.dataobject.supplier;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.hospital.module.hospital.dal.dataobject.base.HospitalTenantBaseDO;

/**
 * 濞撴碍绋戠花鏌ュ疮?DO
 *
 * @author Linli
 */
@TableName("biz_supplier")
@KeySequence("biz_supplier_seq") // 闁活潿鍔嬬花?Oracle闁靛棔璧媜stgreSQL闁靛棔鐢玦ngbase闁靛棔绗岯2闁靛棔绗? 闁轰胶澧楀畵浣规償閹捐埖鐣卞☉鎾愁煼閺侇參鎳涢鍕垫澔闁靛棗鍊搁々褔寮稿鍕?MySQL 缂佹稑顦伴弳鐔煎箲椤旇偐姘ㄩ柨娑樿嫰瑜板弶绋夊鍛櫢闁?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDO extends HospitalTenantBaseDO {

    /**
     * 濞撴碍绋戠花鏌ュ疮閸滅瘚
     */
    @TableId
    private Long supplierId;
    /**
     * 濞撴碍绋戠花鏌ュ疮閸℃鍊崇紒?     */
    private String supplierName;
    /**
     * 闁艰鲸姊婚柈瀛樼?     */
    private String contactPerson;
    /**
     * 闁艰鲸姊婚柈鎾偨娴ｅ啰妯?
     */
    private String phone;
    /**
     * 濞撴碍绋戠花鏌ュ疮閸℃鍕鹃柛?
     */
    private String address;
    /**
     * 閻犙冨瀹告繄鎷犳担宄板閻犱警鍨扮欢?     */
    private String qualification;
    /**
     * 閻犙冨瀹告繈寮垫径瀣珡闁?     */
    private LocalDate qualificationExpire;
    /**
     * 濞ｅ浄绱曢弫銈囩驳婢跺矂鐛?0濞?闁?1闁艰鍨伴妶?2濞村吋顭囬～?     */
    private String creditRating;
    /**
     * 闁绘鍩??0婵繐绲介悥?1闁哄棗鍊告禒?2缂備礁鐗婇?     */
    private String status;
    /**
     * 濠㈣泛娲﹂弫?     */
    private String remark;

} 


