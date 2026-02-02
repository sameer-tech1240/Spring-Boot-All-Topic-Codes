package com.example.bankingtask.config;


import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Banking Management System API",
                version = "1.0.0",
                description = """
                        This is a Banking Management REST API.
                        
                        Features:
                        - Create bank accounts
                        - View account details
                        - List all accounts
                        - Delete accounts
                        
                        This API follows industry-level standards and validations.
                        """,
                termsOfService = "https://example.com/terms",
                contact = @Contact(
                        name = "SAMEER SIDDIQUI",
                        email = "sameer.tech953@gmail.com",
                        url = "https://www.linkedin.com/in/sameer-s-653b7b265/"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        servers = {
                @Server(
                        description = "Local Environment",
                        url = "http://localhost:8080"
                ),
                @Server(
                        description = "Production Environment",
                        url = "https://api.bank.com"
                )
        }
)
public class OpenApiConfig {
}
