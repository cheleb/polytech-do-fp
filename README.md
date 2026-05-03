# Polytech DO — Functional Programming in Scala 3

A progressive, test-driven course introducing Functional Programming principles using **pure Scala 3** and the **ZIO framework**.

## Prerequisites

- Basic Scala knowledge (vals, vars, case classes, pattern matching, traits)
- JDK 17+ installed
- [sbt](https://www.scala-sbt.org/) installed

## Project Structure

```
polytech-do-fp/
├── build.sbt                          # Multi-module build
├── modules/
│   ├── fp-basics/                     # Part 1: Pure Scala FP (6 exercises)
│   │   └── src/{main,test}/scala/fp/
│   │       ├── adts/                  # Ex 1: ADTs & pattern matching
│   │       ├── hof/                   # Ex 2: Higher-order functions
│   │       ├── errors/                # Ex 3: Option/Either
│   │       ├── recursion/             # Ex 4: Recursion & tail-rec
│   │       ├── typeclasses/           # Ex 5: Type classes
│   │       └── purity/               # Ex 6: Referential transparency
│   └── zio-exercises/                 # Part 2: ZIO Framework (5 exercises)
│       └── src/{main,test}/scala/zio_ex/
│           ├── basics/                # Ex 7: Effects & error handling
│           ├── services/              # Ex 8: Services & Layers
│           ├── concurrency/           # Ex 9: Fibers & parallelism
│           ├── streams/               # Ex 10: ZStream
│           └── http/                  # Ex 11: zio-http REST API
└── README.md
```

## How to Work

### Exercise Format (TDD)

Each exercise contains:
- **Source file** (`src/main/scala/...`): method stubs returning `???`
- **Test file** (`src/test/scala/...`): complete test suite

Your job: **replace `???` with working implementations to make all tests pass.**

### Running Tests

```bash
# Run all tests for Part 1 (Pure FP)
sbt "fpBasics/test"

# Run all tests for Part 2 (ZIO)
sbt "zioExercises/test"

# Run tests for a specific exercise
sbt "fpBasics/testOnly fp.adts.*"
sbt "fpBasics/testOnly fp.hof.*"
sbt "fpBasics/testOnly fp.errors.*"
sbt "fpBasics/testOnly fp.recursion.*"
sbt "fpBasics/testOnly fp.typeclasses.*"
sbt "fpBasics/testOnly fp.purity.*"

sbt "zioExercises/testOnly zio_ex.basics.*"
sbt "zioExercises/testOnly zio_ex.services.*"
sbt "zioExercises/testOnly zio_ex.concurrency.*"
sbt "zioExercises/testOnly zio_ex.streams.*"
sbt "zioExercises/testOnly zio_ex.http.*"

# Compile only (useful to check types)
sbt compile
```

---

## Part 1: Pure Scala FP

### Exercise 1 — Immutability & Algebraic Data Types

**File**: `fp/adts/Shape.scala`, `fp/adts/Json.scala`

**Learning objectives**:
- Model domains with `enum` (sealed hierarchies)
- Use exhaustive pattern matching
- Understand immutable data (no setters, copy semantics)

**Key concepts**: ADT = sum types + product types. The compiler ensures you handle all cases.

---

### Exercise 2 — Higher-Order Functions

**File**: `fp/hof/MyList.scala`, `fp/hof/Functions.scala`

**Learning objectives**:
- Implement `map`, `filter`, `foldLeft`, `foldRight`, `flatMap` from scratch
- Understand function composition and currying
- See how HOFs replace loops

**Key concepts**: Functions are values. Passing functions as parameters enables abstraction over behavior.

---

### Exercise 3 — Option / Either Error Handling

**File**: `fp/errors/Validation.scala`

**Learning objectives**:
- Replace `null` with `Option[A]`
- Replace exceptions with `Either[E, A]`
- Compose fallible computations with for-comprehensions
- Accumulate errors (not just short-circuit)

**Key concepts**: Errors are VALUES, not control flow. This makes error handling composable and testable.

---

### Exercise 4 — Recursion & Tail Recursion

**File**: `fp/recursion/Recursion.scala`

**Learning objectives**:
- Think recursively: base case + recursive step
- Use `@tailrec` with accumulator pattern for stack safety
- Traverse tree structures recursively
- Implement `foldTree` as a universal tree operation

**Key concepts**: Recursion replaces loops in FP. Tail recursion compiles to loops internally.

---

### Exercise 5 — Type Classes

**File**: `fp/typeclasses/Printable.scala`, `fp/typeclasses/Combinable.scala`

**Learning objectives**:
- Define type classes as traits with type parameters
- Provide instances with `given`
- Consume instances with `using` (context parameters)
- Add methods with `extension`
- Write polymorphic functions constrained by type classes

**Key concepts**: Type classes enable ad-hoc polymorphism — adding behavior to types without modifying them.

---

### Exercise 6 — Referential Transparency & Purity

**File**: `fp/purity/IO.scala`

**Learning objectives**:
- Understand pure functions vs side effects
- Separate DESCRIPTION of effects from their EXECUTION
- Build a mini IO monad (precursor to ZIO)
- Implement `map`, `flatMap`, `sequence`, `traverse`

**Key concepts**: `IO[A]` is a VALUE that describes a computation. Nothing happens until `run` is called. This is exactly how ZIO works at a larger scale.

---

## Part 2: ZIO Framework

### Exercise 7 — ZIO Basics: Effects & Error Handling

**File**: `zio_ex/basics/Effects.scala`

**Learning objectives**:
- Create ZIO effects: `ZIO.succeed`, `ZIO.fail`, `ZIO.attempt`
- Typed error channels with custom error ADTs
- Error recovery: `catchAll`, `catchSome`, `mapError`
- Retry patterns

**Key concepts**: `ZIO[R, E, A]` — R = requirements, E = error type, A = success type. Errors are typed and tracked by the compiler.

---

### Exercise 8 — ZIO Services & Layers

**File**: `zio_ex/services/Services.scala`

**Learning objectives**:
- Define services as traits (interfaces)
- Create ZLayer implementations
- Wire dependencies with layer composition
- Test with mock/in-memory layers

**Key concepts**: ZIO's service pattern is compile-time verified dependency injection. Layers are recipes for building services.

---

### Exercise 9 — ZIO Concurrency

**File**: `zio_ex/concurrency/Concurrency.scala`

**Learning objectives**:
- Fork/join fibers (lightweight green threads)
- Race: first wins, loser is interrupted
- Parallel operations: `zipPar`, `foreachPar`
- Atomic references with `Ref`
- Rate limiting with `Semaphore`
- Timeouts

**Key concepts**: Fibers are 1000x cheaper than threads. ZIO handles interruption and resource safety automatically.

---

### Exercise 10 — ZIO Streams

**File**: `zio_ex/streams/Streams.scala`

**Learning objectives**:
- Create streams from various sources
- Transform with `map`, `filter`, `flatMap`
- Consume with `ZSink` (sum, collect, count)
- Build pipelines with `ZPipeline`
- Windowed aggregations

**Key concepts**: Streams are lazy, pull-based, backpressure-aware sequences. Think of them as "effectful iterators".

---

### Exercise 11 — ZIO HTTP

**File**: `zio_ex/http/HttpApp.scala`

**Learning objectives**:
- Define REST routes with `Routes`
- JSON serialization with zio-json
- HTTP error handling (404, 400)
- Middleware (request ID)
- Integration testing with test server

**Key concepts**: zio-http uses the same ZIO effect system for HTTP handling, giving you typed errors, DI, and concurrency for free.

---

## Progression Guide

The recommended order is sequential (1 through 11), as each exercise builds on concepts from the previous ones:

1. **ADTs** → foundation for all FP modeling
2. **HOFs** → core transformation patterns
3. **Errors** → composable error handling
4. **Recursion** → FP alternative to loops
5. **Type classes** → extensible polymorphism
6. **Purity/IO** → bridges to effect systems → **why ZIO exists**
7. **ZIO Basics** → production-grade version of Exercise 6
8. **Services** → real-world architecture
9. **Concurrency** → fiber-based parallelism
10. **Streams** → reactive data processing
11. **HTTP** → putting it all together

---

## Tips

- Read the scaladoc comments in each source file carefully
- Look at the test names — they serve as specifications
- Use `sbt ~fpBasics/testOnly fp.adts.*` for continuous testing (re-runs on save)
- The Scala 3 documentation is at https://docs.scala-lang.org/scala3/
- ZIO documentation is at https://zio.dev/

---

## Tech Stack

| Component | Version |
|-----------|---------|
| Scala | 3.8.3 |
| sbt | 1.12.10 |
| ZIO | 2.1.14 |
| zio-http | 3.2.0 |
| zio-json | 0.7.36 |
| munit | 1.3.0 |
