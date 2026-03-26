package com.saas.tarefaapiclient.service;

import com.saas.tarefaapiclient.dto.TarefaDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * SERVICE DO CLIENT - Consome a API REST do servidor.
 *
 * Esta classe e responsavel por fazer requisicoes HTTP para a API
 * que roda na porta 8080 (tarefa-api-server).
 *
 * Usa o RestTemplate, que e um cliente HTTP do Spring que facilita
 * o envio de requisicoes e a conversao automatica de JSON para objetos Java.
 *
 * Fluxo:
 *   Browser -> WebController -> ClientService --HTTP--> API Server (porta 8080)
 *   API Server --JSON--> ClientService -> WebController -> Template Thymeleaf -> Browser
 */

// @Service = Marca como componente Spring da camada de servico.
// O Spring cria uma unica instancia (singleton) e a injeta onde for necessario.
@Service
public class TarefaClientService {

    // RestTemplate = Cliente HTTP do Spring para consumir APIs REST.
    // Ele facilita fazer GET, POST, PUT, DELETE e converte JSON automaticamente.
    // O bean do RestTemplate e criado na classe AppConfig.
    private final RestTemplate restTemplate;

    // URL base da API do servidor. Todas as requisicoes vao para este endereco.
    // Em producao, isso viria de um arquivo de configuracao (application.properties).
    private static final String API_URL = "http://localhost:8080/api/tarefas";

    // Injecao de dependencia: o Spring injeta o RestTemplate automaticamente.
    public TarefaClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Faz GET http://localhost:8080/api/tarefas e retorna a lista de tarefas.
    //
    // getForObject(url, tipo) = faz uma requisicao GET e converte a resposta JSON
    // para o tipo Java especificado.
    //
    // POR QUE TarefaDTO[] (array) em vez de List<TarefaDTO>?
    // O RestTemplate nao consegue converter JSON diretamente para List<TarefaDTO>
    // por causa de uma limitacao do Java chamada "type erasure" (apagamento de tipo generico).
    // Entao recebemos como array e convertemos para List com Arrays.asList().
    public List<TarefaDTO> listarTodas() {
        TarefaDTO[] tarefas = restTemplate.getForObject(API_URL, TarefaDTO[].class);
        return tarefas != null ? Arrays.asList(tarefas) : List.of();
    }

    // Faz POST http://localhost:8080/api/tarefas com o corpo JSON da tarefa.
    //
    // postForObject(url, objetoParaEnviar, tipoRetorno) =
    // 1. Converte o objeto "tarefa" para JSON automaticamente
    // 2. Envia uma requisicao POST com esse JSON no corpo
    // 3. Converte a resposta JSON de volta para TarefaDTO
    //
    // Exemplo do JSON enviado: {"titulo":"Nova tarefa","descricao":"Descricao aqui"}
    public TarefaDTO criar(TarefaDTO tarefa) {
        return restTemplate.postForObject(API_URL, tarefa, TarefaDTO.class);
    }

    // Faz DELETE http://localhost:8080/api/tarefas/{id}
    //
    // delete(url) = envia uma requisicao HTTP DELETE.
    // O servidor responde com 204 (No Content) e o RestTemplate nao retorna nada (void).
    public void deletar(Long id) {
        restTemplate.delete(API_URL + "/" + id);
    }
}
