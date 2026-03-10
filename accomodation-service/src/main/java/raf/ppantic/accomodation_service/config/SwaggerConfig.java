package raf.ppantic.accomodation_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Accommodation Service API")
                        .description("Manages eco-travel accommodation units, facilities and pricing")
                        .version("1.0.0"));
    }
}