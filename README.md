
# 🎬 ScreenMatch Frases

Aplicação Full Stack desenvolvida como desafio prático da formação Java da Alura, com o objetivo de exibir frases de filmes e séries de maneira aleatória, acompanhadas de seus respectivos pôsteres e personagens.

O projeto utiliza Java e Spring Boot no back-end, PostgreSQL para persistência dos dados e HTML, CSS e JavaScript no front-end.

## 🚀 Funcionalidades

- Listagem de filmes cadastrados.
- Sorteio aleatório de frases.
- Exibição do título, pôster, frase e personagem.
- Integração entre front-end e back-end.
- Persistência de dados em banco relacional.
- Tratamento de exceções HTTP.
- Configuração de CORS.
- Retorno de informações no formato JSON.

## 🛠️ Tecnologias utilizadas

### Back-end

- Java 21
- Spring Boot 3.5.0
- Spring Data JPA
- Hibernate
- Maven
- API REST

### Banco de dados

- PostgreSQL
- SQL
- pgAdmin

### Front-end

- HTML5
- CSS3
- JavaScript
- Fetch API

## 📂 Estrutura do projeto

```text
src/main/java/br/com/alura/movie/
│
├── config/
│   └── CorsConfiguration.java
│
├── controller/
│   └── MovieController.java
│
├── dto/
│   ├── MovieDTO.java
│   └── FraseDTO.java
│
├── model/
│   └── Movie.java
│
├── repository/
│   └── MovieRepository.java
│
├── service/
│   └── MovieService.java
│
└── MovieApplication.java
```

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura em camadas, proporcionando
uma melhor organização, separação de responsabilidades
e facilidade de manutenção.

- Model: representação das entidades do banco de dados.
- Repository: comunicação com o banco de dados.
- Service: implementação das regras de negócio.
- Controller: disponibilização dos endpoints REST.
- DTO: transferência e organização dos dados da API.
- Config: configurações da aplicação, incluindo CORS.

## 🔗 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | /movies | Lista todos os filmes cadastrados |
| GET | /series/frases | Retorna uma frase aleatória |

### Exemplo de retorno

GET /series/frases

```json
{
    "titulo": "Batman",
    "poster": "https://image.tmdb.org/t/p/w500/74xTEgt7R36Fpooo50r9T25onhq.jpg",
    "frase": "Eu sou a vingança.",
    "personagem": "Bruce Wayne"
}
```

## 🎲 Sorteio de frases

O sorteio é realizado diretamente no PostgreSQL,
utilizando uma consulta SQL nativa:

```sql
SELECT * FROM movies
WHERE frase IS NOT NULL
AND personagem IS NOT NULL
ORDER BY RANDOM()
LIMIT 1;
```

A consulta seleciona aleatoriamente um registro que
possui uma frase e um personagem cadastrados.

## ⚙️ Como executar o projeto

### Pré-requisitos

- Java 21 ou versão compatível
- Maven
- PostgreSQL
- IntelliJ IDEA ou outra IDE Java
- VS Code com a extensão Live Server

### 1. Configurar o banco de dados

Crie um banco de dados no PostgreSQL:

```sql
CREATE DATABASE movie;
```

### 2. Configurar a variável de ambiente

Configure a variável de ambiente:

```text
DB_PASSWORD
```

Ela deve conter a senha do PostgreSQL.

### 3. Configurar a aplicação

No arquivo application.properties:

```properties
spring.application.name=movie
spring.datasource.url=jdbc:postgresql://localhost:5432/movie
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 4. Executar o back-end

Execute a classe MovieApplication.java ou utilize:

```bash
mvn spring-boot:run
```

A API estará disponível em:

http://localhost:8080

### 5. Cadastrar os dados

Após a criação automática da tabela movies,
cadastre filmes com título, frase, personagem e pôster
no PostgreSQL.

### 6. Executar o front-end

O front-end foi disponibilizado pela Alura:

https://github.com/jacqueline-oliveira/3356-java-desafio-front

Abra o projeto no VS Code e execute o arquivo index.html
utilizando a extensão Live Server.

## 📚 Conhecimentos adquiridos

Durante o desenvolvimento deste projeto, foram praticados:

- Programação orientada a objetos.
- Desenvolvimento de APIs REST.
- Arquitetura em camadas.
- Injeção de dependências.
- Consultas SQL nativas.
- Persistência de dados com JPA e Hibernate.
- Utilização de DTOs e Records.
- Manipulação de Optional e Streams.
- Tratamento de exceções.
- Configuração de CORS.
- Integração entre front-end e back-end.
- Utilização de variáveis de ambiente.

## 🔮 Melhorias futuras

- Implementar endpoints POST, PUT e DELETE.
- Permitir o cadastro de múltiplas frases por filme.
- Implementar testes unitários e de integração.
- Adicionar documentação com Swagger/OpenAPI.
- Utilizar Docker.
- Realizar o deploy da aplicação.

## 🎓 Sobre o projeto

Projeto desenvolvido para fins educacionais como parte
dos estudos de Java e Spring Boot na Alura.

O back-end foi desenvolvido durante o desafio prático.
O front-end foi disponibilizado pela Alura.

## 👨‍💻 Autor

Mateus Henrique Aparecido de Jesus dos Santos

Estudante de Análise e Desenvolvimento de Sistemas,
com foco em desenvolvimento back-end Java,
Spring Boot e bancos de dados relacionais.

---

⭐ Projeto desenvolvido com o objetivo de consolidar
conhecimentos e evoluir profissionalmente na área
de desenvolvimento de software.
