package cn.iocoder.hospital.manage.xxl.server.mapper;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientPrescriptionDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
@Mapper
public interface OutpatientPrescriptionMapper extends BaseMapper<OutpatientPrescriptionDO> {
    List<OutpatientPrescriptionDO> selectByPatientId(Long patientId);
    List<OutpatientPrescriptionDO> selectByDoctorId(Long doctorId);
}
