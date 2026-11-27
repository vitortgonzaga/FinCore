# 0002 — DTOs na API, sem expor entity JPA

- **Data:** 2026-11-01
- **Fase/aula:** Fase 1
- **Status:** aceita

**Contexto:** retornar a entity `Account` direto no controller acopla o JSON da API ao schema do banco e pode vazar campos internos.

**Decisão:** request e response são records próprios (`CreateAccountRequest`, `AccountResponse`); a entity fica só entre service e repository. Retornar a entity foi descartado.

**Consequência:** API e persistência evoluem separadas, ao custo de um mapeamento manual por endpoint. Vale também para `/transfers`.
