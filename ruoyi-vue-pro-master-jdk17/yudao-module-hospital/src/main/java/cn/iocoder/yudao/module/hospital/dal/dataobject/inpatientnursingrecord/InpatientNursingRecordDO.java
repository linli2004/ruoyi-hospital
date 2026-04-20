package cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientnursingrecord;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 娴ｅ繘娅岄幎銈囨倞鐠佹澘缍?DO
 *
 * @author 閺嬫绱? */
@TableName("biz_inpatient_nursing_record")
@KeySequence("biz_inpatient_nursing_record_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientNursingRecordDO extends TenantBaseDO {

    /**
     * 閹躲倗鎮奍D
     */
    @TableId
    private Long nursingId;
    /**
     * 娴ｅ繘娅孖D
     */
    private Long inpatientId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 閹躲倗鎮婃禍鍝勬喅ID
     */
    private Long nurseId;
    /**
     * 鐠佹澘缍嶉弮鍫曟？
     */
    private LocalDateTime recordTime;
    /**
     * 娴ｆ挻淇?閳?     */
    private BigDecimal temperature;
    /**
     * 鐞?閸?     */
    private String bloodPressure;
    /**
     * 韫囧啰宸?濞?閸?     */
    private Integer heartRate;
    /**
     * 閸涚厧鎯涙０鎴犲芳 濞?閸?     */
    private Integer respiratoryRate;
    /**
     * 閹躲倗鎮婇崘鍛啇
     */
    private String nursingContent;
    /**
     * 婢跺洦鏁?     */
    private String remark;

} 

