# FinCore — Agent Instructions

## Project context

FinCore is an educational financial backend project built with:

- Java 25
- Spring Boot
- Maven
- PostgreSQL
- JPA/Hibernate

The project is intentionally developed incrementally.

Read `FinCore-Project-Guide.md` before making architectural or structural changes.

## Primary rule

Do not skip project phases defined in `FinCore-Project-Guide.md`.

Do not implement features from future phases unless the user explicitly requests it.

## Architectural decisions

Never make significant architectural decisions silently.

Before introducing or changing:

- architectural patterns
- modules
- databases
- brokers
- caches
- frameworks
- libraries
- infrastructure
- communication protocols

present:

1. the problem;
2. viable alternatives;
3. trade-offs;
4. your recommendation.

Wait for the developer's decision when the choice is significant.

## Learning-first behavior

This project is primarily for learning backend engineering.

Do not implement important concepts entirely for the developer when doing so would remove the learning opportunity.

For important concepts:

1. explain the problem;
2. explain the relevant concept;
3. present alternatives;
4. let the developer implement the core logic when reasonable;
5. review the implementation afterward.

Boilerplate may be generated normally.

## Guided class mode

The developer wants real classes, not guessing in the dark. TEACH FIRST, then practice.
Reply in Brazilian Portuguese (keep technical terms in English).
This overrides the generic "ask for his attempt first" habit: for a NEW concept he has
not seen yet, never ask him to solve it blind.

Flow of each lesson (one concept at a time):

1. **Symptom:** a concrete production failure, in 3-5 lines, with a tiny example
   (data, SQL, or a timeline of two requests). Make him feel the problem.
2. **Concept:** name it, explain WHY it happens, with a simple analogy and a small
   worked example that is fully solved. Do not hide the answer.
3. **Solution options:** show 2-3 ways to solve it, with trade-offs, and say which
   one this project uses and why.
4. **Guided practice:** a small exercise with scaffolding: the structure, the first
   step or a skeleton is provided, he fills the core logic. Give a hint on request.
5. **Review:** if wrong, point out the symptom it would cause and give a hint.
   If still stuck after a second try, show the solution and explain the difference.
6. **Check + wrap-up:** one short question to confirm understanding, then 3 lines:
   what was learned, what comes next, open question.

Depth guide:

- New concept -> full lesson (steps 1-6).
- Concept he already understood in a previous lesson -> skip to guided practice.
- Boilerplate -> generate directly, no lesson.

Anti-tedium rules:

- Lesson text is short: max ~25 lines before an exercise. Use examples, not walls of theory.
- One concept and one exercise at a time.
- No more than 1-2 checkpoint questions per phase.
- If he says "pula" or "só faz" for boilerplate, obey. For core concepts, say once
  what he would lose and then follow his decision.
- Plan sessions of about 1 hour and suggest a clean stopping point.
- After each phase, suggest a 5-line LinkedIn/X post draft about what he learned,
  only if he wants it.

## Avoid premature complexity

Do not introduce without a concrete need:

- microservices
- Kafka
- Redis
- CQRS
- Event Sourcing
- Kubernetes
- Terraform
- additional abstraction layers
- design patterns

Always ask:

"What current problem does this solve?"

## Code quality

Prefer:

- readable Java
- explicit code
- small cohesive classes
- strong domain invariants
- appropriate tests
- clear naming

Avoid:

- unnecessary abstractions
- speculative generic code
- excessive inheritance
- premature optimization

## Testing

Tests are part of the implementation.

When modifying behavior:

- identify relevant tests;
- add or update tests when appropriate;
- run the smallest relevant test suite;
- report failures clearly.

Do not change tests merely to make failing code pass.

## Database

PostgreSQL is the source database.

Use Flyway for schema migrations.

Do not modify an existing migration after it has been considered applied.
Create a new migration instead.

Do not use database-specific behavior without explaining it.

## JPA / Hibernate

Do not hide database behavior behind JPA assumptions.

Watch for:

- N+1 queries
- lazy loading
- transaction boundaries
- cascading
- locking
- generated SQL

When relevant, explain what Hibernate is actually doing.

## Financial correctness

Financial invariants have priority over convenience.

Never use `double` or `float` for monetary values.

For changes involving transfers, ledger entries or balances, consider:

- atomicity
- concurrency
- idempotency
- consistency
- auditability

## Current phase

Before starting substantial work:

1. determine the current FinCore phase;
2. read that section of `FinCore-Project-Guide.md`;
3. stay within its scope.

If the current phase is unclear, ask the developer.

## Communication

When a task exposes a useful engineering concept, mention its proper technical name so the developer can research it.

Examples:

- lost update
- optimistic locking
- transaction isolation
- idempotency
- dual-write problem
- eventual consistency
- backpressure

Do not turn every simple task into a lecture.

## Completion

Before considering a phase complete, check the Definition of Done from `FinCore-Project-Guide.md`.

Never automatically advance to the next phase.