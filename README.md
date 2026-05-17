# Biblioteca API 📚

API REST desenvolvida com Spring Boot para gerenciamento de autores e livros.

O projeto foi criado como trabalho final da disciplina, aplicando conceitos de:
- CRUD completo
- relacionamento entre entidades
- autenticação
- filtros e ordenação
- tratamento de exceções
- logs
- arquitetura em camadas

---

# Tecnologias utilizadas

- Java 21
- Spring Boot 3.5.14
- Spring Data JPA
- Spring Security
- H2 Database
- Maven
- Lombok
- Postman

---

# Estrutura do projeto

```text
BIBLIOTECA-API
│
├── .mvn
│
├── src
│   │
│   ├── main
│   │   │
│   │   ├── java
│   │   │   │
│   │   │   └── com
│   │   │       │
│   │   │       └── posgraduacao
│   │   │           │
│   │   │           └── biblioteca
│   │   │               │
│   │   │               ├── controller
│   │   │               │   ├── AutorController.java
│   │   │               │   └── LivroController.java
│   │   │               │
│   │   │               ├── exception
│   │   │               │   ├── GlobalExceptionHandler.java
│   │   │               │   └── RecursoNaoEncontradoException.java
│   │   │               │
│   │   │               ├── model
│   │   │               │   ├── Autor.java
│   │   │               │   └── Livro.java
│   │   │               │
│   │   │               ├── repository
│   │   │               │   ├── AutorRepository.java
│   │   │               │   └── LivroRepository.java
│   │   │               │
│   │   │               ├── security
│   │   │               │   └── SecurityConfig.java
│   │   │               │
│   │   │               ├── service
│   │   │               │   ├── AutorService.java
│   │   │               │   └── LivroService.java
│   │   │               │
│   │   │               └── BibliotecaApiApplication.java
│   │   │
│   │   └── resources
│   │
│   └── test
│
├── target
│
├── .gitattributes
├── .gitignore
├── HELP.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

# Entidades

## Autor

Representa os autores cadastrados no sistema.

Campos:
- id
- nome
- nacionalidade

---

## Livro

Representa os livros cadastrados.

Campos:
- id
- titulo
- isbn
- anoPublicacao
- autor

---

# Relacionamento

O sistema possui relacionamento:

```text
Autor 1 ---- N Livro
```

Um autor pode possuir vários livros.

---

# Funcionalidades implementadas

## CRUD de Livro

- Criar livro
- Listar livros
- Buscar livro por ID
- Atualizar livro
- Excluir livro

---

## CRUD de Autor

- Criar autor
- Listar autores
- Buscar autor por ID

---

# Associação entre entidades

Endpoints para:
- associar livro ao autor
- remover autor do livro

---

# Segurança

O projeto utiliza Spring Security com autenticação Basic Auth.

Rotas protegidas:
- POST
- PUT
- DELETE

---

# Tratamento de exceções

Foi implementado tratamento global de erros utilizando:

```java
@RestControllerAdvice
```

E exceções personalizadas para recursos não encontrados.

---

# Logs

Foram adicionados logs utilizando SLF4J na camada Service para rastreamento das operações da aplicação.

---

# Banco de dados

O projeto utiliza banco H2 em memória.

## Console H2

```text
http://localhost:8080/h2-console
```

## Configuração H2

```text
JDBC URL: jdbc:h2:mem:biblioteca-db
User: sa
Password:
```

---

## Autenticação da API

A API utiliza Spring Security com Basic Auth.

```text
Username: user
Password: gerada automaticamente no terminal ao iniciar a aplicação
```

# Executando o projeto

## Clonar o projeto

```bash
git clone URL_DO_REPOSITORIO
```

---

## Executar aplicação

```bash
.\mvnw.cmd spring-boot:run
```

---

# Endpoints principais

# Autor

## Criar autor

```http
POST /api/autores
```

## Listar autores

```http
GET /api/autores
```

---

# Livro

## Criar livro

```http
POST /api/livros
```

## Listar livros

```http
GET /api/livros
```

## Buscar livro por ID

```http
GET /api/livros/{id}
```

## Atualizar livro

```http
PUT /api/livros/{id}
```

## Excluir livro

```http
DELETE /api/livros/{id}
```

---

# Filtros e ordenação

## Filtrar por título

```http
GET /api/livros?titulo=clean
```

## Ordenar por ano

```http
GET /api/livros?ordenarPor=anoPublicacao&direcao=desc
```

---

# Associação entre entidades

## Associar livro ao autor

```http
PUT /api/livros/{livroId}/autor/{autorId}
```

## Remover autor do livro

```http
DELETE /api/livros/{livroId}/autor
```

---

# Vídeo de apresentação

Link do vídeo:

```text
https://www.youtube.com/watch?v=SyVMttTiAbQ
```

---

# Integrantes

- Israel Tavares