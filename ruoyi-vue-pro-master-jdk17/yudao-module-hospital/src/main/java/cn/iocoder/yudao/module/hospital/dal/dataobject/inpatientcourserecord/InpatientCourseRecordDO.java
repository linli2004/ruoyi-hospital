package cn.iocoder.yudao.module.hospital.dal.dataobject.inpatientcourserecord;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

/**
 * 閻ュ懐鈻肩拋鏉跨秿 DO
 *
 * @author 閺嬫绱? */
@TableName("biz_inpatient_course_record")
@KeySequence("biz_inpatient_course_record_seq") // 閻劋绨?Oracle閵嗕赋ostgreSQL閵嗕甫ingbase閵嗕笍B2閵嗕笭2 閺佺増宓佹惔鎾舵畱娑撳鏁懛顏勵杻閵嗗倸顩ч弸婊勬Ц MySQL 缁涘鏆熼幑顔肩氨閿涘苯褰叉稉宥呭晸閵?@Data
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InpatientCourseRecordDO extends TenantBaseDO {

    /**
     * 閻ュ懐鈻糏D
     */
    @TableId
    private Long courseId;
    /**
     * 娴ｅ繘娅孖D
     */
    private Long inpatientId;
    /**
     * 閹綀?鍖
     */
    private Long patientId;
    /**
     * 鐠佹澘缍嶉崠鑽ゆ晸ID
     */
    private Long doctorId;
    /**
     * 鐠佹澘缍嶉弮鍫曟？
     */
    private LocalDateTime recordTime;
    /**
     * 閻ュ懐鈻奸崘鍛啇
     */
    private String courseContent;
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
     * 婢跺洦鏁?     */
    private String remark;

} 

