# Design Patterns Catalog

A Java 21 Maven project with working, tested examples of **all 23 Gang of Four (GoF) design patterns** plus the **Blackboard** and **MVC** architectural patterns (25 patterns total).

## Project Structure

```text
.
├── pom.xml                                  # Maven build (Java 21 target, JUnit 5)
└── src/
    ├── main/java/com/designpatterns/
    │   ├── Main.java                        # CLI runner (--list, --all, --category, <pattern>)
    │   ├── PatternCategory.java
    │   ├── PatternDemo.java
    │   ├── creational/                      # 5 GoF Creational patterns
    │   ├── structural/                      # 7 GoF Structural patterns
    │   ├── behavioral/                      # 11 GoF Behavioral patterns
    │   └── architectural/                   # Blackboard & MVC
    └── test/java/com/designpatterns/        # JUnit 5 tests for all 25 patterns
```

## Quick Start

Requires Java 21+ and Maven.

```bash
# Compile, run all unit tests, and build the executable JAR
mvn test package

# List all 25 patterns
java -jar target/design-patterns-1.0.0.jar --list

# Run all pattern demos
java -jar target/design-patterns-1.0.0.jar --all

# Run a single category (creational | structural | behavioral | architectural)
java -jar target/design-patterns-1.0.0.jar --category creational

# Run a specific pattern demo
java -jar target/design-patterns-1.0.0.jar decorator
```

Each demo class also defines its own `public static void main(String[] args)` method so it can be run directly from an IDE.

## Overview of Categories

| Category | Core Question | Count | Patterns |
| --- | --- | --- | --- |
| **Creational** | *How are objects created cleanly and flexibly?* | 5 | Singleton, Factory Method, Abstract Factory, Builder, Prototype |
| **Structural** | *How are classes and objects composed into larger structures?* | 7 | Adapter, Bridge, Composite, Decorator, Facade, Flyweight, Proxy |
| **Behavioral** | *How do objects communicate and divide responsibility?* | 11 | Chain of Responsibility, Command, Interpreter, Iterator, Mediator, Memento, Observer, State, Strategy, Template Method, Visitor |
| **Architectural** | *How is an entire application structured at a high level?* | 2 | Blackboard, MVC |

---

## Creational Patterns

### 1. Singleton (`singleton`)
- **Package**: `com.designpatterns.creational.singleton`
- **Problem / Intent**: Ensure a class has exactly one instance across the application and provide a global access point to it—for example, a shared statistics aggregator or configuration registry.
- **How It Works**: Uses the **Initialization-on-demand holder** idiom (`Holder.INSTANCE`), which is lazy, thread-safe by the JVM class-initialization guarantee, and avoids synchronization overhead on reads.
- **Participants in This Repo**:
  - `StatisticsEvaluator` — private constructor, static `getInstance()`, thread-safe running-average tracking (`record`, `getCount`, `getSum`, `getAverage`, `reset`).
  - `SingletonDemo` — verifies two references point to the exact same object and share accumulated state.
- **When to Use**: Shared read/write coordinators, caches, registries, or loggers where multiple instances would cause inconsistent state.
- **Trade-offs**: Introduces global state, which can hide dependencies and complicate unit testing (here `reset()` mitigates test isolation).
- **Run**: `java -jar target/design-patterns-1.0.0.jar singleton`

### 2. Factory Method (`factory-method`)
- **Package**: `com.designpatterns.creational.factorymethod`
- **Problem / Intent**: Define an interface for creating an object, but let subclasses decide which concrete class to instantiate.
- **How It Works**: `ReportGenerator.generate()` executes the reporting workflow against the `ReportExporter` interface, calling the abstract `createExporter()` method overridden by concrete generators.
- **Participants in This Repo**:
  - `ReportExporter` (Product) — defines `format()` and `export(title, content)`.
  - `ReportGenerator` (Creator) — declares `protected abstract ReportExporter createExporter()`.
  - `CsvReportGenerator`, `MarkdownReportGenerator` (Concrete Creators) — instantiate CSV and Markdown exporters respectively.
- **When to Use**: When a framework or base class knows *when* an object is needed, but subclasses should decide *which* implementation to create.
- **Trade-offs**: Adds a subclass per product type; simple cases may be cleaner with a lambda or static factory.
- **Run**: `java -jar target/design-patterns-1.0.0.jar factory-method`

### 3. Abstract Factory (`abstract-factory`)
- **Package**: `com.designpatterns.creational.abstractfactory`
- **Problem / Intent**: Create families of related or dependent objects without specifying their concrete classes, guaranteeing compatibility across the family (e.g., never mixing a dark button with a light panel).
- **How It Works**: Client code receives a `UiThemeFactory` and requests both a `Button` and a `Panel` through the abstract factory interface.
- **Participants in This Repo**:
  - `UiThemeFactory` (Abstract Factory) — declares `createButton()` and `createPanel()`.
  - `Button`, `Panel` (Abstract Products).
  - `LightThemeFactory`, `DarkThemeFactory` (Concrete Factories) — produce cohesive theme families.
- **When to Use**: Cross-platform UI toolkits, multi-theme systems, or interchangeable backend suites (e.g., SQL vs. NoSQL DAO families).
- **Trade-offs**: Easy to add a new *family* (e.g., HighContrast theme), harder to add a new *product* type (requires changing `UiThemeFactory` and all subclasses).
- **Run**: `java -jar target/design-patterns-1.0.0.jar abstract-factory`

### 4. Builder (`builder`)
- **Package**: `com.designpatterns.creational.builder`
- **Problem / Intent**: Separate the construction of a complex object from its representation so you can assemble immutable objects with many optional parameters clearly and safely.
- **How It Works**: Replaces telescoping constructors with a fluent API that validates required fields up front and produces an immutable `DiagramDocument`.
- **Participants in This Repo**:
  - `DiagramDocument` (Product) — immutable fields (`List.copyOf` for collections).
  - `DiagramDocument.Builder` — requires a non-blank `title`, chains optional setters (`author`, `theme`, `showGrid`, `addClass`, `addRelationship`), and returns the constructed object via `build()`.
- **When to Use**: Objects with many optional parameters, invariants to validate before creation, or immutability requirements.
- **Trade-offs**: Slightly more boilerplate per class than a simple constructor or record.
- **Run**: `java -jar target/design-patterns-1.0.0.jar builder`

### 5. Prototype (`prototype`)
- **Package**: `com.designpatterns.creational.prototype`
- **Problem / Intent**: Create new objects by cloning an existing configured template rather than constructing them from scratch.
- **How It Works**: Prototypes implement a `copy()` method performing a deep copy of mutable fields so modifying a clone never mutates the template.
- **Participants in This Repo**:
  - `DiagramShape` (Prototype) — defines `copy()`.
  - `DiagramShape.ClassBox` (Concrete Prototype) — deep-copies its `fields` list on clone.
  - `ShapeRegistry` — stores named templates and returns fresh clones on `create(key)`.
- **When to Use**: When object initialization is expensive or when you want to stamp out customized copies of pre-configured templates.
- **Trade-offs**: Deep-copying complex object graphs with circular references requires care.
- **Run**: `java -jar target/design-patterns-1.0.0.jar prototype`

---

## Structural Patterns

### 6. Adapter (`adapter`)
- **Package**: `com.designpatterns.structural.adapter`
- **Problem / Intent**: Allow classes with incompatible interfaces to work together by wrapping an existing class (adaptee) inside a translator exposing the expected target interface.
- **How It Works**: `CsvAttendanceAdapter` implements the modern `AttendanceProvider` interface and parses raw rows returned by `LegacyCsvAttendanceSource`.
- **Participants in This Repo**:
  - `AttendanceProvider` (Target) — returns structured `List<Entry>`.
  - `LegacyCsvAttendanceSource` (Adaptee) — returns raw CSV line strings via `fetchRows()`.
  - `CsvAttendanceAdapter` (Adapter) — converts `"S101,P"` rows into `Entry("S101", true)`.
- **When to Use**: Integrating legacy code, third-party libraries, or external APIs whose interfaces you cannot modify.
- **Trade-offs**: Adds an extra layer of indirection; prefer refactoring directly if you own both sides.
- **Run**: `java -jar target/design-patterns-1.0.0.jar adapter`

### 7. Bridge (`bridge`)
- **Package**: `com.designpatterns.structural.bridge`
- **Problem / Intent**: Decouple an abstraction from its implementation so the two can vary independently, avoiding an explosion of subclasses (e.g., `SvgRectangle`, `AsciiRectangle`, `SvgCircle`, `AsciiCircle`).
- **How It Works**: `Shape` holds a reference to a `Renderer` (the "bridge") and delegates drawing operations to it.
- **Participants in This Repo**:
  - `Renderer` (Implementor) — defines `renderRect(...)` and `renderCircle(...)`.
  - `SvgRenderer`, `AsciiRenderer` (Concrete Implementors).
  - `Shape` (Abstraction) and `Shape.Rectangle`, `Shape.Circle` (Refined Abstractions).
- **When to Use**: When a class hierarchy varies along two orthogonal dimensions (e.g., shapes × rendering backends).
- **Trade-offs**: Increases initial indirection compared to direct inheritance.
- **Run**: `java -jar target/design-patterns-1.0.0.jar bridge`

### 8. Composite (`composite`)
- **Package**: `com.designpatterns.structural.composite`
- **Problem / Intent**: Compose objects into tree structures to represent part-whole hierarchies, allowing clients to treat individual objects and nested groups uniformly.
- **How It Works**: Both `ClassNode` (leaf) and `PackageNode` (composite) implement `DiagramNode`, so `countClasses()` and `render()` work identically whether invoked on a single class or an entire package tree.
- **Participants in This Repo**:
  - `DiagramNode` (Component) — declares `getName()`, `countClasses()`, `render(indent)`.
  - `ClassNode` (Leaf) — counts as `1` and renders itself.
  - `PackageNode` (Composite) — holds child `DiagramNode`s and aggregates their counts/rendering recursively.
- **When to Use**: File systems, UI widget trees, organization charts, ASTs, and UML package diagrams.
- **Trade-offs**: Can make it harder to restrict which child types a composite accepts without runtime checks.
- **Run**: `java -jar target/design-patterns-1.0.0.jar composite`

### 9. Decorator (`decorator`)
- **Package**: `com.designpatterns.structural.decorator`
- **Problem / Intent**: Attach additional responsibilities or visual layers to an object dynamically without modifying its class or creating a subclass for every combination of features.
- **How It Works**: Decorators implement the same `Plot` interface as the object they wrap, delegating `render(values)` and appending their own overlay.
- **Participants in This Repo**:
  - `Plot` (Component) — declares `render(List<Double> values)`.
  - `LinePlot` (Concrete Component) — base plot output.
  - `PlotDecorator` (Base Decorator) — wraps a `Plot`.
  - `AverageLineDecorator`, `GridDecorator`, `BorderDecorator` (Concrete Decorators) — stackable overlays.
- **When to Use**: Combining optional behaviors at runtime (streams, middleware, caching/logging wrappers, chart overlays).
- **Trade-offs**: Deep stacks of wrappers can be harder to debug; ordering matters (e.g., `BorderDecorator` outermost wraps the whole output).
- **Run**: `java -jar target/design-patterns-1.0.0.jar decorator`

### 10. Facade (`facade`)
- **Package**: `com.designpatterns.structural.facade`
- **Problem / Intent**: Provide a simplified, unified interface to a complex subsystem of multiple cooperating classes.
- **How It Works**: `AttendanceReportFacade.generateSummary()` coordinates three internal subsystems in one call so callers do not need to know their sequence or APIs.
- **Participants in This Repo**:
  - `AttendanceReportFacade` (Facade).
  - `RosterSubsystem`, `StatisticsSubsystem`, `FormatterSubsystem` (Subsystems).
- **When to Use**: Reducing coupling between callers and complex libraries or multi-step workflows.
- **Trade-offs**: Can become a "god object" if it accumulates unrelated responsibilities or duplicates subsystem logic.
- **Run**: `java -jar target/design-patterns-1.0.0.jar facade`

### 11. Flyweight (`flyweight`)
- **Package**: `com.designpatterns.structural.flyweight`
- **Problem / Intent**: Reduce memory usage when rendering or storing large numbers of similar objects by sharing immutable *intrinsic* state and passing unique *extrinsic* state per call.
- **How It Works**: `MarkerStyle` holds immutable intrinsic state (`shape`, `color`, `size`) cached by `MarkerStyle.Factory`; coordinates (`x`, `y`) are extrinsic and supplied to `draw(x, y)`.
- **Participants in This Repo**:
  - `MarkerStyle` (Flyweight) — immutable Java `record`.
  - `MarkerStyle.Factory` (Flyweight Factory) — caches and reuses styles by key.
  - `FlyweightDemo.DataPoint` — pairs extrinsic coordinates with a shared `MarkerStyle`.
- **When to Use**: High-volume objects sharing repeated immutable data (text glyphs, map pins, chart markers, game particles).
- **Trade-offs**: Trades slightly more runtime lookup/coordination complexity for lower memory footprint.
- **Run**: `java -jar target/design-patterns-1.0.0.jar flyweight`

### 12. Proxy (`proxy`)
- **Package**: `com.designpatterns.structural.proxy`
- **Problem / Intent**: Provide a surrogate or placeholder for another object to control access to it—for example, lazy initialization, caching, logging, or permission checks.
- **How It Works**: `LazyDatasetProxy` implements the same `Dataset` interface as `RemoteDataset`, deferring creation and caching the loaded values after the first call.
- **Participants in This Repo**:
  - `Dataset` (Subject) — declares `load()`.
  - `RemoteDataset` (RealSubject) — tracks `loadCount` to prove it is loaded only once.
  - `LazyDatasetProxy` (Virtual + Caching Proxy) — loads lazily and serves subsequent calls from cache.
- **When to Use**: Expensive remote/disk resources, access control gates, rate limiting, or transparent caching.
- **Trade-offs**: Adds indirection; unlike Decorator (which adds behavior), Proxy controls *access* to the subject.
- **Run**: `java -jar target/design-patterns-1.0.0.jar proxy`

---

## Behavioral Patterns

### 13. Chain of Responsibility (`chain-of-responsibility`)
- **Package**: `com.designpatterns.behavioral.chainofresponsibility`
- **Problem / Intent**: Avoid coupling a request sender to a specific receiver by giving multiple handlers a chance to process the request along a linked chain.
- **How It Works**: Each `RelationshipHandler` checks `canHandle(relationship)`; if true it generates code, otherwise it forwards the request to `next`.
- **Participants in This Repo**:
  - `RelationshipHandler` (Base Handler) — links handlers via `linkNext(...)` and executes `handle(...)`.
  - `AssociationHandler`, `CompositionHandler`, `InheritanceHandler` (Concrete Handlers).
- **When to Use**: Request validation pipelines, middleware filters, logging handlers, or extensible rule dispatchers.
- **Trade-offs**: Requests can fall off the end of the chain unhandled (here an `IllegalArgumentException` is thrown explicitly).
- **Run**: `java -jar target/design-patterns-1.0.0.jar chain-of-responsibility`

### 14. Command (`command`)
- **Package**: `com.designpatterns.behavioral.command`
- **Problem / Intent**: Encapsulate a request as an object, enabling parameterization, queueing, logging, and undo/redo stacks.
- **How It Works**: Each edit implements `execute()` and `undo()`, and `CommandManager` tracks `undoStack` and `redoStack`.
- **Participants in This Repo**:
  - `EditorCommand` (Command interface).
  - `AddElementCommand`, `MoveElementCommand` (Concrete Commands).
  - `CanvasModel` (Receiver).
  - `CommandManager` (Invoker) — executes commands and manages undo/redo history.
- **When to Use**: Editors with undo/redo, transactional operations, task queues, macros, or audit logs.
- **Trade-offs**: Creates a class per action type; if only state snapshots are needed, compare with Memento.
- **Run**: `java -jar target/design-patterns-1.0.0.jar command`

### 15. Interpreter (`interpreter`)
- **Package**: `com.designpatterns.behavioral.interpreter`
- **Problem / Intent**: Represent a simple grammar or query language as composable expression objects and evaluate sentences against a context.
- **How It Works**: Terminal expressions (`nameContains`, `attendanceAtLeast`) and non-terminal combinators (`and`, `or`, `not`) form an expression tree evaluated via `interpret(student)`.
- **Participants in This Repo**:
  - `FilterExpression` (Abstract Expression) — includes factory methods for terminal and composite expressions.
  - `FilterExpression.StudentRecord` (Context).
- **When to Use**: Small, stable DSLs, filter criteria, rule engines, or boolean predicates.
- **Trade-offs**: Hard to maintain for complex grammars—use a dedicated parser generator when grammar rules grow large.
- **Run**: `java -jar target/design-patterns-1.0.0.jar interpreter`

### 16. Iterator (`iterator`)
- **Package**: `com.designpatterns.behavioral.iterator`
- **Problem / Intent**: Provide a way to traverse elements of a collection sequentially without exposing its underlying representation.
- **How It Works**: `StudentRoster` implements `Iterable<Student>` and exposes multiple independent traversal strategies without letting callers touch the internal `List`.
- **Participants in This Repo**:
  - `StudentRoster` (Aggregate) — provides `iterator()` (forward), `reverseIterator()`, and `minAttendanceIterator(threshold)`.
- **When to Use**: Custom collections, filtered/lazy views, or multiple simultaneous traversal orders.
- **Trade-offs**: Simple arrays/lists already have standard Java iterators; custom iterators shine when traversal logic itself is non-trivial.
- **Run**: `java -jar target/design-patterns-1.0.0.jar iterator`

### 17. Mediator (`mediator`)
- **Package**: `com.designpatterns.behavioral.mediator`
- **Problem / Intent**: Reduce chaotic many-to-many dependencies between communicating objects by forcing them to communicate solely through a central mediator.
- **How It Works**: `Canvas` and `Toolbar` notify `EditorMediator` of events rather than holding references to each other, the status bar, or the code preview.
- **Participants in This Repo**:
  - `EditorMediator` (Mediator) — processes `ADD_CLASS` and `CLEAR` events, updating status, code preview, and event log.
  - `EditorMediator.Canvas`, `EditorMediator.Toolbar` (Colleagues).
- **When to Use**: Complex UI dialogs, chat rooms, workflow engines, or subsystems with tightly tangled peer references.
- **Trade-offs**: The mediator itself can grow complex over time if it absorbs too much domain logic.
- **Run**: `java -jar target/design-patterns-1.0.0.jar mediator`

### 18. Memento (`memento`)
- **Package**: `com.designpatterns.behavioral.memento`
- **Problem / Intent**: Capture and restore an object's internal state without violating encapsulation.
- **How It Works**: `CanvasDocument` creates an immutable opaque `Snapshot` whose contents only `CanvasDocument` can read when restoring.
- **Participants in This Repo**:
  - `CanvasDocument` (Originator) — `save()` and `restore(Snapshot)`.
  - `CanvasDocument.Snapshot` (Memento) — private immutable state copy.
  - `CanvasDocument.History` (Caretaker) — stores snapshots in a stack without inspecting them.
- **When to Use**: Checkpoints, autosave recovery, rollback on failed operations, or state-based undo.
- **Trade-offs**: Saving full snapshots frequently can consume significant memory for large documents.
- **Run**: `java -jar target/design-patterns-1.0.0.jar memento`

### 19. Observer (`observer`)
- **Package**: `com.designpatterns.behavioral.observer`
- **Problem / Intent**: Define a one-to-many dependency so that when one object's state changes, all registered dependents are notified automatically.
- **How It Works**: `DataSource` maintains a list of `Observer`s and broadcasts every new value published via `publish(value)`.
- **Participants in This Repo**:
  - `DataSource` (Subject) — `addObserver`, `removeObserver`, `publish`.
  - `DataSource.Observer` (Observer interface).
  - `RunningAverageObserver`, `ThresholdAlertObserver` (Concrete Observers).
- **When to Use**: Event-driven architectures, UI data binding, pub/sub notifications, metrics, and alerting.
- **Trade-offs**: Unordered or cascading notifications can be tricky to reason about; remember to unregister observers to prevent memory leaks.
- **Run**: `java -jar target/design-patterns-1.0.0.jar observer`

### 20. State (`state`)
- **Package**: `com.designpatterns.behavioral.state`
- **Problem / Intent**: Allow an object to change its behavior when its internal state changes, replacing sprawling `if`/`switch` conditionals with state objects.
- **How It Works**: `EditorContext.click(target)` delegates to its current `ToolState`, which can also transition the context to the next state (e.g., `DrawClassState` → `SelectState`).
- **Participants in This Repo**:
  - `ToolState` (State interface).
  - `ToolState.EditorContext` (Context).
  - `SelectState`, `DrawClassState`, `ConnectState` (Concrete States).
- **When to Use**: Finite state machines, editor tools, workflow statuses, connection lifecycles, or parser modes.
- **Trade-offs**: More classes than a small `switch` statement when there are only two trivial states.
- **Run**: `java -jar target/design-patterns-1.0.0.jar state`

### 21. Strategy (`strategy`)
- **Package**: `com.designpatterns.behavioral.strategy`
- **Problem / Intent**: Define a family of interchangeable algorithms, encapsulate each one, and let callers swap them at runtime.
- **How It Works**: `AttendanceScorer` delegates scoring to whatever `ScoringStrategy` is currently configured.
- **Participants in This Repo**:
  - `ScoringStrategy` (Strategy interface).
  - `ScoringStrategy.AttendanceScorer` (Context) — supports `setStrategy(...)`.
  - `SimplePercentageStrategy`, `WeightedRecentStrategy` (Concrete Strategies).
- **When to Use**: Interchangeable sorting, pricing, compression, validation, or scoring algorithms.
- **Trade-offs**: Callers must understand the differences between strategies to pick the right one.
- **Run**: `java -jar target/design-patterns-1.0.0.jar strategy`

### 22. Template Method (`template-method`)
- **Package**: `com.designpatterns.behavioral.templatemethod`
- **Problem / Intent**: Define the skeleton of an algorithm in a base class while deferring specific steps to subclasses without altering the overall sequence.
- **How It Works**: `DataExporter.export(rows)` is `final` and always runs `formatHeader()` → `formatRow()` for each row → `formatFooter(count)`.
- **Participants in This Repo**:
  - `DataExporter` (Abstract Class) — owns the `final` template method and default `formatFooter` hook.
  - `CsvExporter`, `MarkdownExporter` (Concrete Subclasses).
- **When to Use**: Pipelines where step ordering is invariant and only individual step details vary.
- **Trade-offs**: Uses inheritance rather than composition; compare with Strategy when you need runtime algorithm swapping.
- **Run**: `java -jar target/design-patterns-1.0.0.jar template-method`

### 23. Visitor (`visitor`)
- **Package**: `com.designpatterns.behavioral.visitor`
- **Problem / Intent**: Add new operations to a stable hierarchy of element classes without modifying those element classes, using **double dispatch**.
- **How It Works**: Each element implements `accept(UmlVisitor)` and calls back into the matching typed method (`visitClass` or `visitRelationship`).
- **Participants in This Repo**:
  - `UmlElement` (Element interface) — `UmlClass`, `UmlRelationship` (Concrete Elements).
  - `UmlElement.UmlVisitor` (Visitor interface).
  - `MetricsVisitor`, `SummaryVisitor` (Concrete Visitors).
- **When to Use**: Compilers/AST passes, reporting/export tools, and stable data structures that frequently gain new operations.
- **Trade-offs**: Easy to add a new *operation* (visitor), harder to add a new *element* type (every visitor must implement a new `visit*` method).
- **Run**: `java -jar target/design-patterns-1.0.0.jar visitor`

---

## Architectural Patterns

### 24. Blackboard (`blackboard`)
- **Package**: `com.designpatterns.architectural.blackboard`
- **Problem / Intent**: Solve complex, open-ended problems collaboratively by having multiple independent specialist modules ("knowledge sources") inspect and enrich a shared central data store ("blackboard").
- **How It Works**: `Blackboard` holds model facts (`classes`, `relationships`) and collected `insights`. `Blackboard.Controller` invokes each `KnowledgeSource` against the shared board.
- **Participants in This Repo**:
  - `Blackboard` (Shared Knowledge Repository).
  - `Blackboard.KnowledgeSource` (Specialist interface).
  - `OrphanClassDetector`, `SummaryGenerator` (Concrete Knowledge Sources).
  - `Blackboard.Controller` (Control loop).
- **When to Use**: Static analysis engines, compilers, signal/image recognition, AI reasoning pipelines, or collaborative IDE diagnostics.
- **Trade-offs**: Shared mutable state makes execution order and conflict resolution important in larger systems.
- **Run**: `java -jar target/design-patterns-1.0.0.jar blackboard`

### 25. MVC (`mvc`)
- **Package**: `com.designpatterns.architectural.mvc`
- **Problem / Intent**: Separate an application into three distinct responsibilities—**Model** (data & business rules), **View** (presentation), and **Controller** (input handling & coordination)—so each can evolve and be tested independently.
- **How It Works**: `AttendanceController` updates `AttendanceModel` (preserving insertion order via `LinkedHashMap`) and passes immutable snapshots to `AttendanceView` for rendering.
- **Participants in This Repo**:
  - `AttendanceMvc.AttendanceModel` — stores records and computes `getPresentPercentage()`.
  - `AttendanceMvc.AttendanceView` — formats records and overall rate for display.
  - `AttendanceMvc.AttendanceController` — exposes `mark(student, present)` and `renderView()`.
- **When to Use**: Desktop UIs, web applications, and any interactive system benefiting from clear separation between state and presentation.
- **Trade-offs**: For very tiny scripts, the three-way split adds ceremony; in large apps, additional layers (services/DTOs) often sit alongside the model.
- **Run**: `java -jar target/design-patterns-1.0.0.jar mvc`

---

## Commonly Confused Patterns

| Pair | Key Difference |
| --- | --- |
| **Factory Method vs. Abstract Factory** | Factory Method creates *one* product via inheritance; Abstract Factory creates a *family* of related products via composition. |
| **Adapter vs. Decorator vs. Proxy** | Adapter *changes* an interface; Decorator *adds behavior* to the same interface; Proxy *controls access* to the same interface. |
| **Strategy vs. State** | Both delegate to an interface. Strategy swaps algorithms chosen by the *caller*; State changes behavior and transitions driven by the *object's lifecycle*. |
| **Command vs. Memento** | Command records *actions* to undo/redo; Memento captures *state snapshots* to restore. |
| **Chain of Responsibility vs. Decorator** | Chain stops once a handler processes the request; Decorator forwards through *every* wrapper to layer behavior. |
| **Template Method vs. Strategy** | Template Method fixes the algorithm skeleton via *inheritance*; Strategy swaps algorithms via *composition*. |
