# 📋 Task Service API

API REST desenvolvida em Java com Spring Boot para gerenciamento de tarefas, permitindo criar, listar, filtrar por status, atualizar e remover registros.

## 🚀 Tecnologias Utilizadas
* **Java 25+** & **Spring Boot**
* **Spring Data JPA** (Persistência e Query Methods)
* **Spring Validation** (Validação de dados com DTOs e Records)
* **Spring Security** (Autenticação básica)
* **Lombok** (Redução de boilerplate)
* **Maven** (Gerenciador de dependências)

## ⚙️ Como Executar o Projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/Martins0712/tasks-Sping.git
   ```
2. Acesse a pasta do projeto e execute:
   ```bash
   ./mvnw spring-boot:run
   ```
3. A API estará disponível em `http://localhost:8080`.
   *(Nota: Verifique o console na inicialização para obter a senha gerada pelo Spring Security com o usuário `user`).*

## 📌 Endpoints da API

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/tasks` | Lista todas as tarefas cadastradas |
| `GET` | `/tasks?completed=true` | Filtra tarefas concluídas (`true`) ou pendentes (`false`) |
| `GET` | `/tasks/{id}` | Busca uma tarefa específica pelo ID |
| `POST` | `/tasks` | Cria uma nova tarefa |
| `PUT` | `/tasks/{id}` | Atualiza os dados de uma tarefa existente |
| `DELETE` | `/tasks/{id}` | Remove uma tarefa pelo ID |

### Exemplo de JSON para Criação (`POST /tasks`)
```json
{
  "title": "Estudar Spring Boot",
  "subject": "Criar DTOs, Service e Controller"
}
```











