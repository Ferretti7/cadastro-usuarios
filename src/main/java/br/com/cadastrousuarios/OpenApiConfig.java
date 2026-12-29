
package br.com.cadastrousuarios;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configurarDocumentacao() {

        return new OpenAPI()
                .info(new Info()
                        .title("API de Cadastro de Usuários")
                        .version("1.0.0")
                        .description(
                                "API REST para cadastro de usuários, " +
                                        "validação de dados e controle de idempotência."
                        ));
    }
}
