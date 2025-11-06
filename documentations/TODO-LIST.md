# TODO List - Sistema de Agendamento Jacto

Esta lista de tarefas resume o progresso do desenvolvimento com base nos documentos de arquitetura e especificação.

## Feito :white_check_mark:

*   **Arquitetura Base de Microserviços:**
    *   Criação da estrutura inicial para os principais serviços:
        *   `api-gateway` (Ponto de entrada e roteamento)
        *   `discovery-service` (Registro e descoberta de serviços)
        *   `config-server` (Gerenciamento centralizado de configurações)
        *   `auth-service` (Autenticação e autorização com JWT)
        *   `user-service` (Gerenciamento de usuários e papéis)
        *   `geocoding-service` (Estrutura para o serviço de geocodificação)
        *   `scheduling-service` (Estrutura para o serviço de agendamento)
        *   `report-service` (Estrutura para o serviço de relatórios)
*   **Gerenciamento de Usuários:**
    *   Definição de papéis (admin, técnico, cliente) no `user-service`.
    *   Endpoints básicos para CRUD de usuários.
*   **Documentação Inicial:**
    *   `ARQUITETURE.md`: Documento com a visão geral da arquitetura.
    *   `AGENTS.md`: Documentação parcial dos serviços de infraestrutura, autenticação e usuários.
    *   `ESPECIFICATION.md`: Documento com os requisitos funcionais e não funcionais do projeto.

## A Fazer :x:

*   **Desenvolvimento dos Serviços de Negócio:**
    *   **`scheduling-service`**:
        *   [ ] Implementar o CRUD completo para agendamentos.
        *   [ ] Adicionar lógica de negócio para não permitir agendamentos em datas passadas.
        *   [ ] Incluir campos no modelo de dados para equipamentos e peças.
        *   [ ] Implementar um sistema de priorização de agendamentos.
    *   **`report-service`**:
        *   [ ] Implementar o sistema de avaliação de visitas pelos clientes.
        *   [ ] Gerenciar o registro de equipamentos e peças utilizadas nos atendimentos.
        *   [ ] Criar endpoints para gerar relatórios e métricas.
    *   **`user-service`**:
        *   [ ] Implementar o cálculo e a exposição das métricas de desempenho dos técnicos (ex: tempo médio de visita, avaliações).
    *   **`notification-service`**:
        *   [x] **Criar o microserviço do zero.**
        *   [x] Integrar com Apache Kafka para consumir eventos (ex: `appointment.reminder`).
        *   [x] Implementar a lógica para envio de notificações (e-mail, push, etc.).
*   **Documentação:**
    *   **`AGENTS.md`**:
        *   [x] Completar a documentação com responsabilidades e endpoints para:
            *   `scheduling-service`
            *   `geocoding-service`
            *   `report-service`
            *   `notification-service` (quando for criado).
    *   **Swagger**:
        *   [ ] Implementar a documentação da API com Swagger em todos os microserviços.
        *   [ ] Configurar a agregação da documentação no `api-gateway`.
*   **Infraestrutura e Roteamento:**
    *   **API Gateway**:
        *   [ ] Adicionar rotas para os novos serviços (`/scheduling/**`, `/reports/**`, etc.).
    *   **Comunicação Assíncrona**:
        *   [ ] Configurar a integração do Apache Kafka com os serviços que produzirão e consumirão eventos.
*   **Testes:**
    *   [ ] Implementar testes unitários e de integração para todos os serviços, cobrindo as regras de negócio especificadas.
