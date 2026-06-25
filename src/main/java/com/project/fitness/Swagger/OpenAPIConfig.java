package com.project.fitness.Swagger;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {
    @Bean
    public OpenAPI customApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Fitness Tracking Api")
                        .version("v1.0")
                        .description("Production Grade Api's")
                        .contact(new Contact()
                                .name("EmbarkX")
                                .url("https://embarkx.com")
                                .email("abc@gmail.com")
                        )
                        . license(new License()
                                  .name("Apache 2.0")
                                .url("https://google.com")


                        )
                );
    }
}
