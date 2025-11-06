# Documentação do Serviço de Usuário

## Visão Geral
O `user_service` é responsável por gerenciar dados relacionados ao usuário, especificamente criando e mantendo entidades `Technician` (Técnico) e `Client` (Cliente). Ele se integra ao `auth_service` via Apache Kafka para lidar com eventos de registro de usuário.

## Fluxo de Registro de Usuário via Kafka

Quando um novo usuário é registrado no `auth_service`, um `UserCreatedEvent` é publicado em um tópico Kafka. O `user_service` consome esses eventos e, com base no `userType` especificado no evento, cria uma entidade `Technician` ou `Client`.

### Componentes Envolvidos:

*   **`auth_service`**: Publica `UserCreatedEvent` no Kafka após um registro de usuário bem-sucedido.
*   **Módulo `common`**: Define a estrutura de dados `UserCreatedEvent`.
*   **`user_service`**:
    *   **`UserEventListener`**: Um componente Spring que escuta mensagens `UserCreatedEvent` do tópico Kafka.
    *   **`TechnicianService`**: Lida com a lógica de negócios para criar e gerenciar entidades `Technician`.
    *   **`ClientService`**: Lida com a lógica de negócios para criar e gerenciar entidades `Client`.
    *   **`TechnicianCreateDTO`**: Objeto de Transferência de Dados usado para criar entidades `Technician`.
    *   **`ClientCreateDTO`**: Objeto de Transferência de Dados usado para criar entidades `Client`.
    *   **`Technician`**: Modelo que representa um usuário técnico.
    *   **`Client`**: Modelo que representa um usuário cliente.

### Detalhes do Fluxo:

1.  **Registro de Usuário no `auth_service`**:
    *   Um usuário inicia o registro no `auth_service`.
    *   Após o registro bem-sucedido, o `UserService` no `auth_service` cria um `UserCreatedEvent`.
    *   Este evento, contendo `userId`, `username`, `email` e `userType` (por exemplo, "TECHNICIAN" ou "CLIENT"), é enviado para um tópico Kafka (configurado via `${app.kafka.topic.user-created}`).

2.  **Consumo de Eventos no `user_service`**:
    *   O `UserEventListener` no `user_service` é configurado com `@KafkaListener` para consumir mensagens do tópico `${app.kafka.topic.user-created}`.
    *   Quando um `UserCreatedEvent` é recebido, o método `handleUserCreatedEvent` é invocado.

3.  **Criação Condicional de Entidades**:
    *   Dentro de `handleUserCreatedEvent`, o `userType` do `UserCreatedEvent` é verificado:
        *   **Se `userType` for "TECHNICIAN"**:
            *   Um `TechnicianCreateDTO` é instanciado.
            *   `fullName` é definido a partir de `event.getUsername()`.
            *   `email` é definido a partir de `event.getEmail()`.
            *   Outros campos (`phoneNumber`, `address`) são definidos como `null` ou valores padrão, pois não fazem parte do `UserCreatedEvent`.
            *   `technicianService.createTechnician(technicianCreateDTO)` é chamado para persistir o novo técnico.
        *   **Se `userType` for "CLIENT"**:
            *   Um `ClientCreateDTO` é instanciado.
            *   `fullName` é definido a partir de `event.getUsername()`.
            *   `email` é definido a partir de `event.getEmail()`.
            *   Outros campos (`phoneNumber`, `address`) são definidos como `null` ou valores padrão.
            *   Um objeto de modelo `Client` é criado, preenchendo seu `authServiceId`, `fullName`, `email`, `phoneNumber` e `address` a partir do evento e do DTO.
            *   `clientService.createClient(client)` é chamado para persistir o novo cliente.
        *   **Se `userType` for desconhecido**: Um aviso é registrado, e nenhuma entidade é criada.

Este mecanismo garante que o `user_service` mantenha uma visão consistente dos usuários (como técnicos ou clientes) com base no registro inicial no `auth_service`, facilitando uma arquitetura desacoplada e orientada a eventos.