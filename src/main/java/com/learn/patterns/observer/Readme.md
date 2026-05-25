# Observer Pattern — Cricket Score App

A Java implementation of the **Observer Design Pattern** using a live cricket scoring system as the real-world example.
 
---

## What is the Observer Pattern?

> When one thing changes, automatically notify everyone who is watching — without the thing knowing who they are.

The Observer pattern defines a **one-to-many** relationship between objects. When the Subject (CricketMatch) changes its
state, all registered Observers (ScoreboardUI, CommentaryBox, etc.) are notified and updated automatically.
 
---

## Project Structure

```
com.learn.patterns.observer
│
├── MatchSubject.java            # Interface for the Subject
├── MatchObserver.java           # Interface for all Observers
│
├── CricketMatch.java            # Concrete Subject — manages observers and score
├── ScoreData.java               # Data object passed to observers on every update
├── MatchEvent.java              # Enum — BOUNDARY, WICKET, SINGLE, DOT
│
├── ScoreboardUI.java            # Observer 1 — displays live score
├── CommentaryBox.java           # Observer 2 — prints commentary
├── FantasyTracker.java          # Observer 3 — tracks fantasy points
├── PushNotificationService.java # Observer 4 — sends push only on WICKET
│
└── ObserverPatternDemo.java     # Main class — runs all test scenarios
```

 
---

## The 3 Core Players

| Role                   | Class                                                                        | What it does                                                 |
|------------------------|------------------------------------------------------------------------------|--------------------------------------------------------------|
| **Subject interface**  | `MatchSubject`                                                               | Contract for subscribe, unsubscribe, notify                  |
| **Concrete Subject**   | `CricketMatch`                                                               | Holds observer list, triggers notifications on score update  |
| **Observer interface** | `MatchObserver`                                                              | Contract — every observer must implement `update(ScoreData)` |
| **Concrete Observers** | `ScoreboardUI`, `CommentaryBox`, `FantasyTracker`, `PushNotificationService` | Each reacts independently to score changes                   |

 
---

## How It Works

```
match.updateScore(scoreData)
        │
        └──► notifyObservers()
                │
                ├──► scoreboardUI.update(scoreData)      → prints score
                ├──► commentaryBox.update(scoreData)     → prints commentary
                ├──► fantasyTracker.update(scoreData)    → calculates points
                └──► pushNotification.update(scoreData)  → fires only on WICKET
```

The `CricketMatch` does not know what observers do with the data. It just calls `update()` on all of them. Each observer
decides its own reaction.
 
---

## How to Add a New Observer

1. Create a new class implementing `MatchObserver`
2. Implement the `update(ScoreData scoreData)` method
3. Subscribe it in the demo — nothing else changes

```java
public class TwitterFeed implements MatchObserver {
    @Override
    public void update(ScoreData scoreData) {
        if (scoreData.getLastEvent() == MatchEvent.BOUNDARY) {
            System.out.println("Twitter: FOUR! Score: "
                    + scoreData.getRuns() + "/" + scoreData.getWickets());
        }
    }
}

// In demo:
match.

subscribe(new TwitterFeed());
```

The `CricketMatch` class is never touched. This is the Open/Closed Principle in action.
 
---

## Pattern Comparison

|                  | Strategy Pattern           | Observer Pattern                        |
|------------------|----------------------------|-----------------------------------------|
| **Relationship** | One-to-one                 | One-to-many                             |
| **Purpose**      | Swap how something works   | Broadcast that something happened       |
| **Example**      | Payment method             | Score update notification               |
| **Coupling**     | Context knows one strategy | Subject knows zero observers personally |

 
---

## Related Patterns

- **Strategy** — also uses composition; difference is one algorithm vs many listeners
- **Event Bus / Pub-Sub** — Observer at a larger scale, with a central broker in between
- **Mediator** — reduces direct communication between objects, similar loose coupling goal
 