package com.btc.socialmedia.config;

//import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.info.Info;  // ✅ CONCRETE CLASS

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfiguration {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("My SocialMedia API")
                        .version("1.0")
                        .description("By Geethika"));
    }
}
