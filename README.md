## Conceitos resumidos
#### O que é CQRS?
 **CQRS = Command Query Responsibility Segregation**. É um padrão arquitetural que separa operações de escrita (Commands) das operações de leitura (Queries).
Ou seja, o que modifica dados fica separado do que só consulta dados.Aqui é uma implementação via projeto, mas essa padrão pode também ser usado em contexto onde existem bancos de dados separados para cada tipo de operação.

##### Commands (Comandos)
- Representam intenções de mudança: criar, atualizar, deletar
- São imutáveis
- Possuem validações
- Retornam apenas ID ou void (nunca o objeto completo)

```public record CreateTaskCommand(String title, String description) {}```

##### Command Handlers
- Processam Commands
- Aplicam regras de negócio
- Persistem mudanças
- Um handler por operação

##### Queries (Consultas)
- Representam intenções de leitura: buscar, listar
- São imutáveis
- Não modificam nada (sem efeitos colaterais)

```public record GetTaskByIdQuery(UUID id) {}```

##### Query Handlers
- Processam Queries
- Buscam dados
- Transformam em Read Models
- Operação read-only

##### Read Models
- DTOs otimizados para leitura
- Podem ter campos calculados
- Diferentes das entidades do domínio

#### Estrutura do Projeto

```
src/main/java/com/example/cqrs/
├── domain/              # Entidades
├── command/             # Commands e Handlers (escrita)
├── query/               # Queries, Handlers e Read Models (leitura)
├── infrastructure/      # Repositories
└── api/                 # Controllers separados
```

#### Diagramas de Sequência

##### Criar Task (Command - Escrita)

```mermaid
sequenceDiagram
    actor Client
    participant Controller as TaskQueryController
    participant Handler as GetAllTasksQueryHandler
    participant Repository as TaskRepository
    participant Database as H2 Database
    participant ReadModel as TaskReadModel

    Client->>Controller: GET /api/tasks?completed=false
    
    Controller->>Handler: handle(GetAllTasksQuery)
    
    Note over Handler: @Transactional<br/>(readOnly=true)
    
    Handler->>Repository: findPendingTasks()
    
    Note over Repository: SELECT * FROM tasks<br/>WHERE completed=false<br/>ORDER BY createdAt
    
    Repository->>Database: Query
    Database-->>Repository: List<Task>
    Repository-->>Handler: Entidades
    
    Note over Handler: Converte para<br/>Read Models
    
    loop Para cada Task
        Handler->>ReadModel: fromEntity(task)
        Note over ReadModel: Calcula status:<br/>PENDENTE/ATRASADA
        ReadModel-->>Handler: TaskReadModel
    end
    
    Handler-->>Controller: List<TaskReadModel>
    Controller-->>Client: 200 OK<br/>[{dados otimizados}]
    
    Note over Client: Dados prontos<br/>para exibição.<br/>Nada foi alterado.
```

##### Listar Tasks (Query)

```mermaid
sequenceDiagram
    actor Client
    participant API as Controller
    participant Handler as QueryHandler
    participant DB as Database

    Client->>API: GET /api/tasks?completed=false
    API->>Handler: handle(GetAllTasksQuery)
    Handler->>DB: findPendingTasks()
    DB-->>Handler: List<Task>
    Note over Handler: Converte para Read Models<br/>(calcula status, etc)
    Handler-->>API: List<TaskReadModel>
    API-->>Client: 200 OK [{id, title, status...}]
```