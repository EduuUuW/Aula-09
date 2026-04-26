package com.saas.tarefaapiserver;

import com.saas.tarefaapiserver.model.Tarefa;
import com.saas.tarefaapiserver.model.Usuario;
import com.saas.tarefaapiserver.repository.TarefaRepository;
import com.saas.tarefaapiserver.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TarefaApiServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TarefaApiServerApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(TarefaRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Tarefa("Estudar Spring Boot", "Revisar os conceitos de Spring Boot e Spring Data JPA"));
                repository.save(new Tarefa("Fazer exercicio de JPA", "Completar o exercicio pratico sobre mapeamento de entidades"));
                repository.save(new Tarefa("Configurar banco H2", "Testar a configuracao do banco de dados em memoria H2"));
                repository.save(new Tarefa("Criar API REST", "Implementar endpoints REST para o CRUD de tarefas"));
                repository.save(new Tarefa("Testar endpoints", "Usar Postman ou curl para testar todos os endpoints da API"));
                System.out.println("=== 5 tarefas inseridas! ===");
            } else {
                System.out.println("=== Tarefas ja existem (" + repository.count() + ") ===");
            }
        };
    }

    @Bean
    CommandLineRunner initUsuarios(UsuarioRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Usuario("admin", encoder.encode("admin123"), "ADMIN"));
                repo.save(new Usuario("joao", encoder.encode("joao123"), "USUARIO"));
                System.out.println("=== 2 usuarios inseridos! ===");
                System.out.println("    admin / admin123");
                System.out.println("    joao  / joao123");
            } else {
                System.out.println("=== Usuarios ja existem (" + repo.count() + ") ===");
            }
        };
    }
}