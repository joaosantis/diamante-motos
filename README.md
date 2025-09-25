# Projeto Diamante - Gestão de Motos

Aplicação Spring MVC com Thymeleaf, Spring Data JPA, Flyway, OAuth2 Login e Docker Compose.

## Tecnologias (segundo semestre)
- Spring Data JPA
- Docker Compose
- Flyway
- OAuth2 Client (ex.: GitHub)
- Thymeleaf (MVC full)

## Como executar (dev)
1. **Pré-requisitos**: Java 21, Maven, Docker Desktop.
2. Subir Postgres + app com Docker Compose:
   ```bash
   docker compose up --build
   ```
3. Acesse: http://localhost:8080 (CRUD exige login OAuth2).

### Configurar OAuth2 com GitHub
1. Crie um OAuth App em https://github.com/settings/developers com callback `http://localhost:8080/login/oauth2/code/github`
2. Crie um arquivo `.env` na raiz com:
   ```env
   GITHUB_CLIENT_ID=seu_id
   GITHUB_CLIENT_SECRET=sua_senha
   ```
3. `docker compose --env-file .env up --build`

## Rodar sem Docker (local)
```bash
docker run --name pg-diamante -e POSTGRES_DB=diamante -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:16
mvn spring-boot:run
```

## Endpoints
- `/` Home
- `/motos` Lista (autenticado)
- `/motos/nova` Criar (autenticado)

## Migrações Flyway
- `V1__init.sql` cria tabela `moto` + dados iniciais.

## Licença
MIT
