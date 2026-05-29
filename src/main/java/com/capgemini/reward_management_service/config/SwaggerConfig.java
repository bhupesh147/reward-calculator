package com.capgemini.reward_management_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Rewards API")
                        .version("1.0")
                        .description("Customer Reward Calculation API")
                        .contact(
                                new Contact()
                                        .name("Bhoopesh Maurya")
                        )
                );
    }
}
