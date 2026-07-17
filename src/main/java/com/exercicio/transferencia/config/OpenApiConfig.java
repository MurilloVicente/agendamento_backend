package com.exercicio.transferencia.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI api() {

        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")))
                .info(
                        new Info()
                                .title("API de Transferências Financeiras")
                                .description("""
                                        API RESTful para agendamento e gerenciamento de transferências financeiras.
                                        
                                        ## Conceitos REST Implementados:
                                        - **Padrão de Resposta Uniforme**: Todas as respostas seguem um padrão ApiResponse com campos: success, message, data, timestamp, statusCode
                                        - **Códigos HTTP Semânticos**: 200 OK, 201 CREATED, 400 Bad Request, 500 Internal Server Error
                                        - **Recursos Nomeados**: Endpoints representam recursos (/transferencias) e ações via verbos HTTP
                                        - **Tratamento de Erros Centralizado**: Exceções mapeadas para respostas consistentes
                                        
                                        ## Fluxo de Transferência:
                                        1. Agendar uma transferência com data futura
                                        2. O sistema calcula taxa automaticamente conforme regras de dias
                                        3. Listar ou buscar detalhes de transferências agendadas
                                        4. Cancelar se necessário
                                        
                                        ## Regras de Taxa por Dias:
                                        - 0 dias: Taxa fixa R$ 3,00 + 2,5% do valor
                                        - 1-10 dias: Taxa fixa R$ 12,00
                                        - 11-20 dias: 8,2% do valor
                                        - 21-30 dias: 6,9% do valor
                                        - 31-40 dias: 4,7% do valor
                                        - 41-50 dias: 1,7% do valor
                                        """)
                                .version("1.0.0")
                                .contact(new Contact()
                                        .name("Suporte")
                                        .email("suporte@transferencias.com"))
                                .license(new License()
                                        .name("Apache 2.0")
                                        .url("https://www.apache.org/licenses/LICENSE-2.0.html"))
                );

    }

}
