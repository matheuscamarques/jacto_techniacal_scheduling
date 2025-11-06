# Documentação de QA para o Serviço de Usuário (`user_service`)

## Visão Geral

O Agente de Usuário (`user_service`) é responsável por gerenciar os dados do usuário, incluindo operações CRUD e gerenciamento de diferentes perfis de usuário (admin, técnico, cliente).

## Responsabilidades

- Criar, ler, atualizar e excluir (CRUD) usuários.
- Gerenciar diferentes perfis de usuário (admin, técnico, cliente).
- Fornecer endpoints para operações específicas de perfil.

## Endpoints da API e Casos de Teste de QA

### 1. Endpoints de Administrador (`/admins`)

#### `POST /admins`

**Descrição:** Cria um novo administrador.

**Casos de Teste:**

*   **CT001 - Criação de Admin Bem-Sucedida:**
    *   **Cenário:** Um usuário autorizado (ex: outro admin) tenta criar um novo admin com dados válidos.
    *   **Resultado Esperado:** O admin é criado com sucesso, status 201 Created.
*   **CT002 - Criação de Admin com Dados Inválidos:**
    *   **Cenário:** Tentativa de criar um admin com dados incompletos ou inválidos.
    *   **Resultado Esperado:** Falha na criação, status 400 Bad Request, mensagem de erro apropriada.
*   **CT003 - Criação de Admin sem Autorização:**
    *   **Cenário:** Um usuário não autorizado tenta criar um admin.
    *   **Resultado Esperado:** Falha na criação, status 403 Forbidden ou 401 Unauthorized.

#### `GET /admins`

**Descrição:** Lista todos os administradores.

**Casos de Teste:**

*   **CT004 - Listagem de Admins Bem-Sucedida:**
    *   **Cenário:** Um usuário autorizado tenta listar todos os admins.
    *   **Resultado Esperado:** Retorna uma lista de admins, status 200 OK.
*   **CT005 - Listagem de Admins sem Autorização:**
    *   **Cenário:** Um usuário não autorizado tenta listar admins.
    *   **Resultado Esperado:** Falha na listagem, status 403 Forbidden ou 401 Unauthorized.

#### `GET /admins/{id}`

**Descrição:** Obtém um administrador por ID.

**Casos de Teste:**

*   **CT006 - Obtenção de Admin por ID Bem-Sucedida:**
    *   **Cenário:** Um usuário autorizado tenta obter um admin existente por ID.
    *   **Resultado Esperado:** Retorna os detalhes do admin, status 200 OK.
*   **CT007 - Obtenção de Admin Inexistente:**
    *   **Cenário:** Um usuário autorizado tenta obter um admin com um ID que não existe.
    *   **Resultado Esperado:** Retorna status 404 Not Found.
*   **CT008 - Obtenção de Admin sem Autorização:**
    *   **Cenário:** Um usuário não autorizado tenta obter um admin por ID.
    *   **Resultado Esperado:** Falha na obtenção, status 403 Forbidden ou 401 Unauthorized.

#### `POST /admins/technicians`

**Descrição:** Cria um novo técnico (apenas por admin).

**Casos de Teste:**

*   **CT009 - Criação de Técnico por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta criar um novo técnico com dados válidos.
    *   **Resultado Esperado:** O técnico é criado com sucesso, status 201 Created.
*   **CT010 - Criação de Técnico por Não Admin:**
    *   **Cenário:** Um usuário não admin tenta criar um técnico.
    *   **Resultado Esperado:** Falha na criação, status 403 Forbidden ou 401 Unauthorized.

#### `POST /admins/clients`

**Descrição:** Cria um novo cliente (apenas por admin).

**Casos de Teste:**

*   **CT011 - Criação de Cliente por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta criar um novo cliente com dados válidos.
    *   **Resultado Esperado:** O cliente é criado com sucesso, status 201 Created.
*   **CT012 - Criação de Cliente por Não Admin:**
    *   **Cenário:** Um usuário não admin tenta criar um cliente.
    *   **Resultado Esperado:** Falha na criação, status 403 Forbidden ou 401 Unauthorized.

### 2. Endpoints de Cliente (`/users/clients`)

#### `GET /users/clients`

**Descrição:** Lista todos os clientes.

**Casos de Teste:**

*   **CT013 - Listagem de Clientes por Admin/Técnico Bem-Sucedida:**
    *   **Cenário:** Um admin ou técnico autorizado tenta listar todos os clientes.
    *   **Resultado Esperado:** Retorna uma lista de clientes, status 200 OK.
*   **CT014 - Listagem de Clientes sem Autorização:**
    *   **Cenário:** Um usuário não autorizado (ex: cliente comum) tenta listar todos os clientes.
    *   **Resultado Esperado:** Falha na listagem, status 403 Forbidden ou 401 Unauthorized.

#### `GET /users/clients/{id}`

**Descrição:** Obtém um cliente por ID.

**Casos de Teste:**

*   **CT015 - Obtenção de Cliente por ID por Admin/Técnico Bem-Sucedida:**
    *   **Cenário:** Um admin ou técnico autorizado tenta obter um cliente existente por ID.
    *   **Resultado Esperado:** Retorna os detalhes do cliente, status 200 OK.
*   **CT016 - Obtenção de Cliente Inexistente:**
    *   **Cenário:** Um admin ou técnico autorizado tenta obter um cliente com um ID que não existe.
    *   **Resultado Esperado:** Retorna status 404 Not Found.
*   **CT017 - Obtenção de Cliente por ID sem Autorização:**
    *   **Cenário:** Um usuário não autorizado tenta obter um cliente por ID.
    *   **Resultado Esperado:** Falha na obtenção, status 403 Forbidden ou 401 Unauthorized.

#### `POST /users/clients`

**Descrição:** Cria um novo cliente (acessível a admins e técnicos).

**Casos de Teste:**

*   **CT018 - Criação de Cliente por Admin/Técnico Bem-Sucedida:**
    *   **Cenário:** Um admin ou técnico autorizado tenta criar um novo cliente com dados válidos.
    *   **Resultado Esperado:** O cliente é criado com sucesso, status 201 Created.
*   **CT019 - Criação de Cliente por Usuário Comum:**
    *   **Cenário:** Um usuário comum tenta criar um cliente.
    *   **Resultado Esperado:** Falha na criação, status 403 Forbidden ou 401 Unauthorized.

#### `PUT /users/clients/{id}`

**Descrição:** Atualiza um cliente (acessível a admins).

**Casos de Teste:**

*   **CT020 - Atualização de Cliente por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta atualizar um cliente existente com dados válidos.
    *   **Resultado Esperado:** O cliente é atualizado com sucesso, status 200 OK.
*   **CT021 - Atualização de Cliente Inexistente:**
    *   **Cenário:** Um admin autorizado tenta atualizar um cliente com um ID que não existe.
    *   **Resultado Esperado:** Retorna status 404 Not Found.
*   **CT022 - Atualização de Cliente por Não Admin:**
    *   **Cenário:** Um técnico ou usuário comum tenta atualizar um cliente.
    *   **Resultado Esperado:** Falha na atualização, status 403 Forbidden ou 401 Unauthorized.

#### `DELETE /users/clients/{id}`

**Descrição:** Exclui um cliente (acessível a admins).

**Casos de Teste:**

*   **CT023 - Exclusão de Cliente por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta excluir um cliente existente.
    *   **Resultado Esperado:** O cliente é excluído com sucesso, status 204 No Content.
*   **CT024 - Exclusão de Cliente Inexistente:**
    *   **Cenário:** Um admin autorizado tenta excluir um cliente com um ID que não existe.
    *   **Resultado Esperado:** Retorna status 404 Not Found.
*   **CT025 - Exclusão de Cliente por Não Admin:**
    *   **Cenário:** Um técnico ou usuário comum tenta excluir um cliente.
    *   **Resultado Esperado:** Falha na exclusão, status 403 Forbidden ou 401 Unauthorized.

### 3. Endpoints de Técnico (`/technicians`)

#### `GET /technicians`

**Descrição:** Lista todos os técnicos.

**Casos de Teste:**

*   **CT026 - Listagem de Técnicos por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta listar todos os técnicos.
    *   **Resultado Esperado:** Retorna uma lista de técnicos, status 200 OK.
*   **CT027 - Listagem de Técnicos sem Autorização:**
    *   **Cenário:** Um usuário não autorizado (ex: cliente comum, técnico) tenta listar todos os técnicos.
    *   **Resultado Esperado:** Falha na listagem, status 403 Forbidden ou 401 Unauthorized.

#### `GET /technicians/{id}`

**Descrição:** Obtém um técnico por ID.

**Casos de Teste:**

*   **CT028 - Obtenção de Técnico por ID por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta obter um técnico existente por ID.
    *   **Resultado Esperado:** Retorna os detalhes do técnico, status 200 OK.
*   **CT029 - Obtenção de Técnico Inexistente:**
    *   **Cenário:** Um admin autorizado tenta obter um técnico com um ID que não existe.
    *   **Resultado Esperado:** Retorna status 404 Not Found.
*   **CT030 - Obtenção de Técnico por ID sem Autorização:**
    *   **Cenário:** Um usuário não autorizado tenta obter um técnico por ID.
    *   **Resultado Esperado:** Falha na obtenção, status 403 Forbidden ou 401 Unauthorized.

#### `POST /technicians`

**Descrição:** Cria um novo técnico (acessível a admins).

**Casos de Teste:**

*   **CT031 - Criação de Técnico por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta criar um novo técnico com dados válidos.
    *   **Resultado Esperado:** O técnico é criado com sucesso, status 201 Created.
*   **CT032 - Criação de Técnico por Não Admin:**
    *   **Cenário:** Um técnico ou usuário comum tenta criar um técnico.
    *   **Resultado Esperado:** Falha na criação, status 403 Forbidden ou 401 Unauthorized.

#### `PUT /technicians/{id}`

**Descrição:** Atualiza um técnico (acessível a admins).

**Casos de Teste:**

*   **CT033 - Atualização de Técnico por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta atualizar um técnico existente com dados válidos.
    *   **Resultado Esperado:** O técnico é atualizado com sucesso, status 200 OK.
*   **CT034 - Atualização de Técnico Inexistente:**
    *   **Cenário:** Um admin autorizado tenta atualizar um técnico com um ID que não existe.
    *   **Resultado Esperado:** Retorna status 404 Not Found.
*   **CT035 - Atualização de Técnico por Não Admin:**
    *   **Cenário:** Um técnico ou usuário comum tenta atualizar um técnico.
    *   **Resultado Esperado:** Falha na atualização, status 403 Forbidden ou 401 Unauthorized.

#### `DELETE /technicians/{id}`

**Descrição:** Exclui um técnico (acessível a admins).

**Casos de Teste:**

*   **CT036 - Exclusão de Técnico por Admin Bem-Sucedida:**
    *   **Cenário:** Um admin autorizado tenta excluir um técnico existente.
    *   **Resultado Esperado:** O técnico é excluído com sucesso, status 204 No Content.
*   **CT037 - Exclusão de Técnico Inexistente:**
    *   **Cenário:** Um admin autorizado tenta excluir um técnico com um ID que não existe.
    *   **Resultado Esperado:** Retorna status 404 Not Found.
*   **CT038 - Exclusão de Técnico por Não Admin:**
    *   **Cenário:** Um técnico ou usuário comum tenta excluir um técnico.
    *   **Resultado Esperado:** Falha na exclusão, status 403 Forbidden ou 401 Unauthorized.

## Considerações Adicionais para QA

*   **Autorização e Controle de Acesso:**
    *   Testar exaustivamente se as permissões de cada perfil (admin, técnico, cliente) estão sendo aplicadas corretamente para cada endpoint.
    *   Garantir que usuários não autorizados não consigam acessar ou modificar recursos.
*   **Validação de Entrada:**
    *   Testar todos os campos de entrada para diferentes tipos de dados, limites de tamanho, caracteres especiais e valores nulos.
    *   Garantir que o serviço responda com erros claros e informativos para entradas inválidas.
*   **Integridade dos Dados:**
    *   Verificar se as operações CRUD mantêm a consistência e integridade dos dados do usuário.
    *   Testar cenários de concorrência para garantir que os dados não sejam corrompidos.
*   **Paginação e Filtragem (se aplicável):**
    *   Se os endpoints de listagem suportarem paginação e filtragem, testar esses recursos para garantir que funcionem corretamente.
*   **Tratamento de Erros:**
    *   Verificar se todas as respostas de erro são consistentes e informativas.
    *   Testar o comportamento do serviço sob carga e com entradas inesperadas.
*   **Integração com `auth_service`:**
    *   Garantir que o `user_service` valide corretamente os tokens JWT fornecidos pelo `auth_service` para autorização.
*   **Logging e Monitoramento:**
    *   Confirmar que os logs são gerados corretamente para eventos de criação, atualização e exclusão de usuários.
    *   Verificar se as métricas de uso do serviço estão sendo coletadas pelo Prometheus.
