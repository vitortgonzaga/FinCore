# 0006 — Casas decimais do amount

- **Data:** 2026-11-28
- **Fase/aula:** F2.3
- **Status:** aceita

**Contexto:** Como o `amount` deve tratar casas decimais. Um valor como `0.001` passa na validação "maior que zero", mas a coluna `NUMERIC(19,2)` arredonda para `0.00` e o `CHECK (amount > 0)` estoura no banco. Arredondar em silêncio seria uma decisão sobre dinheiro que o cliente não vê.

**Decisão:** Erro claro: o `amount` deve ter no máximo duas casas decimais, e a regra mora no domínio (`Transfer`). Ficaram de fora arredondar com `HALF_EVEN` (B) e guardar em centavos como `long` (C).

**Consequência:** O cliente recebe o erro e precisa corrigir o valor, mas é mais seguro: ninguém ganha ou perde fração sem saber, e o banco nunca recebe um valor que ele teria que arredondar. A transformação do erro em `400` fica para a F2.4.
