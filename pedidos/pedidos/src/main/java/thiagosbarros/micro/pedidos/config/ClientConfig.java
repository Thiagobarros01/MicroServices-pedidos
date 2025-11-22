package thiagosbarros.micro.pedidos.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "thiagosbarros.micro.pedidos.client")
public class ClientConfig {

}
