# Decorator Pattern — Notification System

A Java implementation of the **Decorator Design Pattern** using a multi-channel notification system as the real-world
example.

---

## What is the Decorator Pattern?

> Add new behaviour to an object by wrapping it — without changing the original class or creating a subclass for every
> combination.

The Decorator pattern lets you stack features on top of a base object at runtime. Each wrapper (decorator) adds its own
behaviour and then delegates to the object it wraps.

---

## Project Structure

```
com.learn.patterns.decorator
│
├── Notifier.java               # Component interface
├── InAppNotifier.java          # ConcreteComponent — the base real object
│
├── NotifierDecorator.java      # BaseDecorator — abstract wrapper
│
├── EmailDecorator.java         # Concrete Decorator — adds Email channel
├── SMSDecorator.java           # Concrete Decorator — adds SMS channel
├── WhatsAppDecorator.java      # Concrete Decorator — adds WhatsApp channel
│
└── DecoratorPatternDemo.java   # Main class — shows stacking in action
```

---

## The 4 Core Players

| Role                    | Class                                                 | What it does                                                               |
|-------------------------|-------------------------------------------------------|----------------------------------------------------------------------------|
| **Component interface** | `Notifier`                                            | Contract — every notifier (real or wrapped) must have `send(message)`      |
| **ConcreteComponent**   | `InAppNotifier`                                       | The real base object — sends an in-app notification                        |
| **BaseDecorator**       | `NotifierDecorator`                                   | Abstract class holding a `Notifier` reference. Never instantiated directly |
| **ConcreteDecorators**  | `EmailDecorator`, `SMSDecorator`, `WhatsAppDecorator` | Each adds one extra channel, then delegates inward                         |

---

## How It Works

```
sneha.send("Server is down!")
        │
        └── WhatsAppDecorator.send()
                │  calls inner first
                └── SMSDecorator.send()
                        │  calls inner first
                        └── EmailDecorator.send()
                                │  calls inner first
                                └── InAppNotifier.send()   → prints "In-App: ..."
                                ← EmailDecorator adds     → prints "Email: ..."
                        ← SMSDecorator adds               → prints "SMS: ..."
                ← WhatsAppDecorator adds                  → prints "WhatsApp: ..."
```

The call goes inward to the real object first. Output bubbles back outward through each layer. This is why In-App always
prints first regardless of how many decorators are stacked.

---

## Stacking Syntax

```java
// Plain — no decorators
Notifier ravi = new InAppNotifier();

// One decorator
Notifier priya = new EmailDecorator(new InAppNotifier());

// Two decorators stacked
Notifier arjun = new SMSDecorator(
        new EmailDecorator(
                new InAppNotifier()));

// Three decorators stacked
Notifier sneha = new WhatsAppDecorator(
        new SMSDecorator(
                new EmailDecorator(
                        new InAppNotifier())));
```

All four variables are typed as `Notifier` — the caller never needs to know what is stacked inside.

---

## Expected Output

```
--- Ravi ---
In-App : Server is down!

--- Priya ---
In-App : Server is down!
Email : Server is down!

--- Arjun ---
In-App : Server is down!
Email : Server is down!
SMS : Server is down!

--- Sneha ---
In-App : Server is down!
Email : Server is down!
SMS : Server is down!
WhatsApp : Server is down!
```

---

## Why Not Inheritance?

With inheritance, every combination needs its own class:

```java
class InAppOnly extends InAppNotifier {
}

class InAppWithEmail extends InAppNotifier {
}

class InAppWithEmailAndSMS extends InAppNotifier {
}
// 3 channels → 7 subclasses
// 4 channels → 15 subclasses
// It grows as 2^n — unusable
```

With Decorator, 3 decorator classes give you every combination for free by stacking.

---

## How to Add a New Channel (e.g. Slack)

1. Create a new class extending `NotifierDecorator`
2. Override `send()` — call `notifier.send(message)` first, then add your channel
3. Use it in the demo — nothing else changes

```java
public class SlackDecorator extends NotifierDecorator {

    public SlackDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        notifier.send(message);
        System.out.println("Slack : " + message);
    }
}

// Usage:
Notifier user = new SlackDecorator(new WhatsAppDecorator(new InAppNotifier()));
user.

send("Build failed!");
```

`InAppNotifier`, `NotifierDecorator`, and all existing decorators are untouched. This is the Open/Closed Principle —
open for extension, closed for modification.

---

## Real-World Usage in Production

In a real app, the stack would be built dynamically from a user's saved preferences:

```java
public Notifier buildNotifier(UserPreferences prefs) {
    Notifier notifier = new InAppNotifier();
    if (prefs.hasEmail()) notifier = new EmailDecorator(notifier);
    if (prefs.hasSMS()) notifier = new SMSDecorator(notifier);
    if (prefs.hasWhatsApp()) notifier = new WhatsAppDecorator(notifier);
    return notifier;
}
```

No if/else inside the notifiers themselves. The stacking logic lives in one place and the decorators stay clean.

---

## Key Design Decisions

**Why is `NotifierDecorator` abstract?**
It should never be instantiated on its own — it has no useful behaviour. Making it abstract forces every concrete
decorator to provide its own `send()` implementation.

**Why `protected Notifier notifier` and not private?**
All concrete decorators (subclasses) need direct access to the wrapped object to
call `notifier.send(message)`. `protected` gives them access without exposing it publicly.

**Why call `notifier.send(message)` before adding your own output?**
This ensures the innermost object (InApp) always executes first. Output then accumulates outward layer by layer.
Reversing the order would reverse the output sequence.

**Why type all variables as `Notifier` and not `EmailDecorator`?**
Programming to the interface, not the implementation. The caller doesn't care what's stacked — it just calls `send()`.
This also makes the `buildNotifier()` method above possible.

---

## Pattern Comparison

|                       | Strategy                 | Observer                    | Decorator                  |
|-----------------------|--------------------------|-----------------------------|----------------------------|
| **Relationship**      | One-to-one               | One-to-many                 | One-to-one (but stackable) |
| **Purpose**           | Swap how something works | Broadcast a change          | Add behaviour by wrapping  |
| **Runtime?**          | Yes — swap strategy      | Yes — subscribe/unsubscribe | Yes — stack at runtime     |
| **Changes original?** | No                       | No                          | No                         |

---

## Related Patterns

- **Strategy** — also uses composition; difference is swapping one algorithm vs layering multiple behaviours
- **Chain of Responsibility** — similar chaining, but each handler decides whether to pass the call forward
- **Proxy** — also wraps an object, but controls access rather than adding behaviour