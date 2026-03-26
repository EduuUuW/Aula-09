package com.saas.tarefaapiclient.controller;

import com.saas.tarefaapiclient.dto.TarefaDTO;
import com.saas.tarefaapiclient.service.TarefaClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * CONTROLLER WEB (MVC) - Controla a interface web com Thymeleaf.
 *
 * DIFERENCA IMPORTANTE entre @Controller e @RestController:
 * - @RestController -> retorna DADOS (JSON) diretamente no corpo da resposta
 * - @Controller     -> retorna o NOME DE UM TEMPLATE HTML para o Thymeleaf renderizar
 *
 * Este controller recebe requisicoes do navegador, chama o ClientService
 * (que consome a API REST), e retorna templates HTML renderizados.
 *
 * Fluxo de uma requisicao:
 * 1. Usuario acessa http://localhost:8081/tarefas no navegador
 * 2. Este controller recebe a requisicao
 * 3. Chama o ClientService que faz GET para http://localhost:8080/api/tarefas
 * 4. Recebe os dados da API
 * 5. Coloca os dados no Model (disponibiliza para o template)
 * 6. Retorna o nome do template ("tarefas/lista")
 * 7. O Thymeleaf renderiza o HTML com os dados e envia ao navegador
 */

// @Controller = Marca como controller Spring MVC (nao REST!).
// Os metodos retornam NOMES DE TEMPLATES (Strings), nao dados.
@Controller

// @RequestMapping("/tarefas") = Todas as URLs deste controller comecam com /tarefas
@RequestMapping("/tarefas")
public class TarefaWebController {

    // Injecao de dependencia do servico que consome a API REST.
    private final TarefaClientService clientService;

    public TarefaWebController(TarefaClientService clientService) {
        this.clientService = clientService;
    }

    // GET /tarefas -> Exibe a pagina com a lista de tarefas e o formulario de criacao.
    //
    // O parametro "Model" e um mapa (chave-valor) usado para passar dados
    // do controller para o template Thymeleaf.
    // model.addAttribute("chave", valor) -> no template, acessa com ${chave}
    @GetMapping
    public String listar(Model model) {
        // Adiciona a lista de tarefas ao model.
        // No template, acessamos com ${tarefas} e iteramos com th:each.
        model.addAttribute("tarefas", clientService.listarTodas());

        // Adiciona um objeto vazio de TarefaDTO ao model.
        // Ele e usado pelo formulario de criacao - o Thymeleaf vincula
        // os campos do formulario aos atributos deste objeto (th:object, th:field).
        model.addAttribute("novaTarefa", new TarefaDTO());

        // Retorna o nome do template Thymeleaf a ser renderizado.
        // "tarefas/lista" = arquivo em src/main/resources/templates/tarefas/lista.html
        return "tarefas/lista";
    }

    // POST /tarefas -> Cria uma nova tarefa (recebe dados do formulario HTML).
    //
    // @ModelAttribute = Vincula os dados do formulario HTML a um objeto Java.
    // O Thymeleaf preenche automaticamente os atributos do TarefaDTO
    // com os valores dos campos do formulario (titulo, descricao).
    //
    // Diferenca entre @ModelAttribute e @RequestBody:
    // - @ModelAttribute: dados vem de um FORMULARIO HTML (application/x-www-form-urlencoded)
    // - @RequestBody: dados vem como JSON no corpo da requisicao
    @PostMapping
    public String criar(@ModelAttribute TarefaDTO tarefa) {
        // Envia a tarefa para a API REST via POST
        clientService.criar(tarefa);

        // "redirect:/tarefas" = apos criar, redireciona o navegador para GET /tarefas.
        // Isso segue o padrao PRG (Post-Redirect-Get), que evita que o usuario
        // reenvie o formulario acidentalmente ao atualizar a pagina (F5).
        return "redirect:/tarefas";
    }

    // POST /tarefas/{id}/deletar -> Deleta uma tarefa.
    //
    // POR QUE POST e nao DELETE?
    // Formularios HTML so suportam GET e POST. Para fazer DELETE,
    // precisariamos de JavaScript (fetch/AJAX). Como queremos manter
    // o exemplo simples, usamos POST com uma rota "/deletar".
    //
    // @PathVariable = Extrai o {id} da URL, igual ao servidor.
    @PostMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id) {
        // Envia DELETE para a API REST
        clientService.deletar(id);

        // Redireciona para a lista atualizada (padrao PRG)
        return "redirect:/tarefas";
    }
}
