package cn.iocoder.hospital.manage.xxl.server.mapper;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientMedicalRecordDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
@Mapper
public interface OutpatientMedicalRecordMapper extends BaseMapper<OutpatientMedicalRecordDO> {
    List<OutpatientMedicalRecordDO> selectByPatientId(Long patientId);
    List<OutpatientMedicalRecordDO> selectByDoctorId(Long doctorId);
}
