Desafio Back-end

Desenvolver um projeto de back end (API) em Java, que contenha os requisitos
abaixo:
Contexto:
Desenvolver um sistema de agendamento de visitas técnicas de manutenção onde um
técnico da Jacto poderá agendar uma visita técnica em uma determinada fazenda para
realizar um serviço.
Regras:
 Criar em estrutura de microserviços usando Spring Boot.
 O sistema precisa ter autenticação e autorização robusta (por exemplo, usando
Spring Security com JWT).
 O técnico tem que realizar um login e realizar um CRUD de agendamento.
 Implementar um serviço de geocodificação reversa para obter informações
detalhadas do local a partir das coordenadas geográficas.
 Fazer documentação da API (por exemplo, usando Swagger).
 Utilizar tecnologias Java 11+, Spring Boot, Spring Data JPA, Banco de dados
PostgreSQL.
 Implementar testes unitários e de integração (JUnit, Mockito, TestContainers).
 Subir código em um repositório GIT com histórico de commits bem
documentados.
 Implementar um sistema de gerenciamento de usuários e permissões.
Regras de agendamento:
 O técnico poderá criar, excluir, editar e visualizar agendamentos.
 Implementar um sistema de notificações assíncronas para lembrar os técnicos
de agendamentos próximos (por exemplo, usando Apache Kafka ou
RabbitMQ).
 O técnico não poderá cadastrar uma visita anterior a data atual.
 Implementar um sistema de avaliação da visita pelo cliente.
 No agendamento, incluir campos para registrar equipamentos necessários e
possíveis peças de reposição.
 Implementar um sistema de priorização de agendamentos baseado em critérios
como urgência e tipo de serviço.
 Na listagem, incluir métricas de desempenho do técnico (tempo médio de
visita, avaliações dos clientes, etc.).

Tecnologias:
 Java 11+
 Spring Boot
 Spring Data JPA
 Spring Security
 PostgreSQL
 Docker para containerização
O que será avaliado:
 Arquitetura de microserviços robusta e escalável.
 Implementação de padrões de design e melhores práticas (SOLID, DRY, etc.).
 Segurança da aplicação, incluindo proteção contra ataques comuns.
 Performance e otimização de consultas ao banco de dados.
 Tratamento de erros e logging abrangente.
 Uso adequado de coleções e estruturas de dados Java.