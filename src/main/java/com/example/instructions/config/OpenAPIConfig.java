package com.example.instructions.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenAPIConfig {
    @Value("http://localhost:8080")
    private String devUrl;
    @Value("https://test.com")
    private String testUrl;

    @Bean
    public OpenAPI openAPI() {
        Server devServer = new Server();
        devServer.setUrl(devUrl);
        devServer.setDescription("Server URL in Development environment");
        Server testServer = new Server();
        testServer.setUrl(testUrl);
        testServer.setDescription("Server URL in test environment");
        Contact contact = new Contact();
        contact.setEmail("test@gmail.com");
        contact.setName("stocktrade");
        contact.setUrl("https://www.stocktrade.com");
        License mitLicense = new License().name("MIT License").url("https://choosealicense.com/licenses/mit/");
        Info info = new Info()
                .title("Tutorial Management API")
                .version("1.0")
                .contact(contact)
                .description("This API exposes endpoints to manage tutorials.").termsOfService("https://www.bezkoder.com/terms")
                .license(mitLicense);
        return new OpenAPI().info(info).servers(List.of(devServer,testServer));
    }
}
