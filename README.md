# Catálogo de Livros - TADS/IFRS

Este projeto implementa um sistema de catálogo de livros demonstrando diferentes abordagens de persistência e otimização de consultas, conforme os requisitos do Trabalho 1 da disciplina de Tópicos em Bancos de Dados.

**Desenvolvido por:** João Vitor da Silveira Bastos
**Instituição:** IFRS - Campus Rio Grande

---

## Tecnologias Utilizadas
* **Linguagem:** Java 21
* **Framework:** Spring Boot 3
* **Interface:** Spring MVC, Thymeleaf, Bootstrap 5
* **Banco de Dados:** PostgreSQL + JDBC + JPA/Hibernate
* **Cache:** Redis
* **Infraestrutura:** Docker Compose

---

## Como Executar o Projeto

**Pré-requisitos:** É necessário possuir o **Java (JDK)** e o **Docker/Docker Desktop** rodando na sua máquina. Não é necessário ter o Maven instalado (o projeto utiliza o Maven Wrapper).

### Passo 1: Subir a Infraestrutura e a Aplicação

Abra o terminal na raiz do projeto e inicie os contêineres do Postgres e Redis:
```bash
docker-compose up -d
```

Em seguida, inicie a aplicação Spring Boot de acordo com o seu sistema operacional:

**Linux / Mac:**
```bash
./mvnw spring-boot:run
```

**Windows:**
```cmd
mvnw.cmd spring-boot:run
```

### Passo 2: Acessar a Interface
Após o terminal exibir que o Tomcat iniciou (geralmente em menos de 5 segundos), abra o seu navegador e acesse:

**[http://localhost:8080/books](http://localhost:8080/books)**

---

## Teste de Desempenho
O teste de desempenho automatizado está configurado na classe principal (`BookCatalogApplication`). Sempre que a aplicação é iniciada, ela executa a listagem com e sem cache e imprime o resultado no console do terminal. 

Você também pode verificar o tempo de resposta em milissegundos diretamente na interface web após cada requisição.