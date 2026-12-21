# Food ordering (class relationships practice)

Practice for association, aggregation, composition, dependency and multiplicity.

## Problem

- A **Customer** places many **Orders**. An order belongs to one customer.
- An **Order** is placed at one **Restaurant** and has one or more **OrderItems**. Deleting the order deletes its items.
- Each **OrderItem** refers to one **MenuItem** and has a quantity.
- A **Restaurant** has many **MenuItems**. A MenuItem exists on its own and can appear in many orders.
- An Order is paid through a **PaymentService**, used only inside `pay()`.

## Class diagram

```mermaid
classDiagram
    class Customer {
        -name String
        +placeOrder(restaurant) Order
    }
    class Restaurant {
        -name String
        +addToMenu(item)
        +serves(item) boolean
    }
    class MenuItem {
        -name String
        -price double
    }
    class Order {
        -paid boolean
        +addItem(menuItem, quantity)
        +total() double
        +pay(paymentService)
    }
    class OrderItem {
        -quantity int
        +subtotal() double
    }
    class PaymentService {
        <<interface>>
        +charge(payer, amount)
    }
    Customer "1" --> "*" Order : places
    Order "*" --> "1" Restaurant : placed at
    Restaurant "1" o-- "*" MenuItem : has
    Order "1" *-- "1..*" OrderItem : contains
    OrderItem "*" --> "1" MenuItem : refers to
    Order ..> PaymentService : uses in pay()
```

## Relationships in the code

| Relationship | Type | In the code |
|---|---|---|
| Customer to Order, `1` to `*` | Association | `Customer` has a `List<Order>`, `Order` keeps its `Customer` |
| Order to Restaurant, `*` to `1` | Association | `Order` has a `Restaurant` field |
| Restaurant to MenuItem, `1` to `*` | Aggregation | Items are created outside and passed to `addToMenu` |
| Order to OrderItem, `1` to `1..*` | Composition | `Order.addItem` calls `new OrderItem(...)`. The constructor is package-private |
| OrderItem to MenuItem, `*` to `1` | Association | `OrderItem` holds a `MenuItem` and the quantity |
| Order to PaymentService | Dependency | Only a parameter of `pay(...)`, never stored |

## Mistakes I made first

- `Order` to `OrderItem` is composition, not plain "knows": items die with the order.
- `MenuItem` does not know its `OrderItem`s. `OrderItem` refers to `MenuItem`.
- Quantity belongs in `OrderItem`, not `MenuItem`, because it differs per order.

## Check yourself

- Why is the `OrderItem` constructor package-private?
- Why return `List.copyOf(items)`?
- What changes if `Order` stores a `PaymentService` field?
- To allow several restaurants in one order, which field moves?

## Run

```powershell
javac -d out src/org/example/*.java
java -cp out org.example.Main
```

Expected: `Asha paid 560.0`, then `Paid: true, orders for customer: 1`, then `Rejected: Burger is not on Pizza Place's menu`.
