# Dalil Lite CRM - Android App

A production-quality Android app built with Kotlin, Jetpack Compose, and MVVM architecture that integrates with the Dalil AI CRM REST API.

## Features

- **People Management**: View and create people in your CRM
- **Task Management**: View and create tasks
- **Modern UI**: Material 3 design with clean, intuitive interface
- **Offline-First Ready**: Architecture supports future offline capabilities
- **Error Handling**: Comprehensive error states and user feedback

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Architecture**: MVVM (Model-View-ViewModel)
- **Networking**: Retrofit 2.9.0 + OkHttp 4.12.0
- **JSON Parsing**: Moshi 1.15.0
- **Async**: Kotlin Coroutines
- **Navigation**: Navigation Compose 2.8.0

## Project Structure

```
app/src/main/java/com/example/dalil_ai/
├── data/
│   ├── network/
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── DalilApiService.kt
│   │   └── RetrofitClient.kt
│   └── repository/
│       ├── PeopleRepository.kt
│       └── TasksRepository.kt
├── domain/
│   └── model/                # Clean domain models
│       ├── Person.kt
│       └── Task.kt
├── ui/
│   ├── navigation/
│   │   ├── NavGraph.kt
│   │   └── Screen.kt
│   ├── people/
│   │   ├── PeopleListScreen.kt
│   │   └── CreatePersonScreen.kt
│   ├── tasks/
│   │   ├── TasksListScreen.kt
│   │   └── CreateTaskScreen.kt
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   └── viewmodel/
│       ├── PeopleViewModel.kt
│       └── TasksViewModel.kt
└── MainActivity.kt
```

## Setup Instructions

### 1. Clone/Copy the Project

Copy all the files from this project into your Android Studio project directory.

### 2. Configure API Key

**IMPORTANT**: You must add your Dalil AI API key to use this app.

1. Open (or create) the `local.properties` file in your project root directory
2. Add the following line:

```properties
DALIL_API_KEY=your_actual_api_key_here
```

**Example:**
```properties
sdk.dir=C\:\\Users\\YourName\\AppData\\Local\\Android\\Sdk
DALIL_API_KEY=sk_live_1234567890abcdef
```

> **Security Note**: The `local.properties` file is automatically excluded from version control by `.gitignore`, so your API key will NOT be committed to Git.

### 3. Sync Gradle

1. Open the project in Android Studio
2. Click **File > Sync Project with Gradle Files**
3. Wait for all dependencies to download

### 4. Build and Run

1. Connect an Android device or start an emulator (API 24+)
2. Click the **Run** button (green play icon)
3. The app should build and launch

## How It Works

### API Key Injection

The API key is injected at build time using `BuildConfig`:

1. `build.gradle.kts` reads `DALIL_API_KEY` from `local.properties`
2. Creates a `BuildConfig.DALIL_API_KEY` constant
3. `RetrofitClient` uses this constant in the Authorization header:
   ```kotlin
   Authorization: Bearer ${BuildConfig.DALIL_API_KEY}
   ```

### Architecture Flow

```
UI (Compose) → ViewModel → Repository → API Service → Dalil API
     ↑            ↓
     └─── StateFlow ───┘
```

1. **UI Layer**: Composable screens observe StateFlow from ViewModels
2. **ViewModel Layer**: Manages UI state and business logic
3. **Repository Layer**: Handles data operations and DTO mapping
4. **Network Layer**: Retrofit service makes API calls

## API Endpoints Used

- `GET /people` - List all people
- `POST /people` - Create a new person
- `GET /tasks` - List all tasks
- `POST /tasks` - Create a new task

Base URL: `https://api.usedalil.ai/rest/`

## Troubleshooting

### Build Error: "Unresolved reference: DALIL_API_KEY"

**Solution**: Make sure you've added `DALIL_API_KEY` to `local.properties` and synced Gradle.

### Network Error: "401 Unauthorized"

**Solution**: Check that your API key is correct in `local.properties`.

### Gradle Sync Issues

**Solution**: 
1. Click **File > Invalidate Caches / Restart**
2. Delete `.gradle` and `.idea` folders
3. Sync again

## Future Enhancements

- [ ] Offline support with Room database
- [ ] Pull-to-refresh functionality
- [ ] Search and filter capabilities
- [ ] Person/Task detail screens
- [ ] Edit and delete operations
- [ ] Pagination for large lists

## License

This is a sample project for demonstration purposes.
