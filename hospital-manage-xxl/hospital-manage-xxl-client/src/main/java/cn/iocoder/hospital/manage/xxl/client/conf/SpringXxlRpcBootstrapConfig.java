package cn.iocoder.hospital.manage.xxl.client.conf;

import com.xxl.rpc.core.boot.config.BaseConfig;
import com.xxl.rpc.core.boot.support.SpringXxlRpcBootstrap;
import com.xxl.rpc.core.invoker.config.InvokerConfig;
import com.xxl.rpc.core.provider.config.ProviderConfig;
import com.xxl.rpc.core.register.Register;
import com.xxl.rpc.core.register.entity.RegisterInstance;
import com.xxl.rpc.core.register.impl.LocalRegister;
import com.xxl.rpc.core.register.impl.XxlConfRegister;
import com.xxl.rpc.core.remoting.Client;
import com.xxl.rpc.core.remoting.impl.netty.client.NettyClient;
import com.xxl.rpc.core.serializer.Serializer;
import com.xxl.rpc.core.serializer.impl.JsonbSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
public class SpringXxlRpcBootstrapConfig {

    @Value("${xxl.rpc.base.env}")
    private String env;

    @Value("${xxl.rpc.base.appname}")
    private String appname;

    @Value("${xxl.conf.admin.address}")
    private String xxlConfAddress;

    @Value("${xxl.conf.admin.accesstoken}")
    private String xxlConfAccesstoken;

    @Value("${xxl.rpc.direct.server-address:}")
    private String directServerAddress;

    @Value("${xxl.rpc.direct.server-appname:hospital-manage-xxl-server}")
    private String directServerAppname;

    @Value("${xxl.rpc.provider.enable}")
    private boolean providerEnable;

    @Value("${xxl.rpc.invoker.enable}")
    private boolean invokerEnable;

    @Value("${xxl.rpc.invoker.client}")
    private Class<? extends Client> client;

    @Value("${xxl.rpc.invoker.serializer}")
    private Class<? extends Serializer> serializer;

    @Value("${xxl.rpc.invoker.serializerAllowPackageList}")
    private String[] serializerAllowPackageList;

    @Bean
    public SpringXxlRpcBootstrap xxlRpcSpringFactory() {
        SpringXxlRpcBootstrap factory = new SpringXxlRpcBootstrap();
        factory.setBaseConfig(new BaseConfig(env, appname));
        factory.setRegister(buildRegister());
        factory.setInvokerConfig(new InvokerConfig(invokerEnable, client, serializer, Arrays.asList(serializerAllowPackageList)));
        factory.setProviderConfig(new ProviderConfig(providerEnable));

        return factory;
    }

    private Register buildRegister() {
        if (!StringUtils.hasText(directServerAddress)) {
            return new XxlConfRegister(xxlConfAddress, xxlConfAccesstoken);
        }
        String[] hostAndPort = directServerAddress.trim().split(":", 2);
        if (hostAndPort.length != 2) {
            throw new IllegalArgumentException("xxl.rpc.direct.server-address must use host:port format");
        }
        RegisterInstance instance = new RegisterInstance(
                env,
                directServerAppname,
                hostAndPort[0],
                Integer.parseInt(hostAndPort[1]),
                null);
        TreeSet<RegisterInstance> instances = new TreeSet<>();
        instances.add(instance);
        Map<String, TreeSet<RegisterInstance>> registryData = new ConcurrentHashMap<>();
        registryData.put(directServerAppname, instances);
        return new LocalRegister(registryData);
    }
}
