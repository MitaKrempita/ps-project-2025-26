package raf.ppantic.accomodation_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import raf.ppantic.accomodation_service.config.ServiceConfigProperties;

@SpringBootApplication
@EnableFeignClients
@EnableConfigurationProperties(ServiceConfigProperties.class)
public class AccomodationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccomodationServiceApplication.class, args);
	}

}
