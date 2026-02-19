# ForumHub API

## Descricao

A ForumHub API é uma aplicacao backend desenvolvida com Spring Boot para gerenciar um fórum de discussoes. A API permite a criacao, listagem, atualizacao e exclusao de tópicos, além de possuir um sistema de autenticacao e autorizacao baseado em tokens JWT (JSON Web Tokens).

## Tecnologias Utilizadas

* **Java 25**: Linguagem de programacao principal.
* **Spring Boot 4.0.2**: Framework para desenvolvimento da aplicacao.
* **Spring Security**: Para controle de autenticacao e autorizacao.
* **Spring Data JPA**: Para persistência de dados e comunicacao com o banco de dados.
* **MySQL**: Banco de dados relacional.
* **Flyway**: Ferramenta de migracao de banco de dados para controle de versao de schemas.
* **Lombok**: Biblioteca para reducao de código boilerplate.
* **Docker Compose**: Para orquestracao do ambiente de banco de dados.

## Estrutura do Banco de Dados

O sistema utiliza duas tabelas principais gerenciadas via Flyway:

1. **users**: Armazena informacoes de usuários, senhas criptografadas e permissões (roles).
2. **topico**: Armazena as postagens do fórum, incluindo título, mensagem, status, curso e o vínculo com o autor.

## Funcionalidades

### Seguranca e Autenticacao

* **Registro e Login**: Endpoints para criacao de novos usuários e autenticacao.
* **JWT**: Geracao de tokens com validade de 300 segundos para autenticar requisicoes subsequentes.
* **Hierarquia de Roles**: O sistema define as roles `ADMIN` e `USER`. Usuários com perfil `ADMIN` possuem todas as permissões de `USER`.

### Gerenciamento de Tópicos

* **Criacao**: Requer autenticacao. O autor é definido automaticamente com base no usuário logado.
* **Listagem**: Retorna uma lista paginada de tópicos, ordenada por data de criacao de forma decrescente por padrao.
* **Consulta por ID**: Recupera detalhes de um tópico específico.
* **Atualizacao**: Permite modificar informacoes de um tópico existente.
* **Exclusao**: Remove um tópico do sistema.

## Configuracao do Ambiente

### Pre-requisitos

* Java 25 instalado.
* Docker e Docker Compose instalados.

### Execucao

1. **Banco de Dados**: Suba o serviço do MySQL utilizando o Docker Compose:
```bash
docker-compose up -d

```


As credenciais padrao estao configuradas no arquivo `compose.yaml`.
2. **Aplicacao**: Execute o projeto utilizando o Maven Wrapper:
* No Linux/macOS: `./mvnw spring-boot:run`
* No Windows: `.\mvnw.cmd spring-boot:run`



## Endpoints Principais

### Autenticacao (`/user`)

* `POST /user/register`: Registra um novo usuário.
* `POST /user/login`: Autentica um usuário e retorna o token JWT.

### Tópicos (`/topic`)

* `GET /topic`: Lista tópicos (Paginado).
* `GET /topic/{id}`: Busca tópico por ID.
* `POST /topic`: Cria um novo tópico (Requer role ADMIN para postagem direta conforme configuracao de seguranca).
* `PUT /topic/{id}`: Atualiza um tópico.
* `DELETE /topic/{id}`: Remove um tópico.