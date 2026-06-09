package org.example.dronelog.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // TODO: deixar a documentação compatível com o tema da API.
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema DroneLog")
                        .version("1.0")
                        .description("A DroneLog é focada em registrar operações de mapeamento, inspeção e monitoramento com drones."));
    }
}
