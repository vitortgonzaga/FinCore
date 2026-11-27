# 0001 — `application.properties` em vez de YAML

- **Data:** 2026-09-13
- **Fase/aula:** Fase 0
- **Status:** aceita

**Contexto:** o Spring aceita configuração em `.properties` ou `.yml`, e misturar os dois deixa difícil saber qual valor vale.

**Decisão:** usar `application.properties` (e `application-<profile>.properties`) em todo o projeto. YAML ficou de fora: mais enxuto para árvores grandes, mas sensível a indentação.

**Consequência:** uma linha por chave, fácil de buscar e de sobrescrever por variável de ambiente. Revisar se a configuração ficar grande e aninhada a ponto de o YAML ler melhor.
