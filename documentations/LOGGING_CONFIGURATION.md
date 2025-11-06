# Configuração de Logs

Este documento descreve a configuração de logs no projeto, com foco na integração com Grafana e no uso de `traceID` para rastreamento distribuído.

## Objetivo

O objetivo principal da configuração de logs é fornecer visibilidade sobre o comportamento das aplicações, permitindo a identificação e resolução rápida de problemas. A integração com Grafana e o uso de `traceID` são cruciais para:

- **Monitoramento Centralizado**: Visualizar logs de todos os microserviços em um único painel no Grafana.
- **Rastreamento Distribuído**: Correlacionar eventos e logs através de múltiplos microserviços usando um identificador único (`traceID`).
- **Análise de Desempenho**: Entender o fluxo de requisições e identificar gargalos ou falhas em todo o sistema.

## Integração com Grafana (via Loki e Promtail)

Conforme a arquitetura do projeto, o Loki é utilizado como agregador de logs, e o Grafana é a ferramenta de visualização. Para que os logs apareçam no Grafana, os microserviços devem estar configurados para enviar seus logs para o Loki, e o Promtail é o agente responsável por coletar e enviar esses logs.

### Configuração do Loki (`loki-config.yml`)

O Loki está configurado para:
- Escutar requisições HTTP na porta `3100` e gRPC na porta `9095`.
- Armazenar chunks de logs em `/loki/chunks` e regras em `/loki/rules`.
- Manter os logs por um período de `744h` (31 dias), conforme `limits_config.retention_period`.
- A autenticação está desabilitada (`auth_enabled: false`).

### Configuração do Promtail (`promtail-config.yml`)

O Promtail é o agente de logs que coleta os logs dos serviços e os envia para o Loki.

#### Pontos de Verificação:

1.  **Endpoint do Loki**: O Promtail está configurado para enviar logs para `http://loki:3100/loki/api/v1/push`, garantindo que os logs cheguem ao Loki.
2.  **Coleta de Logs por Serviço**: O Promtail monitora os logs dos seguintes serviços, coletando-os de diretórios específicos:
    -   `api-gateway`: `/var/log/jacto_solutions/api_gateway/logs/*.log`
    -   `auth-service`: `/var/log/jacto_solutions/auth_service/logs/*.log`
    -   `user-service`: `/var/log/jacto_solutions/user_service/logs/*.log`
    -   `config-server`: `/var/log/jacto_solutions/config_server/logs/*.log`
    -   `discovery-service`: `/var/log/jacto_solutions/discovery_service/logs/*.log`
    -   `geocoding-service`: `/var/log/jacto_solutions/geocoding_service/logs/*.log`
    -   `report-service`: `/var/log/jacto_solutions/report_service/logs/*.log`
    -   `scheduling-service`: `/var/log/jacto_solutions/scheduling_service/logs/*.log`
3.  **Labels no Loki**: Para cada serviço, o Promtail adiciona um label `job` com o nome do serviço (e.g., `job: api-gateway`), o que facilita a filtragem e consulta no Grafana.
4.  **Parsing de Timestamp**: O Promtail utiliza `pipeline_stages` com expressões regulares para extrair o timestamp de cada linha de log, garantindo que os logs sejam corretamente ordenados e exibidos no Grafana. O formato esperado para o timestamp é `YYYY-MM-DDTHH:MM:SS.mmm-ZZ:ZZ`.

### Formato dos Logs

Os logs devem estar em um formato que o Loki possa indexar e o Grafana possa exibir de forma útil (e.g., JSON ou texto com timestamp padronizado). Certifique-se de que os campos importantes (como `level`, `message`, `service_name`, `trace_id`) estejam presentes e formatados corretamente para serem facilmente parseados pelo Promtail, se necessário, ou para serem diretamente consumidos pelo Loki.

## Uso de `traceID` para Rastreamento Distribuído

O `traceID` é um identificador único que é propagado através de todas as chamadas de serviço em uma única requisição. Isso permite que você rastreie o caminho completo de uma requisição através de múltiplos microserviços, mesmo que ela passe por diferentes agentes e sistemas.

### Pontos de Verificação:

1.  **Geração do `traceID`**: O `traceID` deve ser gerado no ponto de entrada da requisição (e.g., API Gateway) ou no primeiro microserviço que a processa.
2.  **Propagação do `traceID`**: O `traceID` deve ser propagado para todos os serviços downstream. Isso geralmente é feito através de cabeçalhos HTTP (e.g., `X-B3-TraceId` para OpenTracing/Zipkin, ou um cabeçalho customizado).
3.  **Inclusão nos Logs**: Cada microserviço deve incluir o `traceID` em seus logs. Isso é fundamental para que, ao visualizar os logs no Grafana, seja possível filtrar todos os logs relacionados a uma única requisição usando o `traceID`.
4.  **Configuração da Biblioteca de Tracing**: Se estiver usando uma biblioteca de tracing distribuído (e.g., Spring Cloud Sleuth para Spring Boot), verifique se ela está configurada corretamente para gerar e propagar o `traceID` e injetá-lo no contexto de logging (e.g., MDC para Logback/Log4j).

## Localização das Configurações de Log

As configurações de log geralmente podem ser encontradas nos seguintes locais:

-   **`config_server`**: O agente de configuração centralizado (`config_server`) pode conter propriedades de log comuns para todos os microserviços.
-   **Arquivos `application.yml` ou `application.properties`**: Em cada microserviço, esses arquivos contêm configurações específicas de log, como nível de log, formato e appenders.
-   **Arquivos `logback-spring.xml` ou `log4j2.xml`**: Para configurações mais avançadas de logging (e.g., appenders para Loki, padrões de layout), esses arquivos são utilizados.
-   **`monitoring/loki-config.yml`**: Contém a configuração do servidor Loki.
-   **`monitoring/promtail-config.yml`**: Contém a configuração do agente Promtail para coleta e envio de logs.

## Monitoramento de Métricas (Prometheus)

Embora o foco principal seja logs, é importante notar que o projeto também utiliza Prometheus para coleta de métricas. O `prometheus.yml` indica que o Prometheus:
-   Scrapeia métricas a cada 15 segundos.
-   Descobre microserviços através do Eureka (`http://host.docker.internal:8761/eureka`).
-   Coleta métricas dos endpoints `/actuator/prometheus` dos microserviços.
-   Monitora estaticamente o `api-gateway` (porta 8080), `discovery-service` (porta 8761) e `config-server` (porta 8888) rodando localmente.