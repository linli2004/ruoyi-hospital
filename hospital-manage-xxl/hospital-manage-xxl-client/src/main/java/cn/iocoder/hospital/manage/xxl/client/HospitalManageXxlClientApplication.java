package cn.iocoder.hospital.manage.xxl.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SuppressWarnings("SpringComponentScan") // 蹇界暐 IDEA 鏃犳硶璇嗗埆 common 鍖呴棶棰 
@SpringBootApplication(scanBasePackages = "cn.iocoder.hospital.manage.xxl.client")
public class HospitalManageXxlClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalManageXxlClientApplication.class, args);
    }
}
