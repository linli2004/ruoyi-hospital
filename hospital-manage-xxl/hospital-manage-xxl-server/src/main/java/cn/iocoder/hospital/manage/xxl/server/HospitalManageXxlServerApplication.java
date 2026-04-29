package cn.iocoder.hospital.manage.xxl.server;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.iocoder.hospital.manage.xxl.server.mapper")
public class HospitalManageXxlServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalManageXxlServerApplication.class, args);
    }
}
