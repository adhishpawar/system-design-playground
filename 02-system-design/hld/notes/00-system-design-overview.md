# System design overview

Based on my summary of the YouTube video *Give Me 16 Minutes, I'll Give You 1000+ Hours of System Design Knowledge*, expanded with extra explanation and examples.

**Why it matters:** AI tools can write code quickly, but design decides whether an app survives real traffic and failures.

---

## 1. Every system starts with the same diagram

```mermaid
flowchart LR
    U[User] --> A[App server / API]
    A --> D[(Database)]
    A -.-> C[(Cache: Redis)]
    A -.-> S[(Search: Elasticsearch)]
    A -.-> Q[[Queue: Kafka]]
    Q -.-> W[Worker]
```

Start with the solid lines. Add a dotted part only when a problem needs it.

For any box, ask:
1. **How does it work?** What data goes in, where is it stored, what comes out?
2. **What if it dies?** Who notices, what stops working, how do we recover?

| If this dies | Effect | Common answer |
|---|---|---|
| App server | Requests fail | Several servers behind a load balancer |
| Database | No reads or writes | Replica with failover, backups |
| Cache | Database gets all the load | Replicate, limit requests to the database |
| Queue | Background work stops | Replicated brokers, retry or outbox |

The load balancer can fail too, so it needs a standby.

---

## 2. Reliable, scalable, maintainable

These come from the book *Designing Data-Intensive Applications*.

| Goal | Meaning | Ask | Tools |
|---|---|---|---|
| Reliable | Works correctly even when something fails | What if a part breaks? | Redundancy, retries, backups |
| Scalable | Copes with growth | What if traffic is 10 times higher? | More servers, caching, sharding |
| Maintainable | People can understand and change it | Can a new developer fix a bug safely? | Simple design, tests, monitoring |

Improving one often costs another. Sharding helps scale but makes the system harder to maintain.

---

## 3. Why systems break

| Cause | Examples | Protection |
|---|---|---|
| Hardware | Disk dies, server or network goes down | Redundancy, more than one zone |
| Software | Race condition, memory leak, subtle bug in plausible-looking code | Tests, review, timeouts |
| People | Wrong config, accidental delete | Staging, limited access, backups, easy undo |

Real incidents:
- **FAA, January 2023:** files in a database were deleted by mistake and flights were grounded.
- **CrowdStrike, July 2024:** a faulty update, sent widely at once, crashed millions of Windows machines.
- **AWS, October 2025:** a race condition in automated DNS management for DynamoDB spread into a large outage.

---

## 4. Ship without breaking production

| Practice | Meaning |
|---|---|
| Staging | A production-like place to test first |
| Gradual rollout | Release to 1%, then 10%, then everyone |
| Fast rollback | Return to the last good version in minutes |
| Monitoring | Logs (what happened), metrics (how much), alerts |

Feature flags turn a feature off without a new deploy. A database change must still work with the old code, or rollback fails.

---

## 5. Scale out, not up

| | Scale up (vertical) | Scale out (horizontal) |
|---|---|---|
| How | Bigger machine | More machines behind a load balancer |
| Good | Simple | Survives one machine dying, grows further |
| Bad | Has a limit, single point of failure | Needs coordination and stateless servers |

Scaling up is fine while it is enough. Database steps, added only as needed:

1. Indexes and better queries
2. Cache for frequent reads
3. Read replicas (a replica can be slightly behind)
4. Sharding (split data by a key; joins across shards are hard)

---

## 6. SQL or NoSQL? Count the joins

| | SQL (Postgres, MySQL) | NoSQL (MongoDB, DynamoDB) |
|---|---|---|
| Data shape | Related tables | Self-contained records |
| Joins | Strong | Limited, so data is often copied |
| Fits | Orders, payments, accounts | Catalogs, profiles, sessions |
| Scaling out | Takes more work | Usually built in |

Many NoSQL databases now support transactions too, so check the specific product.

---

## 7. Transactions: the ATM problem

The balance is 100. Two withdrawals of 80 run together. Both read 100, both approve, and 160 leaves the account.

| ACID | Meaning |
|---|---|
| Atomicity | All steps happen or none do |
| Consistency | Rules hold before and after |
| Isolation | Concurrent transactions don't corrupt each other |
| Durability | Committed data survives a crash |

A transaction alone may not stop this: it depends on the isolation level. Use one of these:

```sql
-- Check and update in one statement. Zero rows updated means refused.
UPDATE accounts SET balance = balance - 80 WHERE id = 1 AND balance >= 80;
```

- Lock the row: `SELECT ... FOR UPDATE`
- Optimistic locking with a version column

Use this care for money, tickets and stock, and test it with concurrent requests.

---

## 8. Indexes make reads fast

An index is like the index of a book: find the row without scanning everything.

- **Cost:** extra space and slower writes.
- **Index:** columns often used in `WHERE`, `JOIN` and `ORDER BY`.
- **Composite index:** order matters. `(user_id, created_at)` helps a search by `user_id`, but usually not by `created_at` alone.
- **Slow query:** run `EXPLAIN` and look for a full table scan.

---

## 9. LSM trees vs B-trees

| | B-tree | LSM tree |
|---|---|---|
| Used by | Postgres, SQLite | Cassandra |
| Writes | Update pages on disk | Collect in memory, flush as sorted files |
| Reads | Fast and predictable | May check several files |
| Best for | Read-heavy, general use | Write-heavy |
| Extra work | Page splits | Compaction (merging files) |

Both use a **write-ahead log**: record the change on disk first, so it can be replayed after a crash.

---

## 10. The right database for the question

| Question | Store | Example |
|---|---|---|
| "Find text like this" | Search engine | Elasticsearch |
| "How did this change over time?" | Time-series | InfluxDB |
| "Total across millions of rows" | Columnar | ClickHouse |
| "Get this key very fast" | In-memory | Redis |

The main database stays the source of truth. The others are copies that must be kept in sync.

---

## 11. How services talk

**Start with a monolith.** Split when parts need to scale separately or different teams need to own them.

| Need | Choice |
|---|---|
| Public API, easy to debug | REST with JSON |
| Fast calls between services | gRPC with Protocol Buffers |
| Work that can wait, traffic spikes | Queue such as Kafka |

- **Formats:** JSON is readable. Protocol Buffers and Avro are smaller and use a schema.
- **Compatibility:** old and new versions run together during a rollout. Add optional fields; don't rename or remove fields others use.
- **Calls:** set a timeout, retry with backoff, and make retried writes idempotent.

---

## Quick revision

1. User → API → database, then add parts for a reason.
2. Ask how it works and what if it dies.
3. Reliable, scalable, maintainable.
4. Hardware, software, people.
5. Staging, gradual rollout, rollback, monitoring.
6. Out beats up once one machine is not enough.
7. Many relationships: SQL.
8. Shared updates: transaction plus the right lock.
9. Index for reads, pay on writes.
10. B-tree for reads, LSM for writes.
11. Special database for a special question.
12. Monolith first; REST, gRPC or queue.

## Test yourself

- [ ] What happens in your diagram if the cache dies?
- [ ] Why can two withdrawals both succeed, and how do you stop it?
- [ ] When would you not add an index?
- [ ] Why does a database change make rollback harder?
- [ ] When would you split a monolith?
