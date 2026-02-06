# MyShift - Android Employee Schedule App

<img src="https://img.shields.io/badge/Platform-Android-green.svg" alt="Android"> <img src="https://img.shields.io/badge/Language-Kotlin-blue.svg" alt="Kotlin"> <img src="https://img.shields.io/badge/Architecture-MVVM-orange.svg" alt="MVVM">

A simple and clean Android application built with Kotlin that allows employees to view their weekly work schedules and submit shift change requests.

## 🚀 Features

- **View Weekly Schedules**: Browse your shifts for the current week with detailed information
- **Request Shift Changes**: Submit requests for shift swaps, covers, or time changes
- **Clean Material Design UI**: Modern, intuitive interface with bottom navigation
- **REST API Integration**: Seamless communication with backend using Retrofit
- **Error Handling & Retries**: Robust error handling with automatic retry logic
- **Comprehensive Logging**: Debug and performance monitoring using Timber
- **Unit Testing**: Tested core business logic with JUnit and MockK

## 📱 Screenshots

```
[Schedule Screen]    [Request Screen]    [Bottom Navigation]
   📅 My Schedule       ✍️ Submit Request      🔄 Easy Navigation
```

## 🛠️ Tech Stack

- **Language**: Kotlin
- **Platform**: Android (Min SDK 24, Target SDK 34)
- **Architecture**: MVVM (Model-View-ViewModel) with Repository Pattern
- **Networking**: 
  - Retrofit 2.9.0
  - OkHttp 4.12.0 with logging interceptor
  - Gson for JSON parsing
- **Async**: Kotlin Coroutines
- **Logging**: Timber 5.0.1
- **UI Components**: 
  - Material Design 3
  - ViewBinding
  - RecyclerView
  - LiveData
- **Testing**:
  - JUnit 4.13.2
  - MockK 1.13.8
  - Coroutines Test
  - Espresso

## 📁 Project Structure

```
app/src/main/java/com/myshift/app/
├── data/
│   ├── api/
│   │   └── ApiService.kt              # Retrofit API interface
│   ├── model/
│   │   ├── Schedule.kt                # Schedule data model
│   │   ├── Shift.kt                   # Shift data model
│   │   └── ShiftChangeRequest.kt      # Request models
│   ├── repository/
│   │   └── ScheduleRepository.kt      # Data repository
│   └── Result.kt                      # Result wrapper
├── network/
│   └── RetrofitClient.kt              # Retrofit configuration
├── ui/
│   ├── schedule/
│   │   ├── ScheduleFragment.kt        # Schedule list screen
│   │   ├── ScheduleViewModel.kt       # Schedule ViewModel
│   │   ├── ScheduleViewModelFactory.kt
│   │   └── ShiftAdapter.kt            # RecyclerView adapter
│   ├── request/
│   │   ├── ShiftRequestFragment.kt    # Request form screen
│   │   ├── ShiftRequestViewModel.kt   # Request ViewModel
│   │   └── ShiftRequestViewModelFactory.kt
│   └── MainActivity.kt                # Main activity
├── utils/
│   └── ErrorHandler.kt                # Error handling utility
└── MyShiftApplication.kt              # Application class

app/src/test/java/com/myshift/app/
├── ui/schedule/
│   └── ScheduleViewModelTest.kt       # ViewModel unit tests
└── data/repository/
    └── ScheduleRepositoryTest.kt      # Repository unit tests
```

## 🔧 Setup & Installation

### Prerequisites
- Android Studio Hedgehog | 2023.1.1 or later
- JDK 8 or higher
- Android SDK with API 34
- Gradle 8.2+

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/myshift-android.git
   cd myshift-android
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

3. **Configure API Base URL**
   
   Update the base URL in [RetrofitClient.kt](app/src/main/java/com/myshift/app/network/RetrofitClient.kt):
   ```kotlin
   private const val BASE_URL = "https://your-api-url.com/v1/"
   ```

4. **Sync Gradle**
   - Click "Sync Now" when prompted
   - Wait for dependencies to download

5. **Run the app**
   - Connect an Android device or start an emulator
   - Click the "Run" button (▶️) in Android Studio

## 🧪 Running Tests

### Run Unit Tests
```bash
./gradlew test
```

### Run Instrumented Tests
```bash
./gradlew connectedAndroidTest
```

### View Test Results
Test reports are generated in:
- Unit tests: `app/build/reports/tests/testDebugUnitTest/index.html`
- Instrumented tests: `app/build/reports/androidTests/connected/index.html`

## 📡 API Integration

The app expects the following REST API endpoints:

### Get Schedule
```
GET /schedules/{employeeId}?week_start=YYYY-MM-DD
Response: Schedule object with shifts array
```

### Submit Shift Change Request
```
POST /shift-requests
Body: ShiftChangeRequest object
Response: ShiftChangeResponse with request ID and status
```

### Get Shift Change Requests
```
GET /shift-requests/{employeeId}
Response: Array of ShiftChangeResponse objects
```

## 🔍 Key Features Implementation

### Error Handling & Retries
- Automatic retry logic with exponential backoff (up to 3 attempts)
- User-friendly error messages
- Network connectivity checks

### Logging Strategy
- Development: Full verbose logging with Timber
- Production: Error-only logging
- Performance tracking for API calls

### MVVM Architecture Benefits
- Separation of concerns
- Lifecycle-aware components
- Testable business logic
- Reactive UI updates with LiveData

## 🎨 UI/UX Highlights

- **Material Design 3**: Modern, accessible components
- **Bottom Navigation**: Easy switching between Schedule and Requests
- **Loading States**: Progress indicators during API calls
- **Error States**: Clear error messages with retry options
- **Responsive Design**: Works on various screen sizes

## 🐛 Debugging

Enable verbose logging by checking the `BuildConfig.DEBUG` flag. Logs are tagged with:
- `OkHttp`: Network request/response details
- Component names: Activity/Fragment lifecycle and operations

View logs in Android Studio Logcat or via command line:
```bash
adb logcat -s MyShift OkHttp
```

## 📈 Performance Monitoring

The app logs performance metrics for:
- API call durations
- Network latency
- UI rendering times

Check Timber logs for performance warnings on slow operations (>3 seconds).

## 🔐 Security Considerations

- API authentication should be implemented (not included in this demo)
- Use HTTPS for all API communications
- Store sensitive data in encrypted SharedPreferences or Keystore
- Implement proper session management

## 🤝 Contributing

This is a demo project, but contributions are welcome!

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👤 Author

Built as a portfolio project demonstrating:
- Android development with Kotlin
- MVVM architecture implementation
- REST API integration with Retrofit
- Error handling and retry mechanisms
- Comprehensive logging
- Unit testing best practices

## 🔮 Future Enhancements

- [ ] User authentication and login
- [ ] Push notifications for schedule changes
- [ ] Calendar integration
- [ ] Dark theme support
- [ ] Offline mode with local caching
- [ ] Shift swap matching with coworkers
- [ ] Manager approval workflow
- [ ] Analytics dashboard


**Note**: This is a demo application. The API endpoints need to be configured to point to your actual backend service. The current base URL is a placeholder and will need to be updated before deployment.
