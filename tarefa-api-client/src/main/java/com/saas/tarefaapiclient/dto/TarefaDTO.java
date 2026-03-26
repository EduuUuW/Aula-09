package com.saas.tarefaapiclient.dto;

import java.time.LocalDateTime;

/**
 * DTO - Data Transfer Object (Objeto de Transferencia de Dados).
 *
 * O QUE E UM DTO?
 * E uma classe simples usada apenas para TRANSPORTAR dados entre sistemas.
 * Ela NAO tem logica de negocio, NAO tem anotacoes JPA, e NAO se conecta ao banco.
 *
 * POR QUE usar DTO em vez da entidade Tarefa do servidor?
 * - O CLIENT nao tem acesso ao banco de dados (nao tem JPA/H2 como dependencia)
 * - O CLIENT nao precisa saber que existe uma tabela "tarefas" - ele so precisa dos dados
 * - O DTO espelha a estrutura JSON que a API retorna, para facilitar a conversao
 *
 * Fluxo: API retorna JSON -> Jackson converte JSON para TarefaDTO -> Client usa o DTO
 *
 * NOTA: Esta classe tem os MESMOS campos que a entidade Tarefa do servidor,
 * mas sem nenhuma anotacao JPA (@Entity, @Id, @Column, etc.).
 * Os nomes dos campos DEVEM coincidir com as chaves do JSON da API
 * para que o Jackson consiga fazer a conversao automatica.
 */
public class TarefaDTO {

    private Long id;
    private String titulo;
    private String descricao;
    private Boolean concluida;
    private LocalDateTime dataCriacao;

    // Construtor vazio - necessario para o Jackson (conversao JSON <-> Objeto)
    // e para o Thymeleaf (criacao de objetos no formulario).
    public TarefaDTO() {
    }

    // Construtor de conveniencia
    public TarefaDTO(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
    }

    // Getters e Setters - necessarios para:
    // 1. Jackson converter JSON da API para este objeto (usa setters)
    // 2. Jackson converter este objeto para JSON ao enviar para a API (usa getters)
    // 3. Thymeleaf acessar os valores no template HTML (usa getters)
    // 4. Thymeleaf preencher o objeto com dados do formulario (usa setters)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getConcluida() {
        return concluida;
    }

    public void setConcluida(Boolean concluida) {
        this.concluida = concluida;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
