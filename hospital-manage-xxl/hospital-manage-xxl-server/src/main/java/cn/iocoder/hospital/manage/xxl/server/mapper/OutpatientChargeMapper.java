package cn.iocoder.hospital.manage.xxl.server.mapper;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientChargeDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
@Mapper
public interface OutpatientChargeMapper extends BaseMapper<OutpatientChargeDO> {
    List<OutpatientChargeDO> selectByPatientId(Long patientId);
    List<OutpatientChargeDO> selectByDateRange(String startDate, String endDate);
}
