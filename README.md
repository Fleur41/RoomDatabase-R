# RoomDatabase-R 🚀

RoomDatabase-R is a comprehensive Android sample project demonstrating the integration of **Room Database** with **Jetpack Compose** and **Hilt Dependency Injection**. It covers fundamental database operations, type converters, and complex data relationships (One-to-One).

## 🌟 Features

- **CRUD Operations**: Basic Insert, Read, and Delete operations for User profiles.
- **Embedded Objects**: Demonstrates how to use `@Embedded` for nested data classes like `Address`.
- **Type Converters**: Custom converters for handling `kotlinx.datetime.Instant` (mapped to `Long` in SQLite).
- **One-to-One Relationships**: Implementation of `@Relation` between `User` and `AadharCard` entities.
- **Reactive UI**: Uses Kotlin `Flow` to provide real-time database updates to the Compose UI.
- **Dependency Injection**: Seamless DI implementation using **Hilt**.
- **Modern Tech Stack**: Built entirely with Jetpack Compose and Kotlin Symbol Processing (KSP).

## 🛠 Tech Stack

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Database**: [Room](https://developer.android.com/training/data-storage/room)
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Async/Stream**: [Kotlin Coroutines & Flow](https://kotlinlang.org/docs/flow.html)
- **Annotation Processing**: [KSP](https://kotlinlang.org/docs/ksp-overview.html)

## 🏗 Project Structure

```text
app/src/main/java/com/sam/roomdatabase_r/
├── day1_room/               # Room Database Core Logic
│   ├── User.kt              # Main Entity
│   ├── AadharCard.kt        # Related Entity
│   ├── UserAndAadharCard.kt # 1:1 Relationship Data Class
│   ├── UserDao.kt           # Data Access Object for User
│   ├── AadharCardDao.kt     # Data Access Object for AadharCard
│   ├── UserDatabase.kt      # Room Database Configuration
│   ├── Converters.kt        # Type Converters (Instant <-> Long)
│   ├── UserRepository.kt    # Repository Pattern Implementation
│   ├── UserViewModel.kt     # ViewModel for UI State Management
│   └── UserScreen.kt        # Compose UI Implementation
├── di/                      # Dependency Injection
│   └── DatabaseModule.kt    # Hilt Module for Database/DAOs
├── MainActivity.kt          # Entry Point
└── MyApplication.kt        # Hilt Application Class
```

## 🚀 Getting Started

### Prerequisites

- Android Studio Koala (or newer)
- JDK 17+
- Android SDK 35 (Target SDK)

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/Fleur41/RoomDatabase-R.git
   ```
2. Open the project in Android Studio.
3. Sync Project with Gradle Files.
4. Run the app on an emulator or physical device.

## 📖 Key Concepts Demonstrated

### One-to-One Relationship
The project uses the `UserAndAadharCard` data class to fetch a `User` along with their optional `AadharCard` using the `@Relation` annotation:

```kotlin
data class UserAndAadharCard(
    @Embedded val user: User,
    @Relation(
        parentColumn = "id",
        entityColumn = "userId"
    )
    val aadharCard: AadharCard?
)
```

### Module-Level Opt-in
To support experimental APIs like `kotlin.time.ExperimentalTime` globally (especially for generated code), the project uses `compilerOptions` in `build.gradle.kts`:

```kotlin
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        freeCompilerArgs.add("-opt-in=kotlin.time.ExperimentalTime")
    }
}
```

## 📄 License

This project is open-source and available for educational purposes.

---
Developed with ❤️ by [Fleur41](https://github.com/Fleur41)
