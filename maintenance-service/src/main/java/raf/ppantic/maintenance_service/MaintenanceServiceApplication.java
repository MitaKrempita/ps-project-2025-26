package raf.ppantic.maintenance_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import raf.ppantic.maintenance_service.config.ServiceConfigProperties;

@SpringBootApplication
@EnableConfigurationProperties(ServiceConfigProperties.class)
public class MaintenanceServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MaintenanceServiceApplication.class, args);
	}

}
