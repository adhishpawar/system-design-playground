# System Design Playground (Java + AI)

A place to learn system design and get good at **explaining and defending design decisions**.

| Folder | What you do there | Code? |
|---|---|---|
| [01-java](01-java/) | Concurrency, JVM, Spring internals | Yes |
| [02-system-design/lld](02-system-design/lld/) | Classes, SOLID, patterns, LLD problems | Yes |
| [02-system-design/hld](02-system-design/hld/) | Services, data, scale; designs on paper | No |
| [03-ai-system-design](03-ai-system-design/) | RAG, agents, LLM gateway, evaluation | Optional |

Start with [LLD vs HLD](02-system-design/).

## Revise, practise, maintain

- **Revise:** read the `dictionary.md` in `lld` or `hld`. Open a note only for a line you can't explain.
- **Practise:** LLD in `lld/problems/` with code, HLD in `hld/practice/` on paper.
- **Maintain:** each topic has one home. Add the note, its dictionary line and update the tracker.

## Diagrams

The [archify](https://github.com/tt-a1i/archify) skill draws diagrams as standalone HTML files. In Claude Code, ask for example:

> Use archify to draw the payment flow and save it next to my design note.

It lives in `.claude/skills/` and is not committed. To install it on another machine:

```powershell
npx -y skills@latest add https://archify.si --skill archify --skill archify-pr --agent claude-code --copy --yes
```
