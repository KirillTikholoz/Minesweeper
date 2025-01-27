package org.example.configs;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Сапер",
                description = "API для игры в сапер"
        ),
        servers = {
                @Server(
                        url = "http://localhost:8000"
                )
        }
)
public class OpenApiConfig {
}
