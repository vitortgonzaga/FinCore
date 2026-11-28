# 0005 — Onde mora o saldo

- **Data:** 2026-11-28
- **Fase/aula:** F2.2
- **Status:** aceita

**Contexto:** Hoje qualquer conta transfere qualquer valor: a Ana transfere R$ 150 sem ter nada e o Lucas recebe R$ 50 de um dinheiro que não existia. A regra "saldo suficiente" precisa de um lugar onde o saldo more.

**Decisão:** Coluna `balance` em `Account`, atualizada a cada transferência. Ficaram de fora o saldo derivado (`SUM` sobre `transfers`, B) e o ledger com saldo materializado (C, Fase 4).

**Consequência:** A leitura do saldo não cresce com o histórico e o depósito inicial não é problema. O risco é divergência: se algum caminho esquecer de atualizar o `balance`, o dinheiro some ou aparece sem ninguém ver. Para reduzir isso, só a transferência altera o saldo, e de forma transacional (tudo ou nada, atomicidade). Revisar quando precisarmos de histórico/auditoria do saldo, na Fase 4 (ledger).
