# 🍕 Zomato — Low Level Design in Java

A command-line food delivery system built in Java, modeled after Zomato. This project is an educational deep dive into **object-oriented design** and **design patterns**, demonstrating how a real-world system like Zomato can be cleanly architected from the ground up.

---

## 📌 Project Overview

This is not a full-stack app — it's a focused exercise in **software design**. The goal is to show how core food delivery workflows (browsing hotels, adding items to a cart, placing orders, making payments, tracking order status) can be implemented with clean, extensible, and maintainable code.

Every design decision in this project mirrors what you'd encounter in a real production system or an LLD interview.

---

## 📁 Folder Structure

```
zomato/
├── factory/
│   ├── OrderFactory.java        # Centralizes order creation logic
│   └── OrderType.java           # Enum defining order types (DELIVERY, PICKUP)
│
├── managers/
│   ├── HotelManager.java        # Manages hotel registration and lookup
│   └── OrderManager.java        # Handles order lifecycle and tracking
│
├── models/
│   ├── Cart.java                # Holds items before checkout
│   ├── DeliveryOrder.java       # Order subtype for delivery
│   ├── Hotel.java               # Hotel entity with menu
│   ├── Item.java                # Menu item with name and price
│   ├── Order.java               # Base order class
│   ├── PickupOrder.java         # Order subtype for pickup
│   └── User.java                # Customer entity
│
├── strategy/
│   ├── PaymentStrategy.java     # Payment interface
│   ├── CreditCardPayment.java   # Credit card implementation
│   └── UpiPayment.java          # UPI implementation
│
└── Main.java                    # Entry point — demo flow
```

---

## 🎨 Design Patterns Used

### 🏭 Factory Pattern
**Files:** `OrderFactory.java`, `OrderType.java`

Order creation is centralized in `OrderFactory`. Depending on the `OrderType` passed in (`DELIVERY` or `PICKUP`), the factory returns the correct order subtype. This eliminates scattered `new` calls and makes adding new order types effortless.

```java
Order order = OrderFactory.createOrder(OrderType.DELIVERY, cart, user);
```

---

### 💳 Strategy Pattern
**Files:** `PaymentStrategy.java`, `CreditCardPayment.java`, `UpiPayment.java`

Payment behavior is defined as an interface and swapped at runtime. Whether the user pays by UPI or Credit Card, the checkout flow doesn't change — only the strategy does. Adding a new payment method (e.g. Wallet) requires writing one new class and nothing else.

```java
PaymentStrategy payment = new UpiPayment();
payment.pay(order.getTotalAmount());
```

---

### 🔄 State Pattern
**Concept applied to:** `Order` lifecycle

An order transitions through multiple states — `PLACED → CONFIRMED → OUT_FOR_DELIVERY → DELIVERED`. Rather than managing this with if-else chains, each state encapsulates its own valid transitions, keeping the logic clean and extensible.

---

### 📢 Observer Pattern
**Concept applied to:** Order status notifications

When an order's status changes, relevant parties (the user, the hotel) are notified automatically. This is handled via an observer chain — no tight coupling between the order and the notification logic.

---

## ▶️ How to Run

### Prerequisites
- Java 11+
- Any IDE (IntelliJ recommended) or terminal

### Steps

```bash
# Clone the repository
git clone https://github.com/your-username/zomato-lld.git
cd zomato-lld

# Compile
javac -d out src/**/*.java src/Main.java

# Run
java -cp out Main
```

Or simply open the project in IntelliJ and run `Main.java` directly.

---

## 🚀 Future Improvements

- [ ] Add a `WalletPayment` strategy
- [ ] Implement a `CANCELLED` order state with rollback logic
- [ ] Introduce a `Facade` to expose a unified API over all managers
- [ ] Add a rating system for hotels and delivery agents
- [ ] Persist data with a simple file-based or in-memory store

---

## 🤝 Contributing

PRs are welcome! If you want to extend this with a new pattern, a new feature, or a better implementation — go for it.

1. Fork the repo
2. Create a feature branch (`git checkout -b feature/wallet-payment`)
3. Commit your changes
4. Open a pull request

---


> Built as an LLD learning project. If this helped you prep for interviews or understand design patterns better, drop a ⭐ on the repo!