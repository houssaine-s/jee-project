package ma.gov.pfe;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.core.env.Environment;

import java.net.UnknownHostException;

@Slf4j
@SpringBootApplication
public class UserService {
    public static void main(String[] args) throws UnknownHostException {
        SpringApplication app = new
                SpringApplication(UserService.class);
        Environment env = app.run(args).getEnvironment();
        log.info("Access URLs:\n---------------------------------------------------------\n" +
                        "Url Swagger:\thttp://127.0.0.1:{}/swagger-ui/index.html\n" +
                        "Url H2 Base:\thttp://127.0.0.1:{}/h2-console\n" +
                        "Url Users:\thttp://127.0.0.1:{}/api/users\n" +
                        "----------------------------------------------------------",
                env.getProperty("server.port"),
                env.getProperty("server.port"),
                env.getProperty("server.port"));
    }
}
