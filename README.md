# Dynamic Dashboard - Jetpack Compose

## Overview

This project implements a dynamic dashboard screen using Jetpack Compose, where widgets are rendered entirely from backend-provided metadata. The dashboard is designed to support multiple instances of the same widget type, each with isolated state using `instanceId`.

The focus of this assignment is **scalable UI architecture**, **correct state management**, and **clean MVVM design**.

---

## ✨ Features

* Backend-driven UI (no hardcoded widget positions)
* Multiple instances of the same widget type
* Instance-scoped state using `instanceId`
* MVVM architecture
* Stateless and stateful widgets handled correctly
* Fake APIs with simulated delays and errors

---

## 🧱 Widgets Implemented

### 1️⃣ Banner Widget (Stateless)

* Displays one or more banner items
* Rendered horizontally using `LazyRow`
* No loading or error state
* Data derived deterministically using `instanceId`
* No ViewModel used (intentionally stateless)

**Example metadata:**
```json
{ "type": "banner", "instanceId": "featured" }
```

### 2️⃣ List Widget (Stateful)

* Fetches data asynchronously
* Handles Loading → Success → Error states
* Each list widget:
  * Fetches data independently
  * Maintains its own state
  * Is isolated using `instanceId`

**Example metadata:**
```json
{ "type": "list", "instanceId": "movies" }
```

---

## 🔄 Data Flow
```
DataGenerators (Fake Backend)
        ↓
ApiService (Simulated network delay & errors)
        ↓
Repository (Flow + Resource wrapper)
        ↓
ViewModels (State management)
        ↓
Composable UI (Rendering only)
```

---

## 🧠 State Management

### Dashboard

* `DashboardViewModel` fetches widget metadata
* Widgets are rendered dynamically in the order provided by the backend

### List Widgets

* A single `ListWidgetViewModel` is used
* State is stored in a map keyed by `instanceId`
```kotlin
Map<instanceId, StateFlow<ListWidgetState>>
```

This ensures:

* No state leakage between widgets
* Independent loading and error handling
* Safe reuse of the same widget type multiple times

### Banner Widgets

* Stateless by design
* No ViewModel
* Data resolved directly in the composable using `remember(instanceId)`

---

## 🧪 Fake API Behavior

Different behaviors are intentionally simulated to demonstrate state isolation:

* Some list widgets load faster
* Some list widgets load slower
* One list widget intentionally throws an error
```kotlin
"music"      → slower response
"error_demo" → simulated network error
```

This visually proves that each widget instance manages its own lifecycle independently.

---

## ❗ Error Handling

* All asynchronous operations use `Flow`
* Errors are handled using the `catch {}` operator
* Exceptions never crash the app
* Errors affect only the relevant widget instance

---

## 🏗 Project Structure
```
data/
 ├── model/
 ├── remote/
 └── repository/

domain/
 ├── repository/
 └── util/

presentation/
 └── dashboard/
```

* No business logic inside composables
* ViewModels manage state
* Repositories handle data and errors

---

## 🧩 Scalability

* New widgets can be added via backend metadata
* Additional widget instances require no code changes
* New widget types can be added with minimal extension

---

## 📝 Design Decisions

* Banner widgets are stateless to keep UI simple
* List widget state is retained even when scrolled off-screen
* State disposal on scroll is intentionally avoided for better UX
* Focus is on architecture and correctness rather than UI polish

---

## ✅ Assignment Checklist

* ✓ Jetpack Compose only
* ✓ MVVM architecture
* ✓ Backend-driven UI
* ✓ Multiple widget instances supported
* ✓ State scoped per widget using `instanceId`
* ✓ Clean and extensible design

---

## 🧠 Summary

This project demonstrates how to build a **scalable, backend-driven dashboard** in Jetpack Compose where widget identity is explicit, state is isolated per instance, and UI remains clean and extensible.
