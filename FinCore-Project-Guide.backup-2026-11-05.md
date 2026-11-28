# FinCore — Guia Mestre de Implementação, Arquitetura e Aprendizado

> Projeto de estudo prático de backend, arquitetura, sistemas distribuídos, segurança, testes, DevOps e cloud.
>
> Stack principal: **Java 25 + Spring Boot + PostgreSQL + Maven + JPA/Hibernate**
>
> Objetivo: construir uma plataforma financeira evolutiva sem pular etapas, usando problemas reais para introduzir conceitos de engenharia de software.

---

# 1. Visão do projeto

O **FinCore** será uma plataforma financeira inspirada em carteiras digitais e sistemas de pagamentos.

O projeto deve começar simples:

- criar usuários;
- criar contas;
- consultar saldo;
- depositar saldo de teste;
- transferir dinheiro entre contas;
- consultar histórico.

A partir desse núcleo, o sistema evoluirá gradualmente para incluir:

- autenticação e autorização;
- ledger financeiro;
- idempotência;
- concorrência;
- mensageria;
- notificações assíncronas;
- retries;
- Dead Letter Queue;
- Transactional Outbox;
- webhooks;
- HMAC;
- rate limiting;
- observabilidade;
- CI/CD;
- containers;
- cloud;
- infraestrutura como código;
- arquitetura distribuída;
- CQRS;
- Event Sourcing experimental;
- frontend completo em Angular.

A ideia central é:

> **Cada tecnologia deve entrar porque apareceu um problema que justifica seu uso.**

Não adicionar Kafka, Redis, Kubernetes, microservices, CQRS, Event Sourcing ou qualquer outra tecnologia apenas para "ter no projeto".

---

# 2. Objetivos de aprendizado

Ao finalizar o FinCore, o projeto deve ter servido como laboratório para estudar:

## Backend

- Java moderno;
- Spring Boot;
- Spring Web;
- Spring Data JPA;
- Hibernate;
- PostgreSQL;
- REST APIs;
- tratamento de erros;
- validation;
- migrations;
- transactions;
- locking;
- concorrência;
- caching;
- segurança;
- mensageria;
- integração entre serviços.

## Arquitetura

- modular monolith;
- boundaries;
- coesão;
- acoplamento;
- arquitetura em camadas;
- Clean Architecture;
- Hexagonal Architecture;
- Domain-Driven Design;
- eventos;
- integração síncrona vs assíncrona;
- consistência forte vs eventual;
- idempotência;
- resiliência;
- escalabilidade;
- System Design.

## Testes

- testes unitários;
- testes de integração;
- testes de repository;
- testes HTTP;
- Testcontainers;
- testes de concorrência;
- testes de segurança;
- testes de contrato;
- testes end-to-end;
- testes de arquitetura.

## DevOps / Platform / SRE

- Docker;
- Docker Compose;
- CI;
- CD;
- GitHub Actions;
- ambientes;
- secrets;
- health checks;
- readiness/liveness;
- logging;
- métricas;
- tracing;
- OpenTelemetry;
- Prometheus;
- Grafana;
- deploy;
- AWS;
- Terraform;
- Kubernetes opcional;
- SLI/SLO;
- troubleshooting de produção.

## Engenharia de dados

- OLTP vs OLAP;
- extração incremental e idempotente;
- modelagem analítica (camadas, fatos e dimensões);
- SQL analítico;
- orquestração e reprocessamento (backfill);
- batch vs streaming;
- qualidade de dado e detecção de anomalias;

---

# 3. Princípios obrigatórios

## 3.1 Não pular fases

As fases deste documento existem em ordem proposital.

Não implementar funcionalidades de fases futuras apenas porque parecem interessantes.

Exemplo:

Se o projeto ainda não possui uma transferência transacional confiável, não implementar Kafka.

Se ainda não existe necessidade de escalar componentes separadamente, não criar microservices.

---

## 3.2 Não fazer overengineering

Sempre começar com a solução mais simples que atende corretamente ao problema atual.

Evoluir somente quando:

1. houver um problema concreto;
2. houver um requisito que justifique;
3. o benefício da mudança for compreendido.

---

## 3.3 Não esconder decisões arquiteturais

Toda decisão relevante deve responder:

- qual problema estamos resolvendo?
- quais alternativas existem?
- qual foi escolhida?
- por quê?
- quais trade-offs foram aceitos?
- o que faria escolher outra alternativa?

Idealmente registrar decisões importantes em ADRs.

Exemplo:

```text
docs/adr/
  001-modular-monolith.md
  002-database-postgresql.md
  003-jpa-hibernate.md
  004-messaging-choice.md
```

---

# 4. Regras para uso do Codex

Este documento também deve funcionar como contexto para conversas com o Codex.

## Papel esperado do Codex

O Codex deve atuar como:

- pair programmer;
- revisor;
- mentor técnico;
- apoio para debugging;
- apoio para boilerplate;
- ferramenta de investigação.

O Codex **não deve ser o arquiteto autônomo do projeto**.

---

## Regras obrigatórias para o Codex

Ao trabalhar neste repositório:

1. Não implemente funcionalidades de fases futuras sem autorização explícita.
2. Não introduza novas bibliotecas sem explicar:
   - finalidade;
   - alternativas;
   - impacto;
   - trade-offs.
3. Não altere arquitetura silenciosamente.
4. Antes de mudanças arquiteturais relevantes, apresente opções.
5. Sempre indique a recomendação separadamente das alternativas.
6. Não crie microservices prematuramente.
7. Não introduza abstrações sem necessidade atual.
8. Não aplique padrões de projeto apenas por estética.
9. Não gere grandes blocos de código quando o objetivo da tarefa for aprendizado.
10. Em conceitos centrais, prefira:
    - explicar;
    - mostrar exemplos pequenos;
    - pedir que o desenvolvedor implemente;
    - revisar posteriormente.
11. Pode gerar boilerplate quando isso não eliminar o aprendizado relevante.
12. Ao encontrar um problema novo, indique:
    - o conceito por trás;
    - o termo técnico correto;
    - o que estudar;
    - como testar.
13. Não assumir uma decisão arquitetural se houver mais de uma alternativa razoável.
14. Não substituir uma solução simples por uma distribuída sem justificativa.
15. Ao revisar código, avaliar:
    - corretude;
    - legibilidade;
    - coesão;
    - acoplamento;
    - testabilidade;
    - performance quando relevante;
    - segurança;
    - observabilidade;
    - manutenção.
16. Para bugs, primeiro ajudar a entender a causa antes de fornecer a correção completa.
17. Para problemas de concorrência, explicar o cenário de race condition antes da solução.
18. Para decisões importantes, sugerir criação de ADR.
19. Nunca avançar automaticamente para a próxima fase.
20. Sempre perguntar se a fase atual atende seus critérios de conclusão antes de prosseguir.

---

# 5. Como usar este guia

Para cada fase:

1. Leia o objetivo.
2. Estude apenas os conceitos necessários.
3. Discuta decisões com o Codex.
4. Implemente.
5. Escreva testes.
6. Execute os experimentos.
7. Revise a arquitetura.
8. Verifique os critérios de conclusão.
9. Só então avance.

Prompt útil:

```text
Estou trabalhando na Fase X do FinCore.

Leia o FinCore-Project-Guide.md e não avance para nenhuma fase posterior.

Primeiro me explique:
1. qual problema desta fase estamos resolvendo;
2. quais decisões preciso tomar;
3. quais conceitos preciso entender;
4. quais alternativas arquiteturais existem.

Não implemente tudo por mim.
Quero discutir e decidir antes.
```

---

# 6. Stack base

## Backend

- Java 25
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Bean Validation
- Flyway
- JUnit 5
- Mockito
- Testcontainers

## Segurança

Entrará depois:

- Spring Security
- JWT

Evolução futura:

- AWS Cognito ou outro provedor OIDC.

## Frontend

- Angular
- TypeScript
- UI pode ser desenvolvida de maneira acelerada com IA;
- integração, estado, tipos, formulários, segurança e fluxo de dados devem ser compreendidos e revisados pelo desenvolvedor;
- backend continua sendo a principal fonte de aprendizado.

## Infraestrutura futura

- Docker
- Docker Compose
- GitHub Actions
- OpenTelemetry
- Prometheus
- Grafana
- AWS
- Terraform
- Kubernetes opcional

---

# 7. Arquitetura inicial

## Alternativas

### Opção A — arquitetura simples em camadas

```text
controller
service
repository
entity
```

### Opção B — modular monolith

```text
account
  application
  domain
  infrastructure
transfer
  application
  domain
  infrastructure
ledger
  ...
```

### Opção C — microservices

```text
account-service
transfer-service
ledger-service
notification-service
```

## Recomendação

**Modular monolith.**

Motivos:

- separa domínios;
- mantém deploy simples;
- evita complexidade distribuída prematura;
- permite estudar arquitetura;
- facilita extração futura;
- reduz custo operacional;
- permite refatorar boundaries antes de distribuí-los pela rede.

Não é obrigatório começar com estrutura completa de Clean Architecture.

A estrutura deve evoluir com o projeto.

---

# 8. Estrutura de pacotes candidata

Inicialmente:

```text
src/main/java/com/fincore/

  account/
    Account.java
    AccountRepository.java
    AccountService.java
    AccountController.java

  transfer/
    Transfer.java
    TransferRepository.java
    TransferService.java
    TransferController.java

  shared/
    exception/
    config/
```

Posteriormente pode evoluir para:

```text
account/
  domain/
  application/
  infrastructure/
  api/

transfer/
  domain/
  application/
  infrastructure/
  api/

ledger/
  domain/
  application/
  infrastructure/
  api/
```

Não criar toda essa estrutura antes que haja necessidade.

---

# 9. Modelo de domínio progressivo

Não implementar todas estas entidades de uma vez.

Entidades candidatas:

```text
User
Account
Transfer
Transaction
LedgerEntry
Balance
Money
Currency
Payment
Refund
Hold
Settlement
Notification
WebhookSubscription
WebhookDelivery
OutboxEvent
IdempotencyKey
```

A regra é:

> Uma entidade aparece quando surge um comportamento ou regra de negócio que justifica sua existência.

---

# 10. Roadmap geral

> Revisado em 2026-11-04. O roadmap original tinha 26 fases e foi reorganizado para o objetivo **backend Java + engenharia de dados** em nível júnior/pleno. Nenhuma fase foi apagada: o texto original das fases fora do caminho está no **Apêndice**. As seções 11 a 28 continuam valendo; onde citarem fases do Apêndice ou a ordem antiga, a ordem desta seção prevalece.

## Níveis de profundidade

| Nível | O que fazer |
|---|---|
| Essencial | Implementar e entender a fundo (saber explicar trade-offs e falhas) |
| Médio | Implementar uma versão pequena que funcione |
| Estudo | Ler, anotar e saber explicar quando usar; sem implementação completa |
| Apêndice | Fora do caminho por enquanto (nível sênior ou fora do foco) |

## Ordem de execução

```text
Concluídas
  Fase 0   - Setup e engenharia básica
  Fase 1   - Accounts e API básica

Bloco A - Núcleo financeiro (Essencial)
  Fase 2   - Transfers
  Fase 3   - Transactions e consistência
  Fase 4   - Ledger financeiro
  Fase 5   - Concorrência e locking
  Fase 6   - Idempotência
  Fase 8   - Containers e ambiente local

Bloco B - Dados em lote (Essencial)
  Fase D1  - Carga e o relatório que trava o banco
  Fase D2  - Extração incremental
  Fase D3  - Camadas e modelo analítico
  Fase D4  - Orquestração e reprocessamento
  >>> MARCO 1: backend + pipeline orquestrado (ponto de parada para candidaturas)

Bloco C - Eventos
  Fase 9   - Mensageria (Médio; absorve as Fases 10 e 11 em versão enxuta)
  Fase 10  - Notification Worker (enxuta)
  Fase 11  - Retry e DLQ (enxuta)
  Fase 12  - Transactional Outbox (Essencial; só polling)
  Fase D5  - Eventos até o dado (Médio)

Bloco D - Produção (Médio)
  Fase 7   - Segurança (autenticação básica)
  Fase 16  - Observabilidade (health, logs, métricas básicas)
  Fase D6  - Qualidade, anomalias e dashboard
  Marco    - Primeira fatia Angular
  Fase 18  - CI/CD (o CI já existe; falta deploy simples)
  Fase 19  - Deploy e AWS (um deploy no free tier)
  Exp. K   - Kubernetes local (um fim de semana)

Estudo (ler e saber explicar)
  Fase 13  - Webhooks
  Fase 14  - Rate Limiting
  Fase 15  - Cache
  Fase 20  - Terraform
  Fase 21  - Escalabilidade e System Design
  Fase 23  - CQRS

Apêndice (fora do caminho júnior/pleno por enquanto)
  Fase 17  - Frontend Angular completo
  Fase 22  - Extração experimental de serviço
  Fase 24  - Event Sourcing experimental
  Fase 25  - Kubernetes opcional
  Fase 26  - SRE / Reliability Engineering
```

## Estimativa

Suposição inicial: cerca de 3 semanas por fase com 1h por dia. Nessa conta, o **Marco 1** (Fases 2 a 6, 8 e D1 a D4, ou seja, 10 fases) leva uns 7 meses. Recalibrar a estimativa ao terminar a Fase D1.

## Decisões em aberto

- Linguagem do pipeline (D2 a D4): a recomendação é **Python** (é o que a maioria das vagas de dados pede), mantendo Java no backend. Decidir na Fase D2 e registrar em ADR.
- Motor analítico (D3): PostgreSQL separado, DuckDB ou warehouse na nuvem. Começar local e gratuito.
- Orquestrador (D4): Airflow, Prefect, Dagster ou cron com scripts. Decidir com trade-offs.
- Dashboard (D6): usar o Marco Angular ou uma ferramenta de BI simples.

---

# FASE 0 — Setup e engenharia básica

> **Status:** concluída

## Objetivo

Criar um projeto Spring Boot limpo e executável.

## Implementar

- projeto Maven;
- Java 25;
- Spring Boot;
- PostgreSQL;
- configuração via environment variables;
- Flyway;
- endpoint `/health` ou Actuator;
- configuração de profiles;
- estrutura inicial.

## Dependências iniciais recomendadas

- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- Flyway
- Validation
- Spring Boot Test
- Testcontainers

Evitar adicionar:

- Kafka;
- Redis;
- Security;
- Lombok se não houver decisão consciente;
- MapStruct;
- OpenTelemetry;
- Resilience4j.

## Conceitos para estudar

- Spring IoC;
- dependency injection;
- Maven lifecycle;
- application properties;
- environments;
- migrations;
- connection pool;
- datasource.

## Decisão: `application.properties` vs YAML

Ambos são válidos.

Recomendação:

Escolher o formato mais legível para o projeto e manter consistência.

## Experimento

Subir uma instância vazia do PostgreSQL.

Executar:

```bash
mvn test
mvn spring-boot:run
```

Validar migrations.

## Critério de conclusão

- aplicação inicia;
- conecta ao PostgreSQL;
- migrations executam;
- testes executam;
- configuração não contém senha hardcoded.

---

# FASE 1 — Accounts

> **Status:** concluída

## Objetivo

Criar a primeira capacidade de negócio.

## Escopo

Criar contas.

Endpoints candidatos:

```http
POST /accounts
GET /accounts/{id}
GET /accounts
```

Modelo inicial:

```text
Account
- id
- ownerName
- status
- createdAt
```

Ainda não precisa existir saldo.

## Conceitos

- entidades JPA;
- repositories;
- services;
- controllers;
- DTOs;
- validation;
- HTTP status codes;
- exceptions.

## Decisão: expor JPA Entity na API?

### Opção A

Retornar a entity diretamente.

### Opção B

Usar DTOs.

### Recomendação

DTOs.

Motivos:

- desacoplamento;
- evita exposição acidental;
- API pode evoluir independentemente da persistência.

## Testes

- unitários de service;
- integração de repository;
- HTTP integration test.

## Perguntas de System Design

- Qual camada conhece HTTP?
- Repository deveria retornar DTO?
- O domínio deve depender do Spring?
- O que acontece se futuramente trocarmos JPA?

## Critério de conclusão

- CRUD mínimo funcionando;
- validações consistentes;
- testes automatizados;
- nenhum `try/catch` genérico espalhado.

---

# FASE 2 — Transfers

> **Nível:** Essencial · **Bloco:** A (Núcleo financeiro)

## Objetivo

Permitir transferência entre contas.

## Escopo inicial

```http
POST /transfers
GET /transfers/{id}
```

Payload:

```json
{
  "fromAccountId": "...",
  "toAccountId": "...",
  "amount": 100.00
}
```

## Novos conceitos

- regras de negócio;
- dinheiro;
- precisão decimal;
- exceções de domínio;
- invariantes.

## Money

Não usar `double`.

Preferir:

```java
BigDecimal
```

Estudar:

- scale;
- rounding;
- `compareTo`;
- representação monetária.

## Regras candidatas

- valor > 0;
- contas diferentes;
- contas ativas;
- saldo suficiente.

Neste momento ainda pode existir saldo na própria Account.

## Perguntas

- `balance` deve morar em Account?
- saldo deve ser derivado?
- transferência e movimentação são a mesma coisa?
- `Transfer` deve ser entidade ou apenas comando?

Não é necessário resolver tudo agora.

## Critério de conclusão

Transferências simples funcionam corretamente em execução sequencial.

---

# FASE 3 — Transações e consistência

> **Nível:** Essencial · **Bloco:** A (Núcleo financeiro)

## Objetivo

Garantir atomicidade.

Problema:

```text
debita A
falha
não credita B
```

## Estudar

- ACID;
- transações;
- commit;
- rollback;
- isolation levels;
- `@Transactional`.

## Experimento obrigatório

Forçar uma exception depois do débito e antes do crédito.

Confirmar que nenhuma alteração parcial permanece.

## System Design

Perguntas:

- Onde colocar `@Transactional`?
- Controller?
- Repository?
- Application Service?
- O que define uma unidade transacional?

## Recomendação

Boundary transacional na camada de aplicação/service que representa o caso de uso.

## Critério de conclusão

Nenhuma transferência deixa estado parcialmente atualizado.

---

# FASE 4 — Ledger financeiro

> **Nível:** Essencial · **Bloco:** A (Núcleo financeiro)

## Objetivo

Substituir a ideia simplista de saldo como única fonte de verdade por um histórico financeiro auditável.

## Conceitos

- ledger;
- double-entry bookkeeping;
- debit;
- credit;
- journal;
- invariantes financeiras;
- append-only data.

## Entidades candidatas

```text
Transaction
LedgerEntry
```

Exemplo:

```text
Transaction: T123

Debit  Account A  100
Credit Account B  100
```

Invariante:

```text
sum(debits) == sum(credits)
```

## Decisão arquitetural

### Opção A — saldo mutável

```text
account.balance
```

### Opção B — saldo derivado do ledger

```text
SUM(entries)
```

### Opção C — ledger como verdade + saldo materializado

Ledger:

```text
source of truth
```

Saldo:

```text
projection/cache
```

## Recomendação

Evoluir para C.

Porém implementar conscientemente e medir complexidade.

## Estudar

- append-only;
- audit trail;
- consistency;
- reconciliation;
- immutable financial records.

## Experimentos

1. verificar automaticamente se uma transação está balanceada;
2. tentar inserir apenas um lado;
3. reconstruir saldo usando entradas.

## Critério de conclusão

Toda movimentação financeira pode ser explicada pelo ledger.

---

# FASE 5 — Concorrência

> **Nível:** Essencial · **Bloco:** A (Núcleo financeiro)

## Objetivo

Descobrir problemas que não aparecem em testes sequenciais.

## Experimento principal

Conta:

```text
saldo = 100
```

Disparar simultaneamente:

```text
100 transferências de 10
```

Observar:

- saldo negativo;
- lost updates;
- exceptions;
- inconsistências.

## Estudar

- race conditions;
- lost update;
- isolation levels;
- optimistic locking;
- pessimistic locking;
- MVCC;
- deadlocks.

## Alternativas

### Optimistic Locking

Exemplo:

```java
@Version
private Long version;
```

Bom quando conflitos são raros.

### Pessimistic Locking

Banco bloqueia registro.

Bom quando conflito é provável.

Trade-off:

- reduz concorrência;
- pode gerar deadlock;
- aumenta latência.

## Não escolher automaticamente

Primeiro reproduzir o bug.

Depois testar soluções.

## Critério de conclusão

Sistema mantém invariantes sob concorrência.

---

# FASE 6 — Idempotência

> **Nível:** Essencial · **Bloco:** A (Núcleo financeiro)

## Objetivo

Resolver requests repetidos.

Problema:

```text
cliente envia transferência
servidor processa
resposta se perde
cliente tenta novamente
```

Sem idempotência:

```text
duplo pagamento
```

## API

```http
POST /transfers
Idempotency-Key: UUID
```

## Entidade candidata

```text
IdempotencyRecord
- key
- requestHash
- status
- response
- createdAt
```

## Decisões

- persistir no PostgreSQL?
- Redis?
- TTL?
- armazenar response?
- rejeitar mesma key com body diferente?

## Recomendação inicial

PostgreSQL.

Redis pode entrar posteriormente se houver razão.

## Experimentos

Enviar exatamente o mesmo request 100 vezes.

Resultado esperado:

uma única transferência.

## Critério de conclusão

Requests repetidos não causam efeitos financeiros duplicados.

---

# FASE 8 — Docker e ambiente local

> **Nível:** Essencial · **Bloco:** A (Núcleo financeiro)

## Objetivo

Padronizar execução.

## Criar

- Dockerfile;
- Compose;
- PostgreSQL em container;
- aplicação opcionalmente containerizada.

Posteriormente:

```text
PostgreSQL
Kafka/Redpanda
Redis
Prometheus
Grafana
```

## Estudar

- image;
- container;
- layer;
- volume;
- network;
- multi-stage build;
- healthcheck.

## Experimento

Clonar projeto em ambiente limpo e executar:

```bash
docker compose up
```

## Critério de conclusão

Ambiente de desenvolvimento pode ser reproduzido facilmente.

---

# FASE D1 — Carga e o relatório que trava o banco

> **Nível:** Essencial · **Bloco:** B (Dados em lote) · **Pré-requisitos:** Fases 2 a 6 e 8

## Objetivo

Ver, com medidas, por que consulta analítica não deve rodar no banco que atende o app.

## Problema

```text
o financeiro roda "movimento por dia nos últimos 12 meses" no banco de produção
as transferências começam a dar timeout
```

## Implementar

- um gerador de carga que cria um volume grande de contas, transferências e lançamentos no ledger (definir o volume que a sua máquina aguenta);
- uma consulta analítica (agregação por dia e por mês) sobre o ledger.

## Conceitos para estudar

- OLTP vs OLAP;
- armazenamento por linha vs por coluna;
- `EXPLAIN` e `EXPLAIN ANALYZE`;
- índices: quando ajudam e quando não;
- locks e contenção;
- réplica de leitura como alternativa.

## Perguntas de decisão

- que volume de dados é realista para a sua máquina?
- como tornar o gerador reproduzível (mesma semente, mesmo dado)?
- como medir a latência da transferência (ver seção 14, load testing)?

## Experimento

Rodar transferências sob carga constante e medir a latência (p50 e p95). Rodar o relatório em paralelo e medir de novo. Usar `EXPLAIN` para explicar onde está o custo.

## Critério de conclusão

- latências com e sem o relatório registradas;
- você explica, sem consultar, por que o relatório afeta as transferências;
- o gerador de carga é reproduzível.

---

# FASE D2 — Extração incremental

> **Nível:** Essencial · **Bloco:** B (Dados em lote) · **Pré-requisitos:** Fase D1

## Objetivo

Copiar dado do ledger para fora do banco sem afetar o app e sem duplicar se a extração rodar de novo.

## Problema

```text
exportar tudo toda noite fica cada vez mais lento
a exportação falha na metade e roda de novo
resultado: linhas duplicadas
```

## Conceitos para estudar

- carga completa vs incremental;
- marca d'água (watermark) por timestamp;
- dados que chegam atrasados;
- carga idempotente (sobrescrever por partição ou upsert);
- `TIMESTAMP WITH TIME ZONE` e fuso horário;
- formato de arquivo: texto (CSV) vs colunar (Parquet).

## Perguntas de decisão

- qual coluna serve de marca d'água e quando ela falha (ex.: transação que demora a commitar com timestamp antigo)?
- extrair do banco principal ou de uma réplica?
- em qual formato guardar e por quê?
- **linguagem do pipeline:** Python (recomendação, é o que a maioria das vagas de dados pede) ou Java? Registrar em ADR.

## Experimento

Rodar a extração duas vezes seguidas. Matar o processo no meio e rodar de novo. Inserir uma transação "atrasada" e ver se ela aparece.

## Critério de conclusão

- um comando extrai um dia do ledger;
- reexecutar não duplica;
- falha no meio não deixa estado corrompido;
- ADR da linguagem e do formato escritos.

---

# FASE D3 — Camadas e modelo analítico

> **Nível:** Essencial · **Bloco:** B (Dados em lote) · **Pré-requisitos:** Fase D2

## Objetivo

Transformar o dado extraído em tabelas que respondem perguntas de negócio de forma consistente.

## Problema

```text
duas pessoas calculam "saldo por conta por dia"
chegam a números diferentes
```

## Conceitos para estudar

- camadas bronze, silver e gold;
- limpeza e padronização;
- modelagem dimensional: fatos, dimensões e star schema;
- granularidade;
- SQL analítico: window functions e CTEs;
- motor analítico: PostgreSQL separado, DuckDB ou warehouse na nuvem (começar local e gratuito).

## Perguntas de decisão

- qual é a granularidade da tabela fato de transferências?
- o que é fato e o que é dimensão neste domínio?
- onde a regra "saldo do dia" é definida (uma vez, em um só lugar)?
- qual motor analítico usar e por quê? Registrar em ADR.

## Experimento

Responder três perguntas de negócio: volume por dia, contas com mais movimento e saldo por conta por dia. Conferir cada resultado contra o ledger do app.

## Critério de conclusão

- tabela fato de transferências e dimensão de contas;
- as três perguntas respondidas por SQL;
- os totais batem com o ledger.

---

# FASE D4 — Orquestração e reprocessamento

> **Nível:** Essencial · **Bloco:** B (Dados em lote) · **Pré-requisitos:** Fase D3

## Objetivo

Fazer o pipeline rodar sozinho, avisar quando falhar e poder ser reprocessado sem duplicar.

## Problema

```text
o job roda de madrugada, falha e ninguém vê
descobre-se um bug e é preciso recalcular 3 meses
```

## Conceitos para estudar

- DAG, agendamento e dependências entre tarefas;
- retries;
- tarefas idempotentes;
- backfill (reprocessamento de histórico);
- alertas de falha.

## Alternativas

- Airflow: o mais pedido no mercado;
- Prefect ou Dagster: mais modernos e leves;
- cron com scripts: simples, mas sem visibilidade.

Decidir com trade-offs e registrar em ADR.

## Perguntas de decisão

- o que acontece se uma tarefa rodar duas vezes?
- como reprocessar um intervalo sem duplicar?
- como saber que uma execução falhou?

## Experimento

Derrubar uma tarefa no meio. Reprocessar um mês. Comparar os resultados antes e depois.

## Critério de conclusão

- o pipeline roda agendado sem intervenção;
- reprocessar um mês produz o mesmo resultado;
- falha gera um sinal visível (log ou alerta).

> **Marco 1 atingido:** backend com ledger e pipeline orquestrado. Bom ponto para começar candidaturas.

---

# FASE 9 — Mensageria

> **Nível:** Médio · **Bloco:** C (Eventos)

## Objetivo

Introduzir processamento assíncrono.

Primeiro problema:

A transferência não deveria esperar envio de email/notificação.

## Alternativas

### Kafka

Pontos fortes:

- event streaming;
- retenção;
- replay;
- escala;
- ecossistema forte.

Pontos fracos:

- maior complexidade.

### RabbitMQ

Pontos fortes:

- filas tradicionais;
- routing;
- acknowledgements;
- simples para jobs.

### Redpanda

Compatível com protocolo Kafka.

Pontos fortes:

- experiência local simples;
- alto desempenho;
- ecossistema Kafka.

### Redis Streams

Mais simples em alguns cenários.

Não confundir com Redis Pub/Sub.

Pub/Sub não oferece a mesma durabilidade.

## Recomendação

Escolher quando chegar nesta fase.

Para objetivos de backend distribuído, Kafka/Redpanda provavelmente terão maior valor educacional.

## Evento inicial

```text
TransferCompleted
```

Payload deve conter apenas dados necessários.

## Estudar

- producer;
- consumer;
- broker;
- partition;
- offset;
- consumer group;
- ordering;
- at-most-once;
- at-least-once;
- exactly-once semantics;
- schema evolution.

## Critério de conclusão

Evento publicado e consumido por componente independente.

---

# FASE 10 — Notification Worker

> **Nível:** Médio (versão enxuta, dentro da Fase 9) · **Bloco:** C (Eventos)

## Objetivo

Transformar o projeto 1 de notificações em uma feature real do FinCore.

Fluxo:

```text
Transfer
   |
   v
TransferCompleted
   |
   v
Broker
   |
   v
Notification Worker
   |
   +--> Email
   +--> Push fake
   +--> Log
```

## Começar simples

Não precisa enviar email real inicialmente.

Pode registrar:

```text
NOTIFICATION SENT
```

Depois integrar provider real.

## Estudar

- asynchronous workflows;
- eventual consistency;
- consumer idempotency.

## Experimento

Publicar evento duas vezes.

O usuário deve receber duas notificações?

Talvez não.

Essa pergunta introduz:

```text
idempotent consumer
```

## Critério de conclusão

Falha no sistema de notificações não desfaz transferência financeira.

---

# FASE 11 — Retry e Dead Letter Queue

> **Nível:** Médio (versão enxuta, dentro da Fase 9) · **Bloco:** C (Eventos)

## Objetivo

Tratar falhas temporárias e permanentes.

## Cenários

- provider de email fora;
- timeout;
- payload inválido;
- exception interna.

## Estudar

- retry;
- exponential backoff;
- jitter;
- poison message;
- Dead Letter Queue;
- circuit breaker.

## Decisão importante

Nem toda falha deve ser retentada.

Exemplo:

```text
timeout -> retry
payload inválido -> DLQ
```

## Critério de conclusão

Falhas de consumidores são observáveis e recuperáveis.

---

# FASE 12 — Transactional Outbox

> **Nível:** Essencial (só polling; CDC apenas para estudo) · **Bloco:** C (Eventos)

## Objetivo

Resolver dual-write problem.

Problema:

```text
commit Postgres
falha Kafka
```

Banco diz:

```text
transferência concluída
```

Broker nunca recebeu evento.

## Implementação conceitual

Na mesma transação:

```text
INSERT transfer
INSERT ledger
INSERT outbox_event
COMMIT
```

Depois:

```text
Outbox Publisher
    |
    v
Kafka
```

## Estudar

- dual-write;
- eventual consistency;
- transactional outbox;
- CDC;
- Debezium.

## Opções

### Polling Publisher

Aplicação consulta tabela outbox.

Mais simples.

### CDC + Debezium

Observa WAL/change log.

Mais sofisticado.

## Recomendação

Começar com polling.

Debezium como evolução.

## Critério de conclusão

Nenhum evento crítico é perdido entre banco e broker.

---

# FASE D5 — Eventos até o dado

> **Nível:** Médio · **Bloco:** C (Eventos) · **Pré-requisitos:** Fases 9, 12 e D4

## Objetivo

Levar eventos do ledger para o armazém analítico com menos atraso que o lote, tratando duplicidade e desordem.

## Problema

```text
o lote chega horas atrasado
um evento pode chegar duas vezes ou fora de ordem
```

## Conceitos para estudar

- batch vs streaming;
- entrega pelo menos uma vez (at-least-once);
- consumidor idempotente;
- tempo do evento vs tempo de processamento;
- dados atrasados;
- Outbox como fonte dos eventos;
- CDC (apenas leitura conceitual).

## Perguntas de decisão

- o seu caso precisa mesmo de streaming? (Pergunta do `AGENTS.md`: qual problema atual isso resolve?) Se não precisar, registrar em ADR e manter o lote.
- como detectar duplicata?
- como tratar um evento que chega atrasado?

## Experimento

Publicar o mesmo evento duas vezes. Embaralhar a ordem de chegada. Atrasar um evento.

## Critério de conclusão

- evento duplicado não conta em dobro;
- evento atrasado é incorporado;
- a conciliação com o ledger bate.

---

# FASE 7 — Segurança

> **Nível:** Médio (autenticação básica) · **Bloco:** D (Produção)

## Objetivo

Adicionar autenticação somente após o domínio central existir.

## Implementação

- Spring Security;
- login;
- JWT;
- roles básicas;
- autorização por recurso.

Entidades possíveis:

```text
User
Role
```

## Estudar

- authentication;
- authorization;
- password hashing;
- BCrypt/Argon2;
- JWT;
- access token;
- refresh token;
- claims;
- stateless authentication;
- CSRF;
- CORS.

## Decisão futura

Migrar autenticação para:

- AWS Cognito;
- Keycloak;
- Auth0;
- outro OIDC provider.

## Regra

O usuário só pode operar contas que possui ou para as quais recebeu autorização.

## Testes

- endpoints protegidos;
- token inválido;
- token expirado;
- usuário sem permissão;
- privilege escalation.

## Critério de conclusão

Autenticação não é apenas "login funcionando"; autorização de recursos deve estar correta.

---

# FASE 16 — Observabilidade

> **Nível:** Médio (health checks, logs e métricas básicas) · **Bloco:** D (Produção)

## Objetivo

Conseguir responder:

> O que está acontecendo no sistema agora?

Três pilares:

```text
logs
metrics
traces
```

## Implementar

- structured logging;
- correlation ID;
- OpenTelemetry;
- Prometheus;
- Grafana;
- distributed tracing.

## Métricas candidatas

```text
transfers_total
transfers_failed_total
transfer_duration
notifications_failed
webhook_delivery_duration
outbox_pending
```

## Estudar

- RED method;
- USE method;
- traces;
- spans;
- cardinality;
- latency percentiles.

## Experimento

Simular lentidão no Notification Worker.

Descobrir usando observabilidade.

## Critério de conclusão

Um problema comum pode ser diagnosticado sem adicionar `System.out.println`.

---

# FASE D6 — Qualidade, anomalias e dashboard

> **Nível:** Médio · **Bloco:** D (Produção) · **Pré-requisitos:** Fases D4 e 16

## Objetivo

Garantir que o dado publicado está certo e mostrar o resultado em um dashboard.

## Problema

```text
o dashboard mostra um número errado por dias e ninguém percebe
o job "rodou com sucesso", mas trouxe zero linhas
```

## Conceitos para estudar

- dimensões de qualidade: completude, unicidade, frescor e validade;
- conciliação: o dado analítico bate com o ledger?
- falha silenciosa;
- detecção de anomalia estatística: média e desvio padrão, mediana e MAD, z-score, sazonalidade simples.

## Perguntas de decisão

- quais checagens são críticas e quais apenas geram alerta?
- o que bloqueia a publicação do dado?
- como escolher o limiar de anomalia?
- **dashboard:** usar o Marco Angular (une as duas habilidades, custa mais) ou uma ferramenta de BI simples? Registrar em ADR.

## Experimento

Injetar bugs de propósito: linhas faltando, linhas duplicadas, valor absurdo e atraso. Verificar se cada um é detectado.

## Critério de conclusão

- as checagens falham de forma visível;
- cada bug injetado é detectado;
- o dashboard mostra volume, saldo e anomalias;
- README com diagrama do fluxo de ponta a ponta.

---

# MARCO INTERMEDIÁRIO — Primeira fatia Angular

> **Nível:** Médio (uma tela funcional; ver a decisão do dashboard na Fase D6) · **Bloco:** D (Produção)

Este marco acontece depois da conclusão da Fase 7. Ele não substitui nem antecipa a conclusão da Fase 17.

## Objetivo

Criar uma primeira interface funcional quando o domínio central e o contrato de segurança já estiverem disponíveis.

## Escopo inicial

- estrutura da aplicação Angular;
- rotas principais;
- login e sessão;
- listagem e consulta de contas;
- criação de conta;
- formulário de transferência;
- histórico básico;
- integração tipada com a API.

## Estratégia de aprendizado

A IA pode acelerar layout, estilos, componentes visuais e boilerplate. O desenvolvedor deve participar diretamente de:

- tipos TypeScript;
- `HttpClient` e services;
- fluxo de dados;
- reactive forms;
- signals e RxJS quando necessários;
- guards e interceptors;
- tratamento de erros;
- armazenamento e renovação de tokens.

## Limite

Este marco entrega uma vertical slice funcional. Dashboard completo, refinamento de UX, responsividade e acabamento permanecem na Fase 17.

---

# FASE 18 — CI/CD

> **Nível:** Médio (o CI já existe; falta um deploy simples) · **Bloco:** D (Produção)

## Objetivo

Automatizar validação.

## GitHub Actions

Pipeline inicial:

```text
checkout
  |
compile
  |
unit tests
  |
integration tests
  |
package
```

Posteriormente:

```text
Docker Build
Security Scan
Deploy
```

## Checks possíveis

- `mvn verify`;
- formatting;
- static analysis;
- tests;
- dependency scanning;
- Docker build.

## Estudar

- continuous integration;
- continuous delivery;
- artifacts;
- environments;
- secrets;
- branch protection.

## Critério de conclusão

Código quebrado não deve chegar silenciosamente à branch principal.

---

# FASE 19 — Deploy / AWS

> **Nível:** Médio (um deploy no free tier) · **Bloco:** D (Produção)

## Objetivo

Executar o FinCore fora do computador local.

## Possíveis caminhos

### Opção A — EC2

Mais manual.

Bom para aprender infraestrutura básica.

### Opção B — ECS/Fargate

Boa opção para containers sem administrar servidores diretamente.

### Opção C — EKS

Kubernetes.

Não recomendado inicialmente.

## Banco

```text
RDS PostgreSQL
```

## Mensageria

Possibilidades:

- MSK;
- Redpanda Cloud;
- serviço externo;
- RabbitMQ gerenciado.

## Autenticação

Possível evolução:

```text
Spring Security local
        |
        v
AWS Cognito / OIDC
```

## Prioridade

Manter custo baixo.

Não utilizar serviços caros apenas por realismo.

---

# EXPERIMENTO K — Kubernetes local (um fim de semana)

> **Nível:** Estudo prático (não é uma fase) · **Bloco:** D (Produção) · **Pré-requisitos:** Fase 8

## Objetivo

Entender o problema que o Kubernetes resolve e usar o básico.

## Fazer

- criar um cluster local (kind ou minikube);
- subir o FinCore (imagem da Fase 8) em um Deployment com um Service;
- passar configuração por ConfigMap e Secret;
- matar um pod e observar ele voltar.

## Conceitos

- pod, deployment e service;
- liveness e readiness probe;
- ConfigMap e Secret;
- rolling update.

## Fora do escopo

Cluster em nuvem, Helm e operadores.

## Critério de conclusão

Você explica em 2 minutos o que acontece quando um pod morre e o que é uma readiness probe.

---

# ESTUDO — Fases para ler e saber explicar

> Estas fases não precisam de implementação completa. O objetivo é saber o que cada tema resolve, quando usar e quais os trade-offs, para conversar sobre eles em entrevista. O texto original de cada fase está preservado abaixo.

---

# FASE 13 — Webhooks

> **Nível:** Estudo

## Objetivo

Permitir integrações externas.

## Endpoints candidatos

```http
POST /webhook-subscriptions
GET /webhook-subscriptions
DELETE /webhook-subscriptions/{id}
```

Eventos:

```text
transfer.completed
transfer.failed
```

## Segurança

Assinatura:

```text
HMAC-SHA256
```

Header:

```text
X-FinCore-Signature
```

## Estudar

- webhook delivery;
- HMAC;
- replay attacks;
- timestamp;
- secret rotation;
- retries;
- delivery history.

## Entidades

```text
WebhookSubscription
WebhookDelivery
```

## Experimentos

- endpoint externo retorna 500;
- retorna 429;
- timeout;
- assinatura inválida.

## Critério de conclusão

Webhooks são seguros, auditáveis e retentáveis.

---

# FASE 14 — Rate Limiting

> **Nível:** Estudo

## Objetivo

Implementar proteção de APIs.

## Primeiro implementar do zero

Algoritmos:

- Fixed Window;
- Sliding Window;
- Token Bucket;
- Leaky Bucket.

## Recomendação educacional

Implementar Token Bucket ou Sliding Window.

## Primeiro armazenamento

In-memory.

Depois:

Redis.

## Estudar

- distributed rate limiting;
- atomic operations;
- Lua scripts Redis;
- fairness;
- burst capacity.

## Resposta

```http
429 Too Many Requests
```

Headers úteis:

```text
RateLimit-Limit
RateLimit-Remaining
Retry-After
```

## Critério de conclusão

Entender o algoritmo antes de usar library pronta.

---

# FASE 15 — Cache

> **Nível:** Estudo

## Objetivo

Introduzir Redis apenas quando houver dado que realmente se beneficia.

Exemplos possíveis:

- metadata;
- account summary;
- authorization lookup;
- rate limiting.

## Não cachear cegamente

Especial cuidado com:

```text
saldo financeiro
```

## Estudar

- cache-aside;
- TTL;
- invalidation;
- cache stampede;
- stale data.

## Pergunta clássica

> Se cache estiver errado, qual o impacto?

Para dinheiro, essa pergunta é crítica.

---

# FASE 20 — Terraform

> **Nível:** Estudo

## Objetivo

Representar infraestrutura como código.

## Recursos candidatos

```text
VPC
subnets
security groups
ECS
RDS
IAM
CloudWatch
```

## Estudar

- declarative infrastructure;
- state;
- plan;
- apply;
- providers;
- modules;
- remote state.

## Regra

Antes de automatizar com Terraform, entender manualmente o recurso.

---

# FASE 21 — System Design e escalabilidade

> **Nível:** Estudo

## Objetivo

Parar de apenas implementar e começar a projetar escala.

Perguntas:

```text
E se tivermos 10 usuários?
100 mil?
10 milhões?
```

## Estudar

- horizontal scaling;
- vertical scaling;
- stateless services;
- load balancers;
- replication;
- partitioning;
- sharding;
- connection pools;
- bottlenecks;
- backpressure.

## Exercício

Desenhar arquitetura para:

```text
1.000 transferências/s
```

Depois:

```text
50.000 transferências/s
```

Identificar primeiro gargalo.

## Perguntas

- PostgreSQL aguenta?
- onde há lock contention?
- Kafka precisa de quantas partitions?
- notification worker precisa escalar?
- API pode escalar horizontalmente?
- idempotência funciona distribuída?

---

# FASE 23 — CQRS

> **Nível:** Estudo

## Objetivo

Experimentar separação entre modelos de escrita e leitura.

Não implementar antes desta fase.

## Problema candidato

A consulta de histórico começa a ficar pesada.

### Write model

Ledger normalizado.

### Read model

Projection otimizada para UI.

## Estudar

- Command Query Responsibility Segregation;
- projections;
- asynchronous updates;
- eventual consistency.

## Perguntas

- realmente precisamos?
- read model pode estar atrasado?
- qual SLA aceitável?

---

# APÊNDICE — Fora do caminho júnior/pleno (por enquanto)

> Fases movidas para cá em 2026-11-04, com o texto original preservado. São de nível sênior ou fora do foco backend + dados. Reavaliar depois do Marco 1 ou ao mirar vagas que exijam algum desses temas.

---

# FASE 17 — Frontend Angular

> **Status:** Apêndice, fora do caminho júnior/pleno por enquanto. Texto original preservado. O dashboard passa a ser tratado na Fase D6 e no Marco Angular.

## Objetivo

Concluir e refinar a interface visual iniciada após a Fase 7.

Backend continua sendo o foco principal, mas os conceitos centrais do Angular devem ser compreendidos.

Layout, estilos e boilerplate podem ser desenvolvidos de maneira acelerada com IA. Integração, estado, formulários e segurança devem ser implementados e revisados com entendimento.

## Funcionalidades

### Dashboard

```text
saldo atual
últimas movimentações
gráfico simples
```

### Transferência

```text
destinatário
valor
confirmação
```

### Histórico

```text
data
tipo
valor
status
```

### Segurança

```text
login
logout
refresh
```

### Webhooks

Painel opcional para desenvolvedores.

## Recomendação

TypeScript obrigatório.

Manter frontend separado logicamente do backend.

---

# FASE 22 — Extração experimental de serviço

> **Status:** Apêndice, fora do caminho júnior/pleno por enquanto. Texto original preservado.

## Objetivo

Aprender microservices através de uma necessidade real.

Melhor primeiro candidato:

```text
Notification Worker
```

Por quê?

- domínio menos crítico;
- já é assíncrono;
- falha não compromete ledger;
- escala separadamente.

## Comparar

Antes:

```text
Modular Monolith
```

Depois:

```text
FinCore API
     |
   Kafka
     |
Notification Service
```

## Estudar

- network boundaries;
- deployment independence;
- service ownership;
- distributed tracing;
- failure modes;
- API contracts.

## Importante

Microservice não é apenas outro package.

Ele cria:

```text
rede
deploy
observabilidade
falhas
versionamento
infraestrutura
```

---

# FASE 24 — Event Sourcing experimental

> **Status:** Apêndice, fora do caminho júnior/pleno por enquanto. Texto original preservado.

## Objetivo

Aprender Event Sourcing sem comprometer todo o projeto original.

## Não reescrever tudo imediatamente

Criar branch ou módulo experimental.

## Conceito

Em vez de armazenar:

```text
Account.balance = 850
```

armazenar eventos:

```text
AccountCreated
MoneyDeposited +1000
TransferSent -200
RefundReceived +50
```

Estado:

```text
replay(events)
```

## Estudar

- event store;
- aggregate reconstruction;
- snapshots;
- event versioning;
- immutable history.

## Comparar

Ledger != Event Sourcing.

Eles possuem semelhanças conceituais, mas resolvem problemas diferentes.

## Critério de aprendizado

Ser capaz de explicar:

- quando usar;
- quando não usar;
- custo operacional;
- impacto na modelagem.

---

# FASE 25 — Kubernetes opcional

> **Status:** Apêndice, fora do caminho júnior/pleno por enquanto. Texto original preservado. Ver o Experimento K para a versão enxuta.

## Objetivo

Aprender orquestração depois que containers, deploy e observabilidade já forem compreendidos.

## Estudar

- Pod;
- Deployment;
- Service;
- ConfigMap;
- Secret;
- readiness;
- liveness;
- HPA;
- rolling update.

## Regra

Não migrar para Kubernetes apenas por currículo.

Comparar com ECS/Fargate.

Pergunta:

> Qual problema Kubernetes resolve que o deployment atual não resolve?

---

# FASE 26 — Reliability / SRE

> **Status:** Apêndice, fora do caminho júnior/pleno por enquanto. Texto original preservado.

## Objetivo

Tratar o FinCore como sistema de produção.

## Definir SLI

Exemplos:

```text
latência de transferência
taxa de sucesso
disponibilidade
tempo de processamento de eventos
```

## Definir SLO

Exemplo:

```text
99.9% das transferências concluídas corretamente
```

## Estudar

- SLI;
- SLO;
- SLA;
- error budget;
- incident response;
- alerting;
- postmortem;
- capacity planning.

## Simulações

### Incidente 1

PostgreSQL lento.

### Incidente 2

Broker indisponível.

### Incidente 3

Notification worker acumulando lag.

### Incidente 4

RDS connection pool esgotado.

### Incidente 5

latência p99 explodindo.

Escrever postmortem de cada experimento.

---

# 11. Estratégia de testes

Testes são parte do design, não etapa final.

## Pirâmide desejada

### Unit tests

Para:

- regras de domínio;
- validações;
- cálculos;
- políticas.

### Integration tests

Para:

- PostgreSQL;
- repositories;
- transactions;
- locking.

### API tests

Para:

- contratos HTTP;
- validação;
- segurança.

### Messaging tests

Para:

- producer;
- consumer;
- idempotência;
- retries.

### E2E

Poucos, cobrindo jornadas críticas.

---

# 12. Testcontainers

Utilizar Testcontainers em testes que dependem de comportamento real do PostgreSQL.

Evitar depender de H2 para validar comportamento específico de banco.

Cenários:

```text
PostgreSQLContainer
KafkaContainer
RedisContainer
```

quando cada tecnologia entrar.

---

# 13. Experimentos obrigatórios

Não apenas escrever código.

## Experimento A — rollback

Falhar no meio de uma transferência.

## Experimento B — concorrência

100 operações simultâneas.

## Experimento C — duplicate request

Repetir mesma Idempotency-Key.

## Experimento D — broker offline

Finalizar transferência com broker indisponível.

## Experimento E — consumer crash

Matar worker durante processamento.

## Experimento F — poison message

Mensagem inválida repetidamente.

## Experimento G — webhook timeout

Endpoint externo demora 30 segundos.

## Experimento H — Redis offline

Sistema financeiro deve continuar correto?

## Experimento I — PostgreSQL lento

Identificar via traces.

## Experimento J — load test

Medir:

```text
p50
p95
p99
throughput
errors
```

---

# 14. Ferramentas opcionais para load testing

Opções:

- k6;
- Gatling;
- JMeter.

Recomendação:

k6 para começar.

---

# 15. ADR — Architecture Decision Records

Para cada decisão relevante:

```markdown
# ADR-00X — Título

## Contexto

Qual problema temos?

## Alternativas

### A
...

### B
...

### C
...

## Decisão

...

## Motivos

...

## Consequências

### Positivas
...

### Negativas
...

## Quando revisar esta decisão?

...
```

---

# 16. Perguntas permanentes de System Design

Antes de implementar algo relevante, responder:

1. Qual problema estou resolvendo?
2. Qual é o requisito funcional?
3. Qual é o requisito não funcional?
4. Preciso de consistência forte?
5. Posso aceitar consistência eventual?
6. Preciso persistir?
7. Preciso processar assíncrono?
8. O que acontece se falhar?
9. O que acontece se executar duas vezes?
10. O que acontece sob concorrência?
11. Como vou observar isso em produção?
12. Como vou testar?
13. Como essa solução escala?
14. O que estou acoplando?
15. Qual a alternativa mais simples?

---

# 17. Checklist de segurança

Ao longo do projeto:

- [ ] não armazenar senha em texto puro;
- [ ] não versionar secrets;
- [ ] validar inputs;
- [ ] aplicar authorization;
- [ ] não expor stack trace;
- [ ] usar HTTPS em produção;
- [ ] proteger JWT secrets;
- [ ] verificar ownership;
- [ ] proteger webhooks com HMAC;
- [ ] pensar em replay attack;
- [ ] rate limiting;
- [ ] dependency scanning;
- [ ] principle of least privilege.

---

# 18. Checklist de banco

- [ ] migrations via Flyway;
- [ ] constraints no banco;
- [ ] índices apenas com justificativa;
- [ ] queries observadas;
- [ ] `EXPLAIN` quando necessário;
- [ ] transações pequenas;
- [ ] cuidado com N+1;
- [ ] cuidado com eager loading;
- [ ] considerar pagination;
- [ ] entender locking;
- [ ] backups em cloud.

---

# 19. Checklist JPA/Hibernate

Estudar na prática:

- entity lifecycle;
- persistence context;
- dirty checking;
- lazy loading;
- eager loading;
- N+1;
- fetch joins;
- cascades;
- orphan removal;
- optimistic locking;
- transactions.

Evitar:

```text
usar JPA sem entender SQL gerado
```

Sempre que algo parecer mágico:

```text
ligar SQL logging
observar query
entender banco
```

---

# 20. Definition of Done por fase

Uma fase só termina quando:

- [ ] funcionalidade funciona;
- [ ] testes passam;
- [ ] edge cases principais foram testados;
- [ ] decisões importantes foram discutidas;
- [ ] trade-offs são compreendidos;
- [ ] código foi revisado;
- [ ] documentação mínima foi atualizada;
- [ ] nenhum conceito central ficou como "funcionou mas não sei por quê";
- [ ] experimento da fase foi executado;
- [ ] não foram adicionadas features de fases futuras sem necessidade.

---

# 21. Sugestão de README público

Quando o projeto amadurecer, README principal pode mostrar:

```text
FinCore
```

seguido por:

- objetivo;
- arquitetura;
- stack;
- diagramas;
- como executar;
- decisões;
- testes;
- observabilidade;
- roadmap.

Este `FinCore-Project-Guide.md` pode permanecer como documento de estudo interno.

---

# 22. Diagrama evolutivo

## Início

```text
Angular
  |
REST
  |
FinCore
  |
PostgreSQL
```

## Intermediário

```text
Angular
  |
REST
  |
FinCore
  |
  +------ PostgreSQL
  |
  +------ Outbox
              |
            Kafka
              |
         Notification Worker
```

## Evolução

```text
                +--------------------+
                |      Angular       |
                +----------+---------+
                           |
                           v
                    +-------------+
                    | FinCore API |
                    +------+------+ 
                           |
             +-------------+-------------+
             |                           |
             v                           v
        PostgreSQL                    Redis
             |
             v
           Outbox
             |
             v
        Kafka/Redpanda
         /         \
        v           v
 Notification    Projection
   Worker          Worker
        |
        v
    Webhooks
```

---

# 23. Possíveis extensões futuras

Não fazem parte do caminho obrigatório:

- multi-currency;
- FX;
- fees;
- scheduled transfers;
- recurring payments;
- fraud detection;
- limits;
- account freeze;
- audit dashboard;
- admin portal;
- dispute;
- chargeback;
- settlement;
- reconciliation jobs;
- batch processing;
- event schema registry;
- Debezium;
- gRPC;
- GraphQL;
- feature flags;
- policy engine ABAC/RBAC;
- Open Policy Agent;
- service mesh.

---

# 24. O que NÃO fazer no começo

Não começar com:

```text
10 microservices
Kafka
Redis
Kubernetes
Terraform
CQRS
Event Sourcing
DDD completo
Hexagonal Architecture rígida
Service Mesh
gRPC
```

Isso elimina a oportunidade de entender por que essas ferramentas existem.

---

# 25. Sequência conceitual do aprendizado

O projeto deve ensinar aproximadamente nesta ordem:

```text
HTTP
  ↓
Persistência
  ↓
Regras de negócio
  ↓
Transações
  ↓
Ledger
  ↓
Concorrência
  ↓
Idempotência
  ↓
Segurança
  ↓
Containers
  ↓
Eventos
  ↓
Mensageria
  ↓
Resiliência
  ↓
Consistência eventual
  ↓
Observabilidade
  ↓
CI/CD
  ↓
Cloud
  ↓
Escala
  ↓
Arquitetura distribuída
  ↓
CQRS
  ↓
Event Sourcing
  ↓
SRE
```

---

# 26. Regra mais importante do FinCore

Se durante o projeto surgir a pergunta:

> "Posso adicionar tecnologia X?"

Responder primeiro:

> "Qual problema atual ela resolve?"

Se não houver uma resposta concreta:

> **não adicionar ainda.**

---

# 27. Primeiro passo

Começar exclusivamente pela **Fase 0**.

Prompt recomendado para iniciar com o Codex:

```text
Estamos iniciando o FinCore.

Leia FinCore-Project-Guide.md.

Estamos SOMENTE na Fase 0.

Stack definida:
- Java 25
- Spring Boot
- Maven
- PostgreSQL
- JPA/Hibernate

Quero que você atue como pair programmer e mentor.

Não implemente tudo automaticamente.

Primeiro:
1. proponha a configuração mínima do projeto;
2. explique quais dependências realmente precisamos agora;
3. explique a função de cada dependência;
4. mostre alternativas quando existirem;
5. recomende uma estrutura inicial simples;
6. diga quais conceitos devo entender antes de começar.

Não use tecnologias de fases futuras.
Não tome decisões arquiteturais silenciosamente.
```

---

# 28. Meta final

O objetivo final não é simplesmente dizer:

> "Construí um sistema com Spring, Kafka, Redis e AWS."

O objetivo é conseguir explicar:

- por que cada componente existe;
- qual problema resolve;
- qual alternativa foi rejeitada;
- qual trade-off foi aceito;
- como o sistema falha;
- como ele se recupera;
- como ele é testado;
- como é observado;
- como escala;
- como poderia evoluir.

Quando você conseguir defender essas decisões tecnicamente, o FinCore terá cumprido seu propósito.
