# 0003 — Erros no formato Problem Details (RFC 9457)

- **Data:** 2026-10-29
- **Fase/aula:** Fase 1
- **Status:** aceita

**Contexto:** cada erro (404, validação, JSON malformado, id inválido) voltava num formato diferente, ou sem body, e o cliente não tinha como tratar de forma única.

**Decisão:** todo erro da API volta como `ProblemDetail` do Spring (`type`, `title`, `status`, `detail`), com a extensão `errors` (lista de campo + mensagem) para validação. Um formato JSON próprio foi descartado.

**Consequência:** um contrato de erro padrão e documentado. Hoje o handler é `AccountExceptionHandler`; quando surgirem erros de transfer, decidir entre handler global ou um por feature (aula F2.4).
