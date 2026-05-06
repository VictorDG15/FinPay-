package com.yordidev.finpay.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI finpayOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("FinPay QR Gateway API")
                        .version("v1")
                        .description("Portfolio-grade QR payment backend with Clean Architecture and a simulated Niubiz gateway.")
                        .contact(new Contact()
                                .name("Victor Yordi")
                                .url("https://github.com/victoryordi")));
    }
}
