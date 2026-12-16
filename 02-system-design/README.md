# System design

| | HLD (High Level Design) | LLD (Low Level Design) |
|---|---|---|
| Question it answers | What are the big parts and how do they talk? | How is the code inside one part written? |
| Talks about | Servers, databases, caches, load balancers, queues, APIs | Classes, interfaces, methods, objects, patterns |
| Focus | Scale, speed, availability | Clean code that is easy to change and extend |
| Output | Architecture diagram | Class diagram and working code |
| Code? | No, draw and explain | Yes, Java |
| Who does it | Often led by senior engineers and architects | Every developer |
| Example words | Sharding, replication, CDN, Kafka, microservices | SOLID, Strategy, Singleton, interface |

- [LLD](lld/): [dictionary](lld/dictionary.md) · [what makes a good LLD](lld/notes/good-lld.md)
- [HLD](hld/): [dictionary](hld/dictionary.md) · [overview](hld/notes/00-system-design-overview.md)
