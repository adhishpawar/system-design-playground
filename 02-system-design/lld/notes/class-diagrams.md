# How to read a class diagram

## A class box

| Part | Holds |
|---|---|
| Top | Class name, plus `<<interface>>` or `<<abstract>>` |
| Middle | Fields |
| Bottom | Methods |

| Symbol | Meaning |
|---|---|
| `+` | public |
| `-` | private |
| `#` | protected |
| `~` | package |
| underlined | static |
| *italic* | abstract |

## Arrows

| Name | Drawn as | Mermaid | Read it as | In Java |
|---|---|---|---|---|
| Inheritance | solid line, hollow triangle | `Parent <\|-- Child` | Child **is a** Parent | `extends` |
| Realization | dashed line, hollow triangle | `Interface <\|.. Class` | Class **promises** the interface | `implements` |
| Association | solid line, open arrow | `A --> B` | A **knows** B | a field |
| Aggregation | hollow diamond | `Team o-- Player` | has, but the part lives on its own | field passed in |
| Composition | filled diamond | `House *-- Room` | owns, the part dies with it | created and held inside |
| Dependency | dashed line, open arrow | `A ..> B` | A **uses** B briefly | parameter or local variable |

The triangle points to the parent. The diamond sits on the owner.

## Numbers on the lines (multiplicity)

| Label | Meaning |
|---|---|
| `1` | exactly one |
| `0..1` | none or one |
| `*` | any number |
| `1..*` | at least one |

## Your parking lot

GitHub draws this block as a diagram.

```mermaid
classDiagram
    class Vehicle {
        <<interface>>
        +getVehicleNumber() String
        +getVehicleType() String
    }
    class PricingStrategy {
        <<interface>>
        +calculate(hours) double
    }
    class ParkingLotService {
        +parkVehicle(vehicle) String
        +exitVehicle(ticketId) double
    }
    class PricingService {
        +calculateFee(hours) double
    }
    class ParkingRepository {
        +save(ticket)
        +find(ticketId) Ticket
        +remove(ticketId)
    }
    Vehicle <|.. Car
    Vehicle <|.. Bike
    Vehicle <|.. Truck
    PricingStrategy <|.. HourlyPricing
    PricingStrategy <|.. DailyPricing
    ParkingLotService o-- ParkingRepository
    ParkingLotService o-- PricingService
    PricingService o-- PricingStrategy
    ParkingRepository "1" o-- "*" Ticket
    ParkingLotService ..> Ticket : creates
    Ticket --> "1" Vehicle
```

## Reading order

1. Find the interfaces. They show what can vary.
2. Follow the triangles to see the implementations.
3. Follow the diamonds to see who holds what.
4. Trace one action, such as `parkVehicle`, across the classes.

## Practice

See [food ordering](../problems/food-ordering/README.md) for the arrows used in one diagram, with the mistakes to avoid.
