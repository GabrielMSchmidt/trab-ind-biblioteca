# API de Gerenciamento de Livros (Trabalho Individual)

**Aluno - Gabriel Marochi Schmidt**

Este projeto consiste em uma API RESTful desenvolvida com Spring Boot para gerenciar o acervo de uma biblioteca. A aplicação permite realizar operações de CRUD (Criar, Ler, Atualizar e Deletar) para a entidade `Livro`.

## Endpoints da API

A seguir estão os endpoints disponíveis para interagir com a API. Você pode usar ferramentas como o Postman, Insomnia ou o próprio arquivo de requisições do VSCode para testá-los.

---

### 1. Listar todos os livros

Retorna uma lista com todos os livros cadastrados no banco de dados.

- **Método:** `GET`
- **URL:** `http://localhost:8080/livros`

---

### 2. Buscar livro por ID

Retorna um livro específico com base no seu `id`. Se o livro não for encontrado, retorna o status `404 Not Found`.

- **Método:** `GET`
- **URL:** `http://localhost:8080/livros/{id}`
- **Exemplo:**
  ```http
  GET http://localhost:8080/livros/1
  ```

---

### 3. Cadastrar um novo livro

Cria um novo livro no banco de dados. Os campos `titulo`, `qtdPaginas` e `autor` são obrigatórios e validados.

- **Método:** `POST`
- **URL:** `http://localhost:8080/livros`
- **Corpo da Requisição (JSON):**
  ```json
  {
    "titulo": "O menino da lista de Schindler",
    "qtdPaginas": 256,
    "publicacao": {
        "autor": "Leon Leyson",
        "dataPublicacao": "2014-10-10",
        "editora": "Rocco"
    }
  }
  ```

---

### 4. Atualizar um livro existente

Atualiza os dados de um livro existente com base no seu `id`. Se o livro não for encontrado, retorna o status `404 Not Found`.

- **Método:** `PUT`
- **URL:** `http://localhost:8080/livros/{id}`
- **Corpo da Requisição (JSON):**
  ```json
  {
    "titulo": "O menino da lista de Schindler",
    "qtdPaginas": 256,
    "publicacao": {
      "autor": "Leon Leyson",
      "dataPublicacao": "2014-10-10",
      "editora": "ROCCO"
    }
  }
  ```
- **Exemplo:**
  ```http
  PUT http://localhost:8080/livros/1
  ```

---

### 5. Deletar um livro

Remove um livro do banco de dados com base no seu `id`.

- **Método:** `DELETE`
- **URL:** `http://localhost:8080/livros/{id}`
- **Exemplo:**
  ```http
  DELETE http://localhost:8080/livros/1
  ```

## Validações e Tratamento de Erros

A API realiza validações nos dados enviados nas requisições `POST` e `PUT`.

- **Título:** Não pode ser vazio e deve ter no máximo 40 caracteres.
- **Quantidade de Páginas:** Não pode ser nulo.
- **Autor:** Não pode ser vazio e deve ter no máximo 25 caracteres.

Caso alguma dessas regras seja violada, a API retornará o status `400 Bad Request` com uma mensagem detalhando o(s) erro(s) encontrado(s).