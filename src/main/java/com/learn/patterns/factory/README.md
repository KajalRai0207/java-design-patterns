# Factory Method Pattern — Document Export System

A Java implementation of the **Factory Method Design Pattern** using a document export system as the real-world example.

---

## What is the Factory Method Pattern?

> Don't call `new` directly. Let a method decide what object to create.

The Factory Method pattern defines an abstract method for creating an object, but lets subclasses decide which concrete
class to instantiate. The class that uses the object never needs to know what it actually got.

---

## Project Structure

```
com.learn.patterns.factory
│
├── DocumentExporter.java        # Product interface
│
├── PDFExporter.java             # Concrete Product — PDF format
├── WordExporter.java            # Concrete Product — Word format
├── HTMLExporter.java            # Concrete Product — HTML format
│
├── ExporterFactory.java         # Abstract Creator — factory method + export()
│
├── PDFExporterFactory.java      # Concrete Creator — returns PDFExporter
├── WordExporterFactory.java     # Concrete Creator — returns WordExporter
├── HTMLExporterFactory.java     # Concrete Creator — returns HTMLExporter
│
└── FactoryPatternDemo.java      # Main class — runs all three export scenarios
```

---

## The 4 Core Players

| Role                  | Class                                                              | What it does                                                                                   |
|-----------------------|--------------------------------------------------------------------|------------------------------------------------------------------------------------------------|
| **Product interface** | `DocumentExporter`                                                 | Contract — every exporter must implement `exportHeader()`, `exportContent()`, `exportFooter()` |
| **Concrete Products** | `PDFExporter`, `WordExporter`, `HTMLExporter`                      | The actual export logic for each format                                                        |
| **Abstract Creator**  | `ExporterFactory`                                                  | Declares the factory method. Owns the `export()` method that uses it                           |
| **Concrete Creators** | `PDFExporterFactory`, `WordExporterFactory`, `HTMLExporterFactory` | Each overrides the factory method to return its specific exporter                              |

---

## How It Works

```
exporterFactory.export("Hello, World!")
        │
        └── createExporter()             ← factory method — subclass decides what to return
                │
                └── PDFExporter (or Word, or HTML — depends on which factory you used)
                        │
                        ├── exportHeader()
                        ├── exportContent("Hello, World!")
                        └── exportFooter()
```

`ExporterFactory.export()` never changes. It always calls `createExporter()`, then calls header, content, footer in
order. The subclass decides what `createExporter()` returns — that is the entire pattern.

---

## The Factory Method

```java
// Abstract Creator
abstract class ExporterFactory {

    // factory method — subclass must implement this
    public abstract DocumentExporter createExporter();

    // uses the factory method — never knows which exporter it got
    void export(String content) {
        DocumentExporter exporter = createExporter();
        exporter.exportHeader();
        exporter.exportContent(content);
        exporter.exportFooter();
    }
}
```

---

## Expected Output

```
--- PDF Export ---
=== PDF Document ===
Content: Hello, World!
=== PDF Footer ===

--- Word Export ---
Opening Word document...
Hello, World!
Closing Word document.

--- HTML Export ---
<html><body>
<p>Hello, World!</p>
</body></html>
```

---

## Usage

```java
// Always typed as the abstract factory — never the concrete type
ExporterFactory factory = new PDFExporterFactory();
factory.

export("Hello, World!");

// Swap format by swapping the factory — nothing else changes
factory =new

WordExporterFactory();
factory.

export("Hello, World!");

factory =new

HTMLExporterFactory();
factory.

export("Hello, World!");
```

The demo never references `PDFExporter`, `WordExporter`, or `HTMLExporter` directly. It only talks to `ExporterFactory`.
This is the core rule of the pattern.

---

## How to Add a New Format (e.g. CSV)

1. Create `CSVExporter` implementing `DocumentExporter`
2. Create `CSVExporterFactory` extending `ExporterFactory`
3. Override `createExporter()` to return `new CSVExporter()`

```java
public class CSVExporter implements DocumentExporter {
    public void exportHeader() {
        System.out.println("field1,field2,field3");
    }

    public void exportContent(String c) {
        System.out.println(c);
    }

    public void exportFooter() {
        System.out.println("--- end of file ---");
    }
}

public class CSVExporterFactory extends ExporterFactory {
    public DocumentExporter createExporter() {
        return new CSVExporter();
    }
}
```

`ExporterFactory` and all existing exporters are untouched. Open/Closed Principle in action.

---

## Key Design Decisions

**Why is `ExporterFactory` abstract and not an interface?**
Because it owns the `export()` method — shared logic that all creators use. An interface cannot have implementation.
Abstract class is the right choice when you want to share behaviour while still forcing subclasses to implement one
method.

**Why does `export()` live in the creator and not the product?**
The creator orchestrates the steps (header → content → footer). The product only knows how to do each step. This
separation keeps each class focused on one responsibility.

**Why type variables as `ExporterFactory` and not `PDFExporterFactory`?**
Programming to the abstract type means the rest of the code never needs to change when you swap formats. A method that
accepts `ExporterFactory` works with PDF, Word, HTML, and any future format without modification.

**Why name the factory method `createExporter()` and not `exporter()`?**
The `create` prefix is a widely followed Java convention that signals "this method creates and returns a new object." It
distinguishes factory methods from getters at a glance.

---

## Pattern Comparison

|                       | Factory Method                   | Abstract Factory                                                   |
|-----------------------|----------------------------------|--------------------------------------------------------------------|
| **Creates**           | One product type                 | A whole family of related products                                 |
| **How**               | Subclass overrides one method    | A separate factory class per family                                |
| **Problem solved**    | Which class to instantiate?      | How to keep a family of objects consistent?                        |
| **Add a new variant** | One new subclass                 | One new ConcreteFactory class                                      |
| **This example**      | PDFExporterFactory → PDFExporter | Would be: ThemeFactory → Button + Checkbox + Dropdown all matching |

---

## Related Patterns

- **Abstract Factory** — extends this idea to create families of related objects instead of one type
- **Template Method** — similar structure; parent defines the skeleton, subclasses fill in the steps
- **Strategy** — also swaps behaviour, but the algorithm is injected at runtime, not baked into a subclass