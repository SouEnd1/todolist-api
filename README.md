# Todolist API

API REST simples para gerenciamento de tarefas (to-do list), desenvolvida como projeto de estudo e portfólio durante a graduação em Engenharia de Software.

## Funcionalidades

- Criar uma nova tarefa
- Listar todas as tarefas
- Atualizar uma tarefa existente
- Remover uma tarefa

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Banco de dados H2 (em memória)
- Maven

## Como rodar o projeto

Pré-requisitos: Java 21 instalado.

```bash
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

## Endpoints

| Método | Endpoint        | Descrição                      |
|--------|-----------------|---------------------------------|
| GET    | `/tarefas`      | Lista todas as tarefas          |
| POST   | `/tarefas`      | Cria uma nova tarefa            |
| PUT    | `/tarefas/{id}` | Atualiza uma tarefa existente   |
| DELETE | `/tarefas/{id}` | Remove uma tarefa               |

## Exemplo de requisição (criar tarefa)

**POST** `/tarefas`

```json
{
  "titulo": "Estudar Spring Boot",
  "descricao": "Terminar o projeto de portfólio",
  "concluida": false,
  "dataCriacao": "2026-12-15T22:00:00"
}
```

## Próximos passos

- Tratamento de erros (ex.: retornar 404 quando a tarefa não existe)
- Validação de dados de entrada
- Filtro de tarefas por status (concluída/pendente)

## Autor

Antonio Pedroso de Oliveira Neto
[GitHub](https://github.com/SouEnd1)
