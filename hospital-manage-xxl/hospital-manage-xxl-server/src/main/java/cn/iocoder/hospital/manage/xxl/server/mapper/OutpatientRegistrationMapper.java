package cn.iocoder.hospital.manage.xxl.server.mapper;
import cn.iocoder.hospital.manage.xxl.server.entity.OutpatientRegistrationDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import java.time.LocalDate;
import java.util.List;
@Mapper
public interface OutpatientRegistrationMapper extends BaseMapper<OutpatientRegistrationDO> {
    List<OutpatientRegistrationDO> selectByDate(LocalDate date);
    List<OutpatientRegistrationDO> selectByDeptId(Long deptId);
}
