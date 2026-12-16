# What makes a good LLD

| Sign | Meaning | Ask yourself | Warning sign | Usual fix |
|---|---|---|---|---|
| Readable | The code explains itself | Can someone new follow it without me? | Names like `Manager2`, very long methods | Clear names, small methods |
| Extensible | New features are added, not patched in | Can I add one without editing working classes? | A `switch` on type that keeps growing | Interface plus Strategy or Factory (OCP) |
| Maintainable | A change stays in one place | Does one bug fix touch one class? | The same rule copied in several classes | One job per class (SRP) |
| Testable | Each part can be tested alone | Can I test it without a real database or network? | `new DbConnection()` inside business logic | Inject dependencies through interfaces (DIP) |
| Reusable | Another part can use it as is | Can I use it without copying? | A class tied to one screen or one flow | Low coupling, composition |

## Example from the parking lot

`PricingService` receives a `PricingStrategy`. Changing from hourly to daily pricing means passing a different object in `Main`.

- **Extensible:** a weekend price is a new class.
- **Testable:** a test can pass a fake strategy.

## Don't overdo it

A pattern with only one implementation and no expected second one makes code harder to read. Add the interface when a change is likely.
