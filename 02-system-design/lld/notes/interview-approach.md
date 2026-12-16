# LLD interview: what is checked and how to solve

## What they check

| They check | Meaning | How to show it |
|---|---|---|
| Requirement clarity | Did you ask before coding? | Ask, then repeat the scope back |
| Modelling | Right classes, connected properly? | List entities, draw the class diagram |
| OOP and SOLID | One job per class, good interfaces? | Keep data private, depend on interfaces |
| Design patterns | Right pattern where it fits, none forced? | Name the problem first, then the pattern |
| Working code | Does it run? | Write a `main` that walks one full flow |
| Extensibility | "Now add X": is it easy? | Put an interface where change is likely |
| Communication | Can you explain why? | Say what you chose, what you rejected, and the cost |

## Solving steps (about 60 minutes)

The times are a guide. Ask how long you have.

| # | Step | Time | Output |
|---|---|---|---|
| 1 | Clarify requirements | 5 min | 4 to 6 features, and what is out of scope |
| 2 | Find entities | 5 min | Nouns become classes, verbs become methods |
| 3 | Relationships and class diagram | 10 min | Who owns what, who uses what |
| 4 | Choose patterns | 5 min | Only where something varies |
| 5 | Code | 25 min | Models, interfaces, services, `main` |
| 6 | Run and check edge cases | 5 min | Happy path plus failures |
| 7 | Extend and discuss | 5 min | Handle "now add X", explain trade-offs |

### Questions to ask (step 1)

- Who uses it, and what are the main actions?
- Which types exist (vehicles, users, payments)? Will more be added?
- Which rules can change (pricing, allocation)?
- Can two users act at the same time?
- Is in-memory storage fine?

### Picking a pattern (step 4)

| If you hear | Think |
|---|---|
| "Different ways to calculate" | Strategy |
| "Behaviour depends on status" | State |
| "Notify when something happens" | Observer |
| "Create a type based on input" | Factory |
| "Many optional fields" | Builder |
| "A series of checks" | Chain of Responsibility |

## Practice example: parking lot

| Question | Look at your code |
|---|---|
| "Add weekend pricing" | Easy: a new `PricingStrategy` |
| "Two cars enter at once" | `ParkingRepository` uses a `HashMap`, which is not thread-safe |
| "Store tickets in a database" | `ParkingLotService` depends on a concrete class. Add an interface |
| "Wrong ticket ID" | `find` returns `null` and `exitVehicle` fails. Handle it |
| "Lot is full" | There are no parking spots yet. Add them |

## Common mistakes

- Coding before asking anything
- One large class that does everything
- Forcing a pattern to look clever
- Staying silent while thinking
- Never running the code

## Say it like this

> "I'm using Strategy for pricing because the rule is likely to change. The cost is one more interface and class."
