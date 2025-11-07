package com.example.DbConectionProject.Swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class swaggerConfig {

    @Bean
    public OpenAPI customSwagger(){

        return new OpenAPI().info(new Info().
                title("Db Connection")
                .version("1.2.3").
                description("This is Testing Project"));

    }

}
