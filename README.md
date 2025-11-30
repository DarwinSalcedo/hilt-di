# 📚 Hilt Dependency Injection Practice Project

This project is designed as a set of incremental lessons (simulating commits) to understand the implementation of Dagger Hilt in an Android application using Kotlin.

## 🎯 Learning Objectives

Learn and apply the main dependency injection patterns of Dagger Hilt:

- Initial setup (`@HiltAndroidApp`).
- Field injection in Android components (`@AndroidEntryPoint`).
- Interface injection and decoupling (`@Binds`).
- Providing third-party objects and configuration (`@Provides`).
- Scope Management (Scopes) (`@Singleton`, `@ActivityScoped`).
- ViewModel injection (`@HiltViewModel`).

---

## 🏗️ Hilt Fundamental Concepts (Lessons 1 & 2)

### 1. Hilt Configuration

For Hilt to start generating the necessary code for injection:

**Application Class:**
- Must be annotated with `@HiltAndroidApp`.
- This initializes the application-level dependency container (the `SingletonComponent`).

**Android Components:**
- All Activities, Fragments, or Services that require injection must be annotated with `@AndroidEntryPoint`.
- This creates a Hilt component associated with the lifecycle of that class.

---

### 2. Constructor Injection (Your Own Classes)

For Hilt to know how to create a class you control, simply annotate its constructor:

| Annotation | Usage |
|-----------|--------|
| `@Inject constructor()` | Used in the constructor of a class (e.g., `Logger`, `AnalyticsServiceImpl`) to tell Hilt it can create instances of that class automatically. |
| `@Inject lateinit var` | Used in a field (inside an Activity or Fragment) to request that Hilt provides the resolved instance. |

---

## 🧩 Injection via Modules (Lessons 3 & 4)

Modules are the way we tell Hilt how to construct complex dependencies, interfaces, or third-party classes that we cannot modify.

---

### 3. `@Binds`: For Interfaces (Efficient and Preferred)

**Usage:** Binds an interface to its concrete implementation.  
**When to Use:** When you want to inject a contract (`AnalyticsService`) and your implementation (`AnalyticsServiceImpl`) has an `@Inject` constructor that Hilt can resolve on its own.

**Module details:**
- Must be an abstract class.
- Functions must be abstract.

```kotlin
@Module
@InstallIn(SingletonComponent::class)
abstract class AnalyticsModule {
    @Binds // Binds the return type (AnalyticsService) with the argument (AnalyticsServiceImpl)
    abstract fun bindAnalyticsService(impl: AnalyticsServiceImpl): AnalyticsService
}
