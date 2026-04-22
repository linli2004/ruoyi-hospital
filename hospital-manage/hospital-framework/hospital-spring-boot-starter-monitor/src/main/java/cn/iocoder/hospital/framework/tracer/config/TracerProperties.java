package cn.iocoder.hospital.framework.tracer.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * BizTracer配置类
 *
 * @author Linli
 */
@ConfigurationProperties("hospital.tracer")
@Data
public class TracerProperties {
}
