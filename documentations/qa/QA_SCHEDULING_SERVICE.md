# Documentação de QA para o Serviço de Agendamento (`scheduling_service`)

## Visão Geral

O Serviço de Agendamento (`scheduling_service`) é responsável por gerenciar a criação, leitura, atualização e exclusão de agendamentos. Ele permite que os usuários agendem visitas, associando-as a equipamentos e peças de reposição.

## Responsabilidades

- Criar novos agendamentos.
- Listar todos os agendamentos existentes.
- Obter detalhes de um agendamento específico por ID.
- Atualizar agendamentos existentes.
- Excluir agendamentos.

## Endpoints da API e Casos de Teste de QA

### 1. `POST /schedules`

**Descrição:** Cria um novo agendamento.

**Casos de Teste:**

*   **CT001 - Criação de Agendamento Bem-Sucedida:**
    *   **Cenário:** Um usuário autorizado envia um DTO de agendamento válido com `scheduleDate` no futuro, `equipment` e `spareParts`.
    *   **Resultado Esperado:** O agendamento é criado com sucesso, um status 200 OK (ou 201 Created, se implementado) é retornado com o `ScheduleDTO` do agendamento criado.
*   **CT002 - Criação de Agendamento com Data no Passado:**
    *   **Cenário:** Um usuário tenta criar um agendamento com `scheduleDate` no passado.
    *   **Resultado Esperado:** A criação falha, um status 400 Bad Request é retornado e uma mensagem de erro indicando que a data não pode ser no passado é exibida.
*   **CT003 - Criação de Agendamento com Campos Obrigatórios Ausentes:**
    *   **Cenário:** Um usuário tenta criar um agendamento sem fornecer `scheduleDate`, `equipment` ou `spareParts`.
    *   **Resultado Esperado:** A criação falha, um status 400 Bad Request é retornado e uma mensagem de erro indicando os campos ausentes é exibida.
*   **CT004 - Criação de Agendamento com Dados Inválidos:**
    *   **Cenário:** Um usuário tenta criar um agendamento com tipos de dados incorretos para `equipment` ou `spareParts`.
    *   **Resultado Esperado:** A criação falha, um status 400 Bad Request é retornado e uma mensagem de erro apropriada é exibida.

### 2. `GET /schedules`

**Descrição:** Retorna uma lista de todos os agendamentos.

**Casos de Teste:**

*   **CT005 - Listagem de Agendamentos Bem-Sucedida (Com Agendamentos):**
    *   **Cenário:** Um usuário autorizado solicita a lista de agendamentos e existem agendamentos cadastrados.
    *   **Resultado Esperado:** Um status 200 OK é retornado com uma lista (possivelmente vazia) de `ScheduleDTO`s.
*   **CT006 - Listagem de Agendamentos Bem-Sucedida (Sem Agendamentos):**
    *   **Cenário:** Um usuário autorizado solicita a lista de agendamentos e não existem agendamentos cadastrados.
    *   **Resultado Esperado:** Um status 200 OK é retornado com uma lista vazia.

### 3. `GET /schedules/{id}`

**Descrição:** Retorna um agendamento específico pelo seu ID.

**Casos de Teste:**

*   **CT007 - Obtenção de Agendamento por ID Bem-Sucedida:**
    *   **Cenário:** Um usuário autorizado solicita um agendamento com um ID existente.
    *   **Resultado Esperado:** Um status 200 OK é retornado com o `ScheduleDTO` correspondente ao ID.
*   **CT008 - Obtenção de Agendamento por ID Inexistente:**
    *   **Cenário:** Um usuário autorizado solicita um agendamento com um ID que não existe.
    *   **Resultado Esperado:** Um status 404 Not Found é retornado.
*   **CT009 - Obtenção de Agendamento com ID Inválido:**
    *   **Cenário:** Um usuário tenta obter um agendamento com um ID em formato inválido (ex: não numérico).
    *   **Resultado Esperado:** Um status 400 Bad Request é retornado.

### 4. `PUT /schedules/{id}`

**Descrição:** Atualiza um agendamento existente pelo seu ID.

**Casos de Teste:**

*   **CT010 - Atualização de Agendamento Bem-Sucedida:**
    *   **Cenário:** Um usuário autorizado envia um DTO de agendamento válido para um ID existente, com dados atualizados.
    *   **Resultado Esperado:** O agendamento é atualizado com sucesso, um status 200 OK é retornado com o `ScheduleDTO` atualizado.
*   **CT011 - Atualização de Agendamento Inexistente:**
    *   **Cenário:** Um usuário autorizado tenta atualizar um agendamento com um ID que não existe.
    *   **Resultado Esperado:** Um status 404 Not Found é retornado.
*   **CT012 - Atualização de Agendamento com Data no Passado:**
    *   **Cenário:** Um usuário tenta atualizar um agendamento com `scheduleDate` no passado.
    *   **Resultado Esperado:** A atualização falha, um status 400 Bad Request é retornado e uma mensagem de erro apropriada é exibida.
*   **CT013 - Atualização de Agendamento com Campos Inválidos:**
    *   **Cenário:** Um usuário tenta atualizar um agendamento com tipos de dados incorretos para `equipment` ou `spareParts`.
    *   **Resultado Esperado:** A atualização falha, um status 400 Bad Request é retornado e uma mensagem de erro apropriada é exibida.

### 5. `DELETE /schedules/{id}`

**Descrição:** Exclui um agendamento existente pelo seu ID.

**Casos de Teste:**

*   **CT014 - Exclusão de Agendamento Bem-Sucedida:**
    *   **Cenário:** Um usuário autorizado tenta excluir um agendamento com um ID existente.
    *   **Resultado Esperado:** O agendamento é excluído com sucesso, um status 204 No Content é retornado.
*   **CT015 - Exclusão de Agendamento Inexistente:**
    *   **Cenário:** Um usuário autorizado tenta excluir um agendamento com um ID que não existe.
    *   **Resultado Esperado:** Um status 404 Not Found é retornado.
*   **CT016 - Exclusão de Agendamento com ID Inválido:**
    *   **Cenário:** Um usuário tenta excluir um agendamento com um ID em formato inválido.
    *   **Resultado Esperado:** Um status 400 Bad Request é retornado.

## Considerações Adicionais para QA

*   **Autorização:**
    *   Verificar se apenas usuários autorizados podem realizar operações de CRUD em agendamentos. (Assumindo que a autorização é tratada pelo `auth_service` e `api_gateway`).
*   **Validação de Entrada:**
    *   Testar todos os campos de entrada para diferentes tipos de dados, limites de tamanho, caracteres especiais e valores nulos.
    *   Garantir que o serviço responda com erros claros e informativos para entradas inválidas.
*   **Integridade dos Dados:**
    *   Verificar se as operações CRUD mantêm a consistência e integridade dos dados de agendamento.
    *   Testar cenários de concorrência para garantir que os dados não sejam corrompidos.
*   **Tratamento de Erros:**
    *   Verificar se todas as respostas de erro são consistentes e informativas.
    *   Testar o comportamento do serviço sob carga e com entradas inesperadas.
*   **Integração:**
    *   Considerar a integração com outros serviços (ex: `user_service` para informações do usuário que faz o agendamento, ou `equipment_service` se houver um).
*   **Logging e Monitoramento:**
    *   Confirmar que os logs são gerados corretamente para eventos de criação, atualização e exclusão de agendamentos.
    *   Verificar se as métricas de uso do serviço estão sendo coletadas pelo Prometheus.
