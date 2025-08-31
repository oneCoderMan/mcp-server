package com.codersim.mcp.server.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StartupConfig {
    @Value("${server.port:8080}")
    private String port;

    @Bean
    public CommandLineRunner startupInfo() {
        return args -> {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("Calculator MCP Server is starting...");
            System.out.println("SSE endpoint: http://localhost:" + port + "/sse");
            System.out.println("Health check: http://localhost:"+ port +"/actuator/health");
            System.out.println("=".repeat(60) + "\n");
        };
    }
}