# Demmo Banking Android Application

A retail banking Android application built with **Modern Android Development (MAD)** practices, implementing **Clean Architecture**, **MVVM pattern**, **Jetpack Compose**, and **Retrofit** for network data fetching from JSONPlaceholder.

---

## 🏛 Architecture & Design Patterns

The project strictly follows **Clean Architecture** with a clear 3-layer separation (**UI**, **Domain**, and **Data**) to ensure high maintainability, testability, and decoupled components:

```
┌────────────────────────────────────────────────────────┐
│                        UI Layer                        │
│   Composables (LoginScreen, HomeScreen, MainScreen)    │
│   ViewModels (LoginViewModel, HomeViewModel, etc.)     │
└───────────────────────────┬────────────────────────────┘
                            │
                            ▼
┌────────────────────────────────────────────────────────┐
│                      Domain Layer                      │
│   UseCases (GetCustomerProfileUseCase, Authenticate)   │
│   Domain Models (User, Account, Transaction)           │
│   Repository Interfaces (UserRepository)               │
└───────────────────────────┬────────────────────────────┘
                            │
                            ▼
┌────────────────────────────────────────────────────────┐
│                       Data Layer                       │
│   UserRepositoryImpl                                   │
│   UserApiService (Retrofit REST API)                   │
│   UserDto & Local Banking Account Mocks                │
└────────────────────────────────────────────────────────┘
```

### 1. Presentation / UI Layer
* **Jetpack Compose**: Declarative UI built with Material 3 components and custom banking themes.
* **StateFlow & State Management**: Unidirectional Data Flow (UDF) managed via ViewModels and exposed as immutable `StateFlow<T>`.

### 2. Domain Layer
* **Use Cases**: Encapsulates specific business rules:
  * `GetCustomerProfileUseCase`: Combines customer network profile with banking account data.
  * `AuthenticateUserUseCase`: Validates credentials (`testuser` / `Password123`) and manages mock session state.
* **Repository Interface**: `UserRepository` acts as an abstraction boundary, insulating business logic from network or database implementations.

### 3. Data Layer
* **Retrofit & Gson**: Fetches live customer data from `https://jsonplaceholder.typicode.com/users`.
* **UserRepositoryImpl**: Maps network DTOs (`UserDto`) into clean Domain models (`User`) and merges them with mock retail banking accounts.

---

## 🛠 Tech Stack & Libraries

| Library | Version / Purpose |
| :--- | :--- |
| **Language** | Kotlin 2.2.10 |
| **UI Framework** | Jetpack Compose (Material 3) |
| **Architecture** | Clean Architecture + MVVM + UDF |
| **Async & Reactive** | Kotlin Coroutines & `StateFlow` |
| **Networking** | Retrofit 2.11.0 + Gson Converter |
| **Navigation** | Jetpack Navigation Compose 2.8.7 |
| **Splash Screen** | `androidx.core:core-splashscreen` 1.0.1 |
| **Testing** | JUnit4, MockK 1.13.13, `kotlinx-coroutines-test` |

---

## 🚀 Features Implemented

1. **Task 1: Animated Splash Screen**
   * Uses `androidx.core.splashscreen` and custom Compose animated logo transition.

2. **Task 2: Login Screen & Mock Authentication**
   * Input validation with clear error messages.
   * Password visibility toggle and soft-keyboard IME action support.
   * Authenticates against `testuser` / `Password123`.

3. **Task 3: Home Screen & Account Summary**
   * Fetches customer info from `GET https://jsonplaceholder.typicode.com/users` (Arun Patil / `@Patil` / `Arun@Patil.com`).
   * Displays Welcome Banner, Total Portfolio Balance summary card, and 3 mock accounts:
     * **Current Account**: `**** 1234` | `5,250.00`
     * **Savings Account**: `**** 5678` | `12,750.00`
     * **Credit Card**: `**** 9012` | `1,200.00`
   * Loading indicator during API fetch and error UI with **Retry Request** button.
   * **Account Detail Bottom Sheet**: Tap any account card to view detailed transaction history.

4. **Task 4: Bottom Navigation Bar**
   * 4 Tabs: **Home**, **Payments**, **Cards**, **Profile**.
   * Retains tab selection state and avoids unnecessary screen recreation or duplicate API calls.

5. **Bonus Features**:
   * **Logout**: Returns to Login screen and clears session backstack.
   * **Dark Mode Toggle**: Built-in support for system and custom theme switching.
   * **Pull-to-Refresh**: Top bar refresh action to reload customer data.
   * **Cards Tab**: Visual credit/debit card rendering with Freeze Card toggle.

---

## 🧪 Unit Testing

Unit tests cover ViewModels and Repositories with 100% pass rate (**11 tests passed**):

Run unit tests via Gradle:
```bash
./gradlew test
```

### Test Coverage Highlights:
* `LoginViewModelTest`:
  * Valid credentials transition state to `isLoginSuccess = true`.
  * Invalid credentials return error message.
  * Empty credentials produce validation warning.
  * Username/Password input updates UI state.
* `UserRepositoryTest`:
  * `fetchCustomerInfo` successfully parses API DTOs into Domain `User`.
  * Handles network exceptions (`IOException`) returning `Resource.Error`.
  * Verifies mock accounts data structure and balance formatting.
  * Verifies credential matching.
* `HomeViewModelTest`:
  * Initializes and populates state with user and accounts data.
  * Handles API failure gracefully in UI state.

---

## 🏃 How to Build & Run

1. Clone or open project in **Android Studio (Ladybug / Jellyfish or higher)**.
2. Ensure **JDK 17 or higher** is configured.
3. Sync Gradle and build the app:
   ```bash
   ./gradlew assembleDebug
   ```
4. Run on an Android Emulator or physical device (Min SDK 27 / Android 8.1+).
5. **Demo Credentials**:
   * **Username**: `testuser`
   * **Password**: `Password123`
