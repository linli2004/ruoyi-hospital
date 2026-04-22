package cn.iocoder.hospital.module.infra.framework.file.config;

import cn.iocoder.hospital.module.infra.framework.file.core.client.FileClientFactory;
import cn.iocoder.hospital.module.infra.framework.file.core.client.FileClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 文件配置类
 *
 * @author Linli
 */
@Configuration(proxyBeanMethods = false)
public class hospitalFileAutoConfiguration {

    @Bean
    public FileClientFactory fileClientFactory() {
        return new FileClientFactoryImpl();
    }

}
