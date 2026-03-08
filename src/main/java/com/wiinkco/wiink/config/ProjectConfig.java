package com.wiinkco.wiink.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {


    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Wiink API")
                        .description("""
                        The **Wiink API** is the core backend service powering the *Wiink* platform.
                        
                        This service is responsible for managing user authentication, real-time 
                        chat interactions, and user profile operations — built with a modular 
                        architecture using Spring Modulith.
                        
                        ---
                        **Key Modules:**
                        - Auth & JWT — secure token-based authentication and authorization
                        - Chat — real-time messaging and conversation management
                        - User Management — profile, roles, and account lifecycle
                        """)
                        .version("v0.1.0")
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    };

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
