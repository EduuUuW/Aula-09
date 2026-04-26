# Tarefa API com Autenticação

## Requisitos implementados
- [x] R1. H2 substituído por PostgreSQL
- [x] R2. Aplicação sobe e cria tabelas automaticamente
- [x] R3. Spring Security e Thymeleaf adicionados
- [x] R4. Entidade Usuario criada
- [x] R5. UsuarioRepository com findByUsername
- [x] R6. PasswordEncoder com BCrypt
- [x] R7. CustomUserDetailsService
- [x] R8. SecurityConfig com página /login customizada
- [x] R9. login.html + LoginController
- [x] R10. Dois usuários semeados com BCrypt
- [x] R11. /api/tarefas/** e Swagger exigem login

## Subir o banco (Docker)
```bash
docker run -d \
  --name tarefa-postgres \
  -e POSTGRES_USER=tarefa \
  -e POSTGRES_PASSWORD=tarefa123 \
  -e POSTGRES_DB=tarefadb \
  -p 5432:5432 \
  postgres:16
```

## Usuários de teste
| Usuário | Senha     |
|---------|-----------|
| admin   | admin123  |
| joao    | joao123   |

## Como rodar
```bash
./mvnw spring-boot:run
```
Acesse: http://localhost:8080/swagger-ui.html