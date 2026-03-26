package com.saas.tarefaapiclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CLASSE PRINCIPAL da aplicacao cliente.
 *
 * Funciona exatamente como a classe principal do servidor:
 * - @SpringBootApplication escaneia os componentes e configura tudo automaticamente
 * - SpringApplication.run() inicia o servidor Tomcat embutido
 *
 * Esta aplicacao roda na porta 8081 (configurado em application.properties)
 * e serve paginas HTML renderizadas com Thymeleaf.
 *
 * IMPORTANTE: O servidor (porta 8080) DEVE estar rodando antes de iniciar o cliente,
 * pois o cliente faz requisicoes HTTP para a API do servidor.
 */
@SpringBootApplication
public class TarefaApiClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(TarefaApiClientApplication.class, args);
    }
}
