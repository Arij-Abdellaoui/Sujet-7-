package esprit.arijmobilite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class ArijMobiliteApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArijMobiliteApplication.class, args);
    }

}
