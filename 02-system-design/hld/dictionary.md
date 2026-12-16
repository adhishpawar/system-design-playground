# HLD dictionary

One line per concept. If you can't explain a line with an example, write its note.

## Qualities
| Term | One line |
|---|---|
| Scalability | Handles more load by adding resources |
| Availability | Share of time the system answers |
| Reliability | Does the correct thing, even when parts fail |
| Latency | Time taken by one request |
| Throughput | Requests handled per unit of time |
| Consistency | Whether all readers see the same latest data |
| CAP theorem | During a network partition, choose consistency or availability |
| Vertical / horizontal scaling | A bigger machine / more machines |

## Traffic
| Term | One line |
|---|---|
| Load balancer | Spreads requests across servers |
| API gateway | Single entry point for auth, routing and limits |
| CDN | Serves content from servers near the user |
| Rate limiting | Caps how many requests a client may send |
| Stateless service | Keeps no user session in memory, so any server can answer |

## Data
| Term | One line |
|---|---|
| SQL / NoSQL | Related tables with strong transactions / other models, often easier to spread out |
| Index | Extra structure that makes reads faster and writes slower |
| Replication | Copies of the data on several machines |
| Sharding | Data split across machines by a key |
| Consistent hashing | Adds or removes a node while moving few keys |
| Cache | Fast store for data that is read often |
| Eventual consistency | Copies differ for a while, then agree |

## Communication
| Term | One line |
|---|---|
| REST / gRPC | Resources over HTTP / typed remote calls using Protocol Buffers |
| Message queue | Hands work to consumers to process later |
| Pub/sub | One event delivered to many subscribers |
| Kafka | A partitioned, replayable event log |
| WebSocket | A two-way connection kept open |

## Failure and design
| Term | One line |
|---|---|
| Timeout / retry | Stop waiting / try again, with backoff |
| Idempotency | Repeating a request has the same effect as doing it once |
| Circuit breaker | Stops calling a failing service for a while |
| Microservices | Small services deployed independently |
| Saga | A multi-service transaction with undo steps |
| Outbox | Saves an event with the data change, then publishes it |
| Observability | Logs, metrics and traces that show what is happening |

## Storage and operations
| Term | One line |
|---|---|
| ACID | Atomicity, consistency, isolation, durability |
| Isolation level | How much concurrent transactions can see of each other |
| Write-ahead log | Records a change on disk before applying it, for crash recovery |
| B-tree / LSM tree | Index structure favouring reads / writes |
| Columnar database | Stores data by column, for analytics |
| Monolith | One application deployed as one unit |
| Gradual rollout | Releasing to a few users first |
| Rollback | Returning to the last good version |
