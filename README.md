# System Design Playground (Java + AI)

A place to learn system design and get good at **explaining and defending design decisions**.

| Folder | What you do there | Code? |
|---|---|---|
| [01-java](01-java/) | Concurrency, JVM, Spring internals | Yes |
| [02-design-patterns](02-design-patterns/) | SOLID, design patterns, LLD problems, PayX | Yes |
| [03-system-design](03-system-design/) | Learn concepts: databases, APIs, caching, messaging, resilience | No, notes |
| [04-ai-system-design](04-ai-system-design/) | RAG, agents, LLM gateway, evaluation | Optional |
| [05-design-practice](05-design-practice/) | Design real problems on paper and weigh trade-offs | No |

## How one topic flows

1. **Learn** it in `03` or `04`: a short note. *What is it, and why does it matter?*
2. **Apply** it in `05`: a design with a diagram and trade-offs. *Which would I choose here, and why?*
3. **Code** it in `01` or `02` only if it still feels unclear. *Can I build it?*

## Order of study

- [ ] Databases: indexes, transactions, isolation, locking, replication, sharding
- [ ] APIs: idempotency, pagination, versioning, authentication
- [ ] Java concurrency and JVM
- [ ] Spring Boot internals
- [ ] Caching and messaging
- [ ] Resilience
- [ ] Production skills: testing, observability, Docker, CI/CD, security
- [ ] AI systems

## Diagrams

The [archify](https://github.com/tt-a1i/archify) skill draws diagrams as standalone HTML files. In Claude Code, ask for example:

> Use archify to draw the payment flow and save it next to my design note.

It lives in `.claude/skills/` and is not committed. To install it on another machine:

```powershell
npx -y skills@latest add https://archify.si --skill archify --skill archify-pr --agent claude-code --copy --yes
```
