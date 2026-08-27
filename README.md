# API Filmes

API REST desenvolvida em Java com Spring Boot para gerenciamento de um catálogo de filmes, incluindo gêneros, produtoras e elenco (artistas e suas funções em cada filme). O projeto também conta com autenticação baseada em JWT usando Spring Security.

## Sobre o projeto

A aplicação expõe endpoints CRUD para os seguintes recursos:

- **Filmes**: título, gênero e produtoras associadas.
- **Gêneros**: categorias dos filmes (ex.: Ação, Aventura).
- **Produtoras**: empresas responsáveis pelos filmes.
- **Elenco**: relaciona um filme, um artista e a função exercida por ele (ex.: Ator, Diretor).
  - **Artistas**: pessoas que participam dos filmes.
  - **Funções**: papéis desempenhados pelos artistas (ex.: Ator, Diretor).
- **Usuários**: cadastro usado para autenticação via login e emissão de token JWT.

## Tecnologias utilizadas

- Java 21
- Spring Boot 3.3.3
- Spring Data JPA
- Spring Security + JWT (java-jwt, Auth0)
- MySQL 5.7
- Gradle
- Lombok
- Docker / Docker Compose

## Estrutura do projeto

```
src/main/java/application/
├── auth/          # Autenticação: usuário, geração/validação de token JWT
├── controller/     # Controller de página inicial (JSP)
├── elenco/         # Elenco, artistas e funções
├── filmes/          # Filmes
├── generos/         # Gêneros
├── produtoras/       # Produtoras
└── WebApplication.java  # Classe principal (main)

src/main/resources/
└── application.properties  # Configurações da aplicação (banco, JSP, etc.)

src/main/testes/       # Arquivos .http com exemplos de requisições para cada recurso

assets/data/          # Scripts SQL de schema e dados iniciais usados pelo Docker Compose
```

## Pré-requisitos

- Java 21 (JDK)
- Docker e Docker Compose (para o banco de dados MySQL)
- Não é necessário ter o Gradle instalado localmente, pois o projeto inclui o Gradle Wrapper (`gradlew`)

## Configuração

1. Clone o repositório:

   ```bash
   git clone <url-do-repositorio>
   cd API-filmes
   ```

2. Suba o banco de dados MySQL com Docker Compose:

   ```bash
   docker compose up -d
   ```

   Isso cria um container MySQL na porta `3306` com o banco `application`, já populado com os scripts em `assets/data/0-schema.sql` e `assets/data/1-populate.sql`.

3. Verifique as configurações de conexão em `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/application
   spring.datasource.username=root
   spring.datasource.password=rootpass
   ```

   Esses valores já correspondem às credenciais definidas no `docker-compose.yml`. Ajuste-os caso utilize outra configuração de banco.

## Como rodar

Com o banco de dados em execução, inicie a aplicação usando o Gradle Wrapper:

```bash
./gradlew bootRun
```

No Windows:

```bash
gradlew.bat bootRun
```

A aplicação sobe por padrão em `http://localhost:8080`.

## Autenticação

A API utiliza autenticação baseada em usuário/senha com emissão de token JWT (válido por 2 horas). O usuário padrão criado pelo script de população do banco é:

- **username**: `admin`
- **password**: `root`

Após autenticar, utilize o token JWT retornado no cabeçalho `Authorization` das requisições subsequentes aos endpoints protegidos.

## Endpoints principais

| Recurso    | Endpoint       |
|------------|----------------|
| Filmes     | `/filmes`      |
| Gêneros    | `/generos`     |
| Produtoras | `/produtoras`  |
| Artistas   | `/artistas`    |
| Funções    | `/funcoes`     |
| Elenco     | `/elencos`     |

Cada recurso expõe os métodos:

- `GET /recurso` — lista todos os registros
- `GET /recurso/{id}` — busca um registro pelo id
- `POST /recurso` — cria um novo registro
- `PUT /recurso/{id}` — atualiza um registro existente
- `DELETE /recurso/{id}` — remove um registro

Exemplos de requisições para cada recurso estão disponíveis em `src/main/testes/` (arquivos `.http`, compatíveis com a extensão REST Client do VS Code).

## Ambiente de desenvolvimento (opcional)

O projeto inclui configuração de Dev Container (`.devcontainer/`) e Gitpod (`.gitpod.yml`), permitindo abrir o repositório em um ambiente já configurado com Java 21, Gradle e as extensões recomendadas do VS Code (Java Pack, REST Client).
