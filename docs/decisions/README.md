# Decisões (ADRs)

Cada escolha relevante do FinCore vira um ADR (Architecture Decision Record) curto aqui. A ideia é que daqui a 6 meses dê pra responder "por que está assim?" sem depender de memória.

## Formato

Arquivo: `NNNN-titulo-em-kebab-case.md`, numeração sequencial com 4 dígitos (`0001`, `0002`...). Use o próximo número livre; nunca renumere nem apague um ADR.

```markdown
# NNNN — Título

- **Data:** AAAA-MM-DD
- **Fase/aula:** F2.2
- **Status:** aceita | substituída por NNNN

**Contexto:** qual problema ou sintoma levou à decisão (1 a 3 linhas).

**Decisão:** o que foi escolhido e qual alternativa ficou de fora (1 a 3 linhas).

**Consequência:** o que fica mais fácil, o que fica mais difícil, e quando revisar (1 a 3 linhas).
```

Mudou de ideia? Crie um ADR novo e marque o antigo como `substituída por NNNN`.

Para decisões grandes (ledger, broker), a versão longa está na seção 15 do `FinCore-Project-Guide.md`.

## Índice

| Nº | Decisão | Fase |
|---|---|---|
| [0001](0001-application-properties-over-yaml.md) | `application.properties` em vez de YAML | 0 |
| [0002](0002-dtos-instead-of-exposing-entities.md) | DTOs na API, sem expor entity JPA | 1 |
| [0003](0003-problem-details-for-errors.md) | Erros no formato Problem Details (RFC 9457) | 1 |
| [0004](0004-springdoc-swagger-ui.md) | Swagger UI com springdoc-openapi | 1 |
| [0005](0005-onde-mora-o-saldo.md) | Saldo em coluna `balance` na `Account` | 2 |
| [0006](0006-casas-decimais-do-amount.md) | `amount` com no máximo 2 casas decimais (rejeitar, não arredondar) | 2 |
| [0007](0007-erros-de-negocio.md) | Erros de negócio como exceções de domínio, com mapa de status | 2 |
