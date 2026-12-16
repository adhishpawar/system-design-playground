# LLD dictionary

One line per concept. If you can't explain a line with an example, open its note.

## Basics
| Term | One line |
|---|---|
| Class / Object | A blueprint / one instance of it |
| Encapsulation | Keep data private and change it only through methods |
| Abstraction | Show what something does, hide how |
| Inheritance | A child class is a kind of its parent (IS-A) |
| Polymorphism | One call, different behaviour depending on the object |
| Interface | A contract of methods a class promises to provide |
| Abstract class | A partly built base class that shares state or code |
| Composition over inheritance | Build behaviour from parts instead of deep hierarchies |
| Cohesion | How closely the things inside a class belong together; aim high |
| Coupling | How much one class depends on another; aim low |

## Relationships
| Term | One line |
|---|---|
| Dependency | Uses another class briefly, such as a parameter |
| Association | Holds a reference to another object |
| Aggregation | Has parts that can live without it (team and players) |
| Composition | Owns parts that die with it (house and rooms) |

## Principles
| Term | One line |
|---|---|
| SRP | A class has one reason to change |
| OCP | Add behaviour without editing working code |
| LSP | A child works anywhere its parent is expected |
| ISP | Don't force a class to implement methods it doesn't use |
| DIP | Depend on interfaces, not concrete classes |
| DRY | Each rule is written in one place |
| KISS | Pick the simplest design that works |
| YAGNI | Don't build what nobody needs yet |

## Creational patterns
| Pattern | One line |
|---|---|
| Singleton | One shared instance |
| Factory Method | A method decides which class to create |
| Abstract Factory | Creates families of related objects |
| Builder | Builds a complex object step by step |
| Prototype | Creates an object by copying one |

## Structural patterns
| Pattern | One line |
|---|---|
| Adapter | Makes an incompatible interface fit |
| Decorator | Adds behaviour by wrapping an object |
| Facade | One simple entry point to a complex subsystem |
| Proxy | A stand-in that controls access to an object |
| Composite | Treats single items and groups the same way |
| Bridge | Lets abstraction and implementation vary separately |
| Flyweight | Shares common data to save memory |

## Behavioural patterns
| Pattern | One line |
|---|---|
| Strategy | Swaps algorithms at runtime |
| Observer | Notifies subscribers when something changes |
| Command | Wraps a request as an object |
| Chain of Responsibility | Passes a request along handlers until one deals with it or the chain ends |
| Template Method | Fixed steps, with some filled in by subclasses |
| State | Behaviour changes with the object's state |
| Iterator | Walks a collection without exposing its structure |
| Mediator | Objects talk through one hub |
