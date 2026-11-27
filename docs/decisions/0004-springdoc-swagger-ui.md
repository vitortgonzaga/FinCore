# 0004 — Swagger UI com springdoc-openapi

- **Data:** 2026-10-29
- **Fase/aula:** Fase 1
- **Status:** aceita

**Contexto:** era preciso "ver a API funcionando" sem construir frontend agora (o Angular só entra no bloco de produção).

**Decisão:** `springdoc-openapi-starter-webmvc-ui` 3.1.1, que gera o OpenAPI a partir dos controllers e serve o Swagger UI. Ficaram de fora um frontend mínimo agora e só arquivos `.http`.

**Consequência:** documentação e teste manual de graça, sempre em sincronia com o código. Depende de o springdoc acompanhar as versões do Spring Boot: conferir compatibilidade a cada upgrade.
