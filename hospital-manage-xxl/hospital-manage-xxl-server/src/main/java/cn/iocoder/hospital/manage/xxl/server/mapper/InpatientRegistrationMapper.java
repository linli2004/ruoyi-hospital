package cn.iocoder.hospital.manage.xxl.server.mapper;
import cn.iocoder.hospital.manage.xxl.server.entity.InpatientRegistrationDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
@Mapper
public interface InpatientRegistrationMapper extends BaseMapper<InpatientRegistrationDO> {
    List<InpatientRegistrationDO> selectByPatientId(Long patientId);
    List<InpatientRegistrationDO> selectByStatus(String status);
}
