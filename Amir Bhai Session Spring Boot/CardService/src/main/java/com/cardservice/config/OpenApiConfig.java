package com.cardservice.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Card Management Service API",
                version = "1.0.0",
                description = """
                        This is the Card Service REST API.

                        Features:
                        - Create card (Debit / Credit)
                        - View card details
                        - List all cards
                        - Update card details
                        - Block or deactivate card
                        - Delete card

                        This service is part of the Banking Microservices System
                        and follows industry-level REST standards, validations,
                        and best practices.
                        """,
                termsOfService = "https://example.com/terms",
                contact = @Contact(
                        name = "Sameer Siddiqui",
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
                        url = "http://localhost:8081"
                ),
                @Server(
                        description = "Production Environment",
                        url = "https://api.bank.com"
                )
        }
)
public class OpenApiConfig {
}
