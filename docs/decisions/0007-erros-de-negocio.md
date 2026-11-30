# 0007 — Erros de negócio como exceções de domínio

- **Data:** 2026-11-30
- **Fase/aula:** F2.4
- **Status:** aceita

**Contexto:** `IllegalArgumentException` genérica vira `500` sem mensagem útil e se mistura com bugs de verdade no log. A regra "saldo insuficiente" não é bug: é o cliente que precisa corrigir.

**Decisão:** Exceções de domínio próprias (opção A), unchecked, cada uma mapeada em um `@ExceptionHandler` por feature que devolve `ProblemDetail`. Status: `400` requisição malformada ou tipo errado; `422` valor inválido (de campo ou de regra, ex.: saldo insuficiente); `404` recurso inexistente; `409` conflito de estado (ex.: conta inativa). Ficaram de fora exceções genéricas (B) e `Result` como retorno (C).

**Consequência:** O cliente recebe um erro claro e o `500` fica só para bug. Mais classes de exceção. A validação de campo de accounts passa de `400` para `422` (o formato `ProblemDetail` da ADR 0003 não muda); JSON malformado, campo desconhecido e tipo errado continuam `400`.
