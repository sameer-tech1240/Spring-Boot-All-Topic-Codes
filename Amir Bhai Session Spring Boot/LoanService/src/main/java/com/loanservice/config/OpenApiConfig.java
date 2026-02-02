package com.loanservice.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Loan Management Service API", version = "1.0.0", description = """
		This is the Loan Service REST API.

		Features:
		- Create loan
		- View loan details
		- List all loans
		- Update loan details
		- Change loan status
		- Close loan

		This service is part of the Banking Microservices System
		and follows industry-level REST standards, validations,
		and best practices.
		""", contact = @Contact(name = 	"Sameer Siddiqui", email = "sameer.tech953@gmail.com"), license = @License(name = "Apache 2.0", url = "https://www.apache.org/licenses/LICENSE-2.0")), servers = {
		@Server(description = "Local Environment", url = "http://localhost:8082") })
public class OpenApiConfig {
}
