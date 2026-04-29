package cn.iocoder.hospital.manage.xxl.server.mapper;

import cn.iocoder.hospital.manage.xxl.server.entity.PatientDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PatientMapper extends BaseMapper<PatientDO> {
    
    List<PatientDO> selectByPatientType(String patientType);
}
