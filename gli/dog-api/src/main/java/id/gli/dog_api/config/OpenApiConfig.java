package id.gli.dog_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    @Bean
    protected OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                		.title("Dog Breed API")
                        .description("API for managing dog breeds and their information / This is api created for technical test of PT Global Loyalty Indonesia.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Lukman")
                                .email("lukman.fyrtio@gamil.com")));
    }
}
