# Documentação de QA para o Serviço de Autenticação (`auth_service`)

## Visão Geral

O Agente de Autenticação (`auth_service`) é responsável por gerenciar a autenticação e autorização do usuário no sistema.

## Responsabilidades

- Registrar novos usuários.
- Autenticar usuários existentes e emitir tokens JWT.
- Validar tokens JWT para proteger endpoints.

## Endpoints da API e Casos de Teste de QA

### 1. `POST /user/register`

**Descrição:** Registra um novo usuário no sistema.

**Casos de Teste:**

*   **CT001 - Registro de Usuário Bem-Sucedido:**
    *   **Cenário:** Um novo usuário fornece credenciais válidas (e-mail, senha) para registro.
    *   **Resultado Esperado:** O usuário é registrado com sucesso, um status 201 Created é retornado e o usuário pode fazer login.
*   **CT002 - Registro com E-mail Já Existente:**
    *   **Cenário:** Um usuário tenta se registrar com um e-mail que já está em uso.
    *   **Resultado Esperado:** O registro falha, um status 409 Conflict (ou similar) é retornado e uma mensagem de erro apropriada é exibida.
*   **CT003 - Registro com Senha Fraca/Inválida:**
    *   **Cenário:** Um usuário tenta se registrar com uma senha que não atende aos requisitos de segurança (ex: muito curta, sem caracteres especiais).
    *   **Resultado Esperado:** O registro falha, um status 400 Bad Request é retornado e uma mensagem de erro indicando os requisitos da senha é exibida.
*   **CT004 - Registro com Campos Ausentes:**
    *   **Cenário:** Um usuário tenta se registrar sem fornecer todos os campos obrigatórios (ex: e-mail ou senha ausentes).
    *   **Resultado Esperado:** O registro falha, um status 400 Bad Request é retornado e uma mensagem de erro indicando os campos ausentes é exibida.

### 2. `POST /user/login`

**Descrição:** Autentica um usuário e retorna um token JWT.

**Casos de Teste:**

*   **CT005 - Login de Usuário Bem-Sucedido:**
    *   **Cenário:** Um usuário registrado fornece credenciais válidas (e-mail, senha) para login.
    *   **Resultado Esperado:** O login é bem-sucedido, um status 200 OK é retornado e um token JWT válido é fornecido na resposta.
*   **CT006 - Login com Credenciais Inválidas:**
    *   **Cenário:** Um usuário tenta fazer login com um e-mail ou senha incorretos.
    *   **Resultado Esperado:** O login falha, um status 401 Unauthorized é retornado e uma mensagem de erro apropriada é exibida.
*   **CT007 - Login com Usuário Não Registrado:**
    *   **Cenário:** Um usuário tenta fazer login com um e-mail que não está registrado no sistema.
    *   **Resultado Esperado:** O login falha, um status 401 Unauthorized é retornado e uma mensagem de erro apropriada é exibida.
*   **CT008 - Login com Campos Ausentes:**
    *   **Cenário:** Um usuário tenta fazer login sem fornecer todos os campos obrigatórios (ex: e-mail ou senha ausentes).
    *   **Resultado Esperado:** O login falha, um status 400 Bad Request é retornado e uma mensagem de erro indicando os campos ausentes é exibida.

## Considerações Adicionais para QA

*   **Segurança do Token JWT:**
    *   Verificar a validade do token (expiração, assinatura).
    *   Testar cenários de token inválido/expirado em endpoints protegidos.
    *   Garantir que o token não contenha informações sensíveis desnecessárias.
*   **Tratamento de Erros:**
    *   Verificar se todas as respostas de erro são consistentes e informativas.
    *   Testar o comportamento do serviço sob carga e com entradas inesperadas.
*   **Integração com Outros Serviços:**
    *   Garantir que o `auth_service` se integre corretamente com o `user_service` para validação de usuários e roles.
*   **Rate Limiting:**
    *   Verificar se há mecanismos de rate limiting para prevenir ataques de força bruta nos endpoints de login e registro.
*   **Logging e Monitoramento:**
    *   Confirmar que os logs são gerados corretamente para eventos de autenticação e autorização.
    *   Verificar se as métricas de autenticação estão sendo coletadas pelo Prometheus.
