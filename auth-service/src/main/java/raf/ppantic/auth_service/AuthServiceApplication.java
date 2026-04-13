package raf.ppantic.auth_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import raf.ppantic.auth_service.config.ServiceConfigProperties;

@SpringBootApplication
@EnableConfigurationProperties(ServiceConfigProperties.class)
public class AuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthServiceApplication.class, args);
	}

}
