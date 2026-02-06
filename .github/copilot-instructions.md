# MyShift - Android Employee Schedule App

This project is an Android application built with Kotlin for employees to view schedules and request shift changes.

## Tech Stack
- Language: Kotlin
- Platform: Android
- Architecture: MVVM with Repository Pattern
- Networking: Retrofit + OkHttp
- Logging: Timber
- Testing: JUnit, MockK

## Project Structure
- `data/`: Models, API interfaces, Repository
- `ui/`: Activities, Fragments, ViewModels
- `utils/`: Helper classes and utilities
- `network/`: Retrofit configuration

## Development Guidelines
- Follow MVVM architecture pattern
- Use LiveData for reactive data updates
- Implement proper error handling with retry logic
- Add comprehensive logging for debugging
- Write unit tests for business logic
- Follow Kotlin coding conventions
