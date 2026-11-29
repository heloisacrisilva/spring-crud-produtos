# API de Produtos

API REST para cadastrar, consultar, atualizar e excluir produtos. O projeto foi desenvolvido com Java e Spring Boot.

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Maven

## Requisitos

- JDK 21 ou superior

O Maven Wrapper está incluído no diretório `crud-produtos`, então não é necessário instalar o Maven separadamente.

## Como executar

Na raiz do repositório, entre na pasta do projeto e inicie a aplicação:

```bash
cd crud-produtos
./mvnw spring-boot:run
```

No Windows PowerShell, use:

```powershell
cd crud-produtos
.\mvnw.cmd spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

Para empacotar o projeto:

```bash
./mvnw clean package
```

No Windows, substitua `./mvnw` por `./mvnw.cmd`.

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/produtos/healthCheck` | Verifica se a API está no ar |
| `GET` | `/produtos` | Lista todos os produtos |
| `POST` | `/produtos/novo` | Cadastra um produto |
| `GET` | `/produtos/{id}` | Consulta um produto pelo ID |
| `PUT` | `/produtos/{id}` | Atualiza um produto |
| `DELETE` | `/produtos/{id}` | Exclui um produto |

### Verificar a API

```http
GET http://localhost:8080/produtos/healthCheck
```

Resposta `200 OK`:

```text
API no ar!
```

### Cadastrar produto

Envie `nome`, `preco` e `categoria`. O `id` e o estado `ativo` são gerados pela API.

```http
POST http://localhost:8080/produtos/novo
Content-Type: application/json
```

```json
{
  "nome": "Caderno",
  "preco": 19.90,
  "categoria": "Papelaria"
}
```

Resposta `200 OK` (exemplo):

```json
{
  "id": 1,
  "nome": "Caderno",
  "preco": 19.9,
  "categoria": "Papelaria",
  "ativo": true
}
```

### Listar produtos

```http
GET http://localhost:8080/produtos
```

A resposta é uma lista JSON. Se não houver produtos cadastrados, será `[]`.

### Consultar produto

```http
GET http://localhost:8080/produtos/1
```

Se o ID não existir, a API responde com `404 Not Found`.

### Atualizar produto

Envie os campos do produto que deseja atualizar:

```http
PUT http://localhost:8080/produtos/1
Content-Type: application/json
```

```json
{
  "nome": "Caderno universitário",
  "preco": 29.90,
  "categoria": "Papelaria"
}
```

### Excluir produto

```http
DELETE http://localhost:8080/produtos/1
```

Em caso de sucesso, a API retorna uma mensagem de confirmação. Para um ID inexistente, retorna `404 Not Found`.

## Observação

Os produtos são mantidos somente em memória. Os dados cadastrados são perdidos quando a aplicação é encerrada ou reiniciada.
