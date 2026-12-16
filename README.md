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

| Método | Endpoint        | Descrição                                   |
|--------|-----------------|---------------------------------------------|
| GET    | `/tarefas?concluida=true` | Filtra as tarefas prontas         |
| GET    | `/tarefas?concluida=false`| Filtra as tarefas pendentes       |
| GET    | `/tarefas`                | Lista todas as tarefas            |
| POST   | `/tarefas`                | Cria uma nova tarefa              |
| PUT    | `/tarefas/{id}`           | Atualiza uma tarefa existente     |
| DELETE | `/tarefas/{id}`           | Remove uma tarefa                 |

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
**Observação:** o campo `titulo` é obrigatório. Tentar criar ou atualizar uma tarefa sem título retorna erro 400.
Tentar atualizar ou remover uma tarefa com um `id` inexistente retorna erro 404.

## Autor

Antonio Pedroso de Oliveira Neto
[GitHub](https://github.com/SouEnd1)
