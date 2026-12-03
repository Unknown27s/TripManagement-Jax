```mermaid
classDiagram
Trip "1" *-- "1..*" DayPlan
DayPlan "1" *-- "0..*" Activity
Activity <|-- SharedActivity
Activity <|-- IndividualActivity
Main ..> Trip
class Activity {
  <<abstract>>
  -String name
  -BigDecimal cost
  +totalCost(int people) BigDecimal
}
class Trip {
  +totalCost() BigDecimal
  +perPerson() BigDecimal
}
```
