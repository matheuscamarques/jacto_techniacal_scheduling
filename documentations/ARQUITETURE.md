# Arquitetura do Sistema de Agendamento Jacto

Este documento descreve a arquitetura de microserviços para o sistema de agendamento de visitas técnicas.

## Visão Geral

A arquitetura é baseada em um conjunto de microserviços independentes que se comunicam entre si. Para gerenciar a complexidade e garantir a robustez do sistema, utilizamos um conjunto de serviços de infraestrutura que dão suporte aos serviços de negócio.

## Componentes de Infraestrutura

Esses serviços formam a espinha dorsal da nossa arquitetura, provendo funcionalidades essenciais para a comunicação, configuração e segurança dos microserviços.

-   **API Gateway (`api-gateway`)**
    -   **Tecnologia:** Spring Cloud Gateway
    -   **Responsabilidade:** É o ponto de entrada único para todas as requisições externas. Atua como um proxy reverso, encaminhando as chamadas para os serviços internos apropriados. Pode ser usado para centralizar tarefas como autenticação, logging, e limitação de taxa (rate limiting).

-   **Service Discovery (`discovery-service`)**
    -   **Tecnologia:** Spring Cloud Eureka
    -   **Responsabilidade:** Mantém um registro de todos os microserviços ativos e seus endereços de rede. Permite que os serviços se encontrem e se comuniquem dinamicamente, sem a necessidade de hardcoding de URLs.

-   **Config Server (`config-server`)**
    -   **Tecnologia:** Spring Cloud Config
    -   **Responsabilidade:** Centraliza a gestão das configurações de todos os microserviços. Permite que as configurações sejam atualizadas em um único local e propagadas para os serviços sem a necessidade de um novo deploy.

-   **Plataforma de Streaming de Eventos**
    -   **Tecnologia:** Apache Kafka
    -   **Responsabilidade:** Serve como a espinha dorsal para a comunicação assíncrona e orientada a eventos entre os microserviços. Desacopla os serviços, permitindo que eles publiquem e consumam eventos (ex: `user.created`, `visit.completed`) de forma resiliente e escalável.

## Serviços de Negócio

Estes serviços implementam as regras de negócio e as funcionalidades principais da aplicação.

-   **Serviço de Autenticação (`auth-service`)**
    -   **Responsabilidade:** Gerencia a autenticação (login) e autorização (permissões) dos usuários, utilizando JWT para proteger os endpoints.

-   **Serviço de Agendamento (`scheduling-service`)**
    -   **Responsabilidade:** É o coração do sistema. Gerencia o CRUD (Criar, Ler, Atualizar, Deletar) dos agendamentos de visitas técnicas, aplicando as regras de negócio como validação de datas e priorização.

-   **Serviço de Usuários (`user-service`)**
    -   **Responsabilidade:** Gerencia os dados de perfil e informações adicionais dos usuários (técnicos, clientes), como nome completo, contato e endereço. Também é responsável por gerenciar as métricas de desempenho dos técnicos. Este serviço lida com os dados do usuário que não estão diretamente ligados à autenticação.

-   **Serviço de Notificação (`notification-service`)**
    -   **Responsabilidade:** Consome eventos da plataforma Kafka (ex: `appointment.reminder`) para enviar notificações assíncronas aos usuários por diferentes canais (e-mail, push, etc.).

-   **Serviço de Geocodificação (`geocoding-service`)**
    -   **Responsabilidade:** Abstrai a comunicação com APIs externas de geocodificação reversa para obter informações de endereço a partir de coordenadas geográficas.

-   **Serviço de Relatórios (`report-service`)**
    -   **Responsabilidade:** Gerencia as avaliações das visitas feitas pelos clientes, o registro de equipamentos e peças utilizadas, e a geração de relatórios e métricas.
