# API de Cadastro de Usuários | User Registration API

## 🇧🇷 Português

API REST desenvolvida com Java e Spring Boot para cadastro de usuários, validação de dados e controle de idempotência.

### Tecnologias
- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- Spring Validation
- SpringDoc OpenAPI (Swagger)

### Funcionalidades
- Cadastro de usuários com nome e idade.
- Validação automática dos dados recebidos.
- Tratamento global de exceções.
- Documentação interativa com Swagger.
- Controle de idempotência utilizando `Idempotency-Key`.

### Endpoint

`POST /usuarios`

Cabeçalho obrigatório:

`Idempotency-Key: identificador-unico`

Exemplo de JSON:

```json
{
  "nome": "Lucas",
  "idade": 25
}
```

### Documentação Swagger

`http://localhost:8080/swagger-ui/index.html`

### Observação
O armazenamento da idempotência é realizado em memória, sem persistência em banco de dados.

---

## 🇺🇸 English

REST API developed with Java and Spring Boot for user registration, data validation, and idempotency control.

### Technologies
- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- Spring Validation
- SpringDoc OpenAPI (Swagger)

### Features
- User registration with name and age.
- Automatic input validation.
- Global exception handling.
- Interactive API documentation with Swagger.
- Idempotency control using `Idempotency-Key`.

### Endpoint

`POST /usuarios`

Required header:

`Idempotency-Key: unique-identifier`

JSON example:

```json
{
  "nome": "Lucas",
  "idade": 25
}
```

### Swagger Documentation

`http://localhost:8080/swagger-ui/index.html`

### Note
Idempotency data is stored in memory, without database persistence.

---

**Project status:** Educational project developed for Java and Spring Boot practice.
