# MyShift - Quick Start Guide

## 🚀 Getting Started in 5 Minutes

### 1. Prerequisites
- ✅ Android Studio installed
- ✅ JDK 8 or higher
- ✅ Android SDK with API 34

### 2. Open Project
```bash
# Clone and open in Android Studio
git clone <repository-url>
cd myshift-android
# Open in Android Studio
```

### 3. Configure API
Update the API base URL in:
```kotlin
// app/src/main/java/com/myshift/app/network/RetrofitClient.kt
private const val BASE_URL = "https://your-api-url.com/v1/"
```

### 4. Build & Run
- Click Sync Gradle
- Click Run (▶️)
- Select device/emulator

## 📱 Testing the App

### View Schedules
1. App opens to Schedule screen
2. Displays employee shifts for the week
3. Each shift shows: date, time, position, location, status

### Request Shift Change
1. Tap "Requests" tab at bottom
2. Enter Shift ID
3. Select request type (Swap/Cover/Time Change)
4. Enter reason
5. Tap "Submit Request"

## 🧪 Run Tests

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest
```

## 🔍 Debugging

### Enable Logs
Logs are automatically enabled in debug builds. View in Logcat:
```
Filter: MyShift|OkHttp
```

### Common Issues

**Issue**: Build fails
- **Fix**: Sync Gradle files, clean build

**Issue**: API calls fail
- **Fix**: Check BASE_URL, verify network permissions

**Issue**: No data displayed
- **Fix**: Check API response format matches data models

## 📂 File Locations

### Important Files
- Main Activity: `ui/MainActivity.kt`
- API Service: `data/api/ApiService.kt`
- Repository: `data/repository/ScheduleRepository.kt`
- ViewModels: `ui/schedule/` and `ui/request/`
- Tests: `src/test/java/`

### Configuration Files
- Gradle: `app/build.gradle.kts`
- Manifest: `app/src/main/AndroidManifest.xml`
- ProGuard: `app/proguard-rules.pro`

## 🎨 Customization

### Change App Name
Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">YourAppName</string>
```

### Change Theme Colors
Edit `app/src/main/res/values/colors.xml`

### Add New API Endpoint
1. Add method to `ApiService.kt`
2. Add repository method in `ScheduleRepository.kt`
3. Call from ViewModel
4. Update UI to display data

## 📊 Key Features

✅ MVVM Architecture  
✅ REST API with Retrofit  
✅ Error handling & retries  
✅ Logging with Timber  
✅ Unit tests with MockK  
✅ Material Design UI  
✅ LiveData & Coroutines  

## 📚 Learning Resources

- [Kotlin Docs](https://kotlinlang.org/docs/)
- [Android Developer Guide](https://developer.android.com/)
- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Coroutines Guide](https://kotlinlang.org/docs/coroutines-guide.html)

## 💡 Tips

- Use Timber instead of Log for logging
- Always handle errors in Repository layer
- Use LiveData for reactive UI updates
- Write tests for ViewModels and Repository
- Follow MVVM pattern for new features

## 🆘 Need Help?

Check the full [README.md](README.md) for detailed documentation.

---

**Happy Coding! 🎉**
