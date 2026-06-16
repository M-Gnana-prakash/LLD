# 📐 Low-Level Design (LLD) — SOLID Principles in Java

A hands-on Java repository that demonstrates each of the **SOLID** design principles with clear **violation** and **correct-implementation** examples side by side. Ideal for interview preparation and building a strong OOP foundation.

---

## 📁 Project Structure

```
LLD/
├── src/
│   ├── Main.java
│   └── SOLID/
│       ├── SRPWithViolation.java
│       ├── SRPWithoutViolation.java
│       ├── OCPWithViolation.java
│       ├── OCPWithoutViolation.java
│       ├── LISPWithViolation.java
│       ├── LISPWithoutViolation.java
│       ├── ISPWithViolation.java
│       ├── ISPWithoutViolation.java
│       ├── DIPWithViolation.java
│       └── DIPWithoutViolation.java
└── LLD.iml
```

---

## 🧱 SOLID Principles

SOLID is an acronym for five object-oriented design principles that make software more maintainable, flexible, and scalable.

---

### 1. S — Single Responsibility Principle (SRP)

> *"A class should have only one reason to change."*

| File | Description |
|------|-------------|
| `SRPWithViolation.java` | `Baker` class handles baking, serving, inventory management, and ordering — four separate responsibilities in one class. |
| `SRPWithoutViolation.java` | Responsibilities are split into `Baker1`, `Server`, `InventoryManager`, and `OrderSupplier` — each doing exactly one job. |

**Key Takeaway:** When a class takes on too many roles, any change in business logic affects the entire class. SRP keeps classes focused and reduces the blast radius of changes.

---

### 2. O — Open/Closed Principle (OCP)

> *"Software entities should be open for extension but closed for modification."*

| File | Description |
|------|-------------|
| `OCPWithViolation.java` | `Shape` class uses if-else chains to compute area. Adding a new shape (e.g., Triangle) requires modifying existing code. |
| `OCPWithoutViolation.java` | An abstract `Shape1` class is extended by `Circle`, `Square`, and `Triangle` — each overrides `calculateArea()` independently without touching existing code. |

**Key Takeaway:** Use abstraction and inheritance to extend behaviour instead of modifying proven code, reducing regression risks.

---

### 3. L — Liskov Substitution Principle (LSP)

> *"Subtypes must be substitutable for their base types without altering the correctness of the program."*

| File | Description |
|------|-------------|
| `LISPWithViolation.java` | `Bicycle` extends `Vehicle` but throws `UnsupportedOperationException` on `startEngine()` — breaking substitutability. |
| `LISPWithoutViolation.java` | A `Vehicle1` interface provides `move()`, while `EngineVehicle` extends it with `startEngine()`. `Car1` implements `EngineVehicle`; `Cycle` and `Cart` implement only `Vehicle1`. |

**Key Takeaway:** Don't force subclasses to implement behaviour they can't support. Proper hierarchy design prevents runtime surprises.

---

### 4. I — Interface Segregation Principle (ISP)

> *"Clients should not be forced to depend on interfaces they do not use."*

| File | Description |
|------|-------------|
| `ISPWithViolation.java` | A fat `Printer` interface with `print()`, `scan()`, and `fax()`. `BasicPrinter` is forced to implement `scan()` and `fax()`, throwing exceptions for both. |
| `ISPWithoutViolation.java` | Interfaces are segregated: `Printer1`, `Scanner`, and `Fax`. `BasicPrinter1` only implements `Printer1`; `AllInOnePrinter1` implements all three. |

**Key Takeaway:** Small, role-specific interfaces prevent classes from carrying dead weight and make the API contract honest.

---

### 5. D — Dependency Inversion Principle (DIP)

> *"High-level modules should not depend on low-level modules. Both should depend on abstractions."*

| File | Description |
|------|-------------|
| `DIPWithViolation.java` | `Computer` directly instantiates `WiredKeyboard` inside itself — tight coupling to a concrete class. |
| `DIPWithoutViolation.java` | A `Keyboard` interface is introduced. `Computer1` depends on the abstraction; `WiredKeyboard1` and `WirelessKeyboard` are injected at runtime. |

**Key Takeaway:** Depend on abstractions, not on concretions. This makes components independently testable and swappable.

---

## 💡 Complementary Design Principles

Beyond SOLID, these three principles are equally important for writing clean and sustainable code.

---

### 🔁 DRY — Don't Repeat Yourself

> *"Every piece of knowledge must have a single, unambiguous, authoritative representation within a system."*

**The Problem:** Code duplication means bugs need to be fixed in multiple places, and features need to be updated everywhere the logic is repeated.

**In Practice:**
```java
// ❌ Violation — same logic duplicated
class OrderService {
    public double calculateTax(double price) { return price * 0.18; }
}
class InvoiceService {
    public double calculateTax(double price) { return price * 0.18; }
}

// ✅ DRY — extract to a shared utility
class TaxCalculator {
    public double calculate(double price) { return price * 0.18; }
}
```

**Key Takeaway:** Extract repeated logic into methods, classes, or utilities. One change should propagate everywhere it matters — automatically.

---

### 😌 KISS — Keep It Simple, Stupid

> *"Most systems work best if they are kept simple rather than made complicated."*

**The Problem:** Over-engineering solutions leads to code that is hard to read, test, and maintain — even when the problem itself is straightforward.

**In Practice:**
```java
// ❌ Over-engineered
public boolean isEvenNumber(int n) {
    return (n % 2 == 0) ? Boolean.valueOf(true) : Boolean.valueOf(false);
}

// ✅ KISS
public boolean isEvenNumber(int n) {
    return n % 2 == 0;
}
```

**Key Takeaway:** Prefer clarity over cleverness. Write code for the person who reads it next — that person is often you, six months later.

---

### 🚫 YAGNI — You Aren't Gonna Need It

> *"Always implement things when you actually need them, never when you just foresee that you might need them."*

**The Problem:** Adding features "just in case" bloats codebases with dead code, increases maintenance burden, and often solves a problem that never materialises.

**In Practice:**
```java
// ❌ Violation — adding methods no one has asked for
class UserService {
    public User getUser(int id) { /* ... */ }
    public void exportUserToPDF(int id) { /* nobody asked for this yet */ }
    public void syncUserToLegacySystem() { /* speculative feature */ }
}

// ✅ YAGNI — implement only what is needed now
class UserService {
    public User getUser(int id) { /* ... */ }
}
```

**Key Takeaway:** Build for today's requirements, not tomorrow's guesses. Speculative code adds complexity without value and becomes technical debt.

---

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code with Java extensions)

### Running the Examples

1. **Clone the repository:**
   ```bash
   git clone https://github.com/M-Gnana-prakash/LLD.git
   cd LLD
   ```

2. **Open in IntelliJ IDEA** (recommended — `LLD.iml` is already configured).

3. **Run any example directly:**
   ```bash
   javac src/SOLID/SRPWithViolation.java
   java -cp src SOLID.SRPWithViolation
   ```

---

## 🗺️ Roadmap

- [x] SOLID Principles (with violation & clean examples)
- [ ] Design Patterns (Creational, Structural, Behavioural)
- [ ] UML Diagrams for each principle
- [ ] Real-world LLD problems (Parking Lot, Library Management, etc.)
- [ ] Unit tests with JUnit

---

## 🤝 Contributing

Contributions are welcome! Feel free to open an issue or submit a pull request for:
- New design principle examples
- Additional LLD problem implementations
- Bug fixes or improvements to existing code

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 👤 Author

**M. Gnana Prakash**
- GitHub: [@M-Gnana-prakash](https://github.com/M-Gnana-prakash)
