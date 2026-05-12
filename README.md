# Catálogo de Livros - TADS/IFRS

Este projeto implementa um sistema de catálogo de livros demonstrando diferentes abordagens de persistência e otimização de consultas, conforme os requisitos do Trabalho 1 da cadeira de tópicos em bancos de dados.

## 🛠 Tecnologias Utilizadas
* **Linguagem:** Java 21
* **Framework:** Spring Boot 3
* **Interface:** Spring MVC, Thymeleaf, Bootstrap 5
* **Banco de Dados:** PostgreSQL + JDBC + JPA/Hibernate
* **Cache:** Redis
* **Infraestrutura:** Docker Compose

## Como Executar o Projeto

**Pré-requisitos:** **Java (JDK)** e **Docker/Docker Desktop**. Não é necessário ter o Maven instalado (o projeto utiliza o Maven Wrapper).

### Passo 1: Subir a Infraestrutura (Postgres + Redis) e a Aplicação

execute `docker-compose up -d` e depois `./mvnw spring-boot:run` (Linux/Mac) ou `mvnw.cmd spring-boot:run` (Windows)

### Passo 2: Acessar a Interface
Após o terminal exibir que o Tomcat iniciou (geralmente em menos de 5 segundos), abra o seu navegador e acesse:

**[http://localhost:8080/books](http://localhost:8080/books)**

## Teste de Desempenho
O teste de desempenho automatizado está configurado na classe principal (`BookCatalogApplication`). Sempre que a aplicação é iniciada, ela executa a listagem com e sem cache e imprime o resultado no console do terminal. 

Você também pode verificar o tempo de resposta em milissegundos diretamente no topo da interface web após cada requisição.