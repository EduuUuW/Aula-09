package com.saas.tarefaapiclient.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * CLASSE DE CONFIGURACAO - Define beans adicionais para o Spring.
 *
 * O QUE E UM BEAN?
 * Bean e um objeto gerenciado pelo Spring. O Spring cria a instancia,
 * controla seu ciclo de vida, e o injeta onde for necessario.
 *
 * POR QUE esta classe existe?
 * O RestTemplate NAO e criado automaticamente pelo Spring Boot.
 * Precisamos dizer ao Spring: "crie um RestTemplate e deixe disponivel para injecao".
 * Isso e feito criando um metodo @Bean dentro de uma classe @Configuration.
 */

// @Configuration = Indica que esta classe contem definicoes de beans.
// O Spring processa esta classe durante a inicializacao e registra
// todos os metodos @Bean no container IoC.
@Configuration
public class AppConfig {

    // @Bean = O objeto retornado por este metodo sera gerenciado pelo Spring.
    // Qualquer classe que precisar de um RestTemplate (como TarefaClientService)
    // recebera ESTA mesma instancia via Injecao de Dependencia.
    //
    // RestTemplate = Cliente HTTP do Spring para consumir APIs REST.
    // Ele sabe enviar requisicoes HTTP (GET, POST, PUT, DELETE)
    // e converter automaticamente JSON <-> objetos Java usando Jackson.
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
