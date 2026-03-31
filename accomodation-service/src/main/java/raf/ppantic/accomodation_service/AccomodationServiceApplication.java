package raf.ppantic.accomodation_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AccomodationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccomodationServiceApplication.class, args);
	}

}
