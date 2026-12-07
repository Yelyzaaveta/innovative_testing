package chnu.edu.inno.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI innoOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Inno Items API")
                .description("REST API for managing items (Spring Boot + MongoDB)")
                .version("1.0.0"));
    }
}
