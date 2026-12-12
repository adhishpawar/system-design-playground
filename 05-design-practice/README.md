# Design practice

Design on paper. No code. Try each one yourself for 45 minutes, then compare with references.

| Folder | What goes in it | Ideas to start with |
|---|---|---|
| [case-designs](case-designs/) | A system designed from requirements | Rate limiter, notification service, UPI-style payments, ledger |
| [decision-records](decision-records/) | Options compared and one picked | SQL vs NoSQL, Kafka vs RabbitMQ, saga vs two-phase commit |
| [teardowns](teardowns/) | Research on how a real system works | UPI flow, payment idempotency, Kafka storage |
| [failure-drills](failure-drills/) | What breaks and how you recover | Database primary dies, payment gateway times out |
| [redesigns](redesigns/) | Something you built, drawn and then scaled | PayX today, then PayX at 1,000 transactions per second |

Start from a file in [templates](templates/): copy it, then name it like `01-rate-limiter.md`.
