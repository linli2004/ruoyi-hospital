package cn.iocoder.hospital.framework.mq.redis.config;

import cn.iocoder.hospital.framework.mq.redis.core.RedisMQTemplate;
import cn.iocoder.hospital.framework.mq.redis.core.interceptor.RedisMessageInterceptor;
import cn.iocoder.hospital.framework.redis.config.hospitalRedisAutoConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

/**
 * Redis 消息队列 Producer 配置类
 *
 * @author Linli
 */
@Slf4j
@AutoConfiguration(after = hospitalRedisAutoConfiguration.class)
public class hospitalRedisMQProducerAutoConfiguration {

    @Bean
    public RedisMQTemplate redisMQTemplate(StringRedisTemplate redisTemplate,
                                           List<RedisMessageInterceptor> interceptors) {
        RedisMQTemplate redisMQTemplate = new RedisMQTemplate(redisTemplate);
        // 添加拦截器
        interceptors.forEach(redisMQTemplate::addInterceptor);
        return redisMQTemplate;
    }

}
