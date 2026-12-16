# Playground layout

**Intent:** learn and practise system design with Java and AI, and be able to explain and defend design decisions (2+ years of experience).

**Approaches considered**
- **By topic (picked):** notes and code for a topic are easy to find. Folders are renamed.
- By weekly study plan: good pacing, but code is hard to find later.
- Only add new folders: nothing breaks, but mislabelled folders stay.

**Decisions**
- `05` is design on paper, not code. PayX moved to `02-design-patterns/payx` because it is code.
- A sixth backend-engineering folder was dropped: without code it would repeat `03`.
- Java source is unchanged. Folders were moved with `git mv`.

**Non-goals:** fixing existing code, removing committed build output.

## Update 2026-12-16
LLD and HLD now sit together under `02-system-design/`, each with a dictionary and notes. This replaces `02-design-patterns`, `03-system-design` and `05-design-practice`; AI moved to `03-ai-system-design`.
