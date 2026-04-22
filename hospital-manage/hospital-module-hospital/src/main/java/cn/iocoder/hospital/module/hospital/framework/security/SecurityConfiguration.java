package cn.iocoder.hospital.module.hospital.framework.security;

import cn.iocoder.hospital.framework.security.config.AuthorizeRequestsCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

/**
 * Hospital 模块的 Security 自定义配置（仅用于本地调试，放行 hospital 接口）
 */
@Configuration(proxyBeanMethods = false)
public class SecurityConfiguration {

    @Bean("hospitalAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {
            @Override
            public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
                registry.requestMatchers("/admin-api/hospital/**").permitAll();
            }
        };
    }

}
