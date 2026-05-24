# Strategy Pattern - Billing System

# Problem
1. A Strategy interface  →  calculateDiscount(orderAmount, deliveryFee)

2. Four concrete strategies:
    - NoDiscountStrategy
    - SilverStrategy
    - GoldStrategy
    - ProStrategy

3. A BillingContext class  →  takes a strategy, has a generateBill() method

4. A selector  →  based on user's membership string ("silver", "gold" etc),
   pick and inject the right strategy

5. Test it with these 4 users:
    - Ravi    → no membership, order ₹400, delivery ₹50
    - Priya   → silver,        order ₹800, delivery ₹50
    - Arjun   → gold,          order ₹1200, delivery ₹50
    - Sneha   → pro,           order ₹2000, delivery ₹50

Each should print a clean bill showing:
- Order amount
- Discount applied
- Delivery fee (free or not)
- Final total

## Pattern Used
Strategy Pattern

## Why Strategy?
Different billing behaviors can change independently
without modifying existing billing logic.

## Learning
- Dependency Injection
- Loose Coupling
- Factory + Strategy combination