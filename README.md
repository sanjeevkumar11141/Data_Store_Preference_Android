# DataStore Preferences App

A modern Android application demonstrating **Jetpack DataStore Preferences** with a reusable helper class, built with **Jetpack Compose** and **Material 3** design.

![Android](https://img.shields.io/badge/Android-3DDC84?style=flat&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=flat&logo=jetpackcompose&logoColor=white)

##  Features

- ✅ User profile display with Material 3 design
- ✅ Edit profile (name & email) with validation
- ✅ Persistent storage using DataStore Preferences
- ✅ **Reusable `PreferencesDataStoreHelper`** class - copy to any project!
- ✅ Jetpack Compose Navigation
- ✅ MVVM Architecture

##  Screenshots

<p align="center">
  <img src="screenshots/profile_screen.jpeg" width="300" alt="Profile Screen"/>
  &nbsp;&nbsp;&nbsp;&nbsp;
  <img src="screenshots/edit_profile_screen.png" width="300" alt="Edit Profile Screen"/>
</p>

| Profile Screen | Edit Profile Screen |
|:--------------:|:-------------------:|
| View user profile with account details | Edit name and email with validation |

##  Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Kotlin | 2.0.21 | Programming Language |
| Jetpack Compose | BOM 2024.09.00 | UI Framework |
| Material 3 | Latest | Design System |
| DataStore Preferences | 1.0.0 | Local Storage |
| Navigation Compose | 2.7.7 | Navigation |
| Coil | 2.6.0 | Image Loading |
| Gson | 2.10.1 | JSON Parsing |

##  Setup

### Prerequisites

- Android Studio Hedgehog or later
- JDK 11+
- Min SDK 24 (Android 7.0)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/DataStorePreferenceApp.git
   cd DataStorePreferenceApp
   ```

2. **Open in Android Studio**
   - File → Open → Select the project folder

3. **Sync Gradle** - Android Studio will automatically sync dependencies

4. **Run the app** - Select a device/emulator and click Run ▶️

---

##  DataStore Setup Guide

### Step 1: Add Dependencies

**In `gradle/libs.versions.toml`:**

```toml
[versions]
datastore = "1.0.0"

[libraries]
datastore-preferences = { module = "androidx.datastore:datastore-preferences", version.ref = "datastore" }
```

**In `app/build.gradle.kts`:**

```kotlin
dependencies {
    implementation(libs.datastore.preferences)
}
```

**Or directly (without version catalog):**

```kotlin
dependencies {
    implementation("androidx.datastore:datastore-preferences:1.0.0")
}
```

### Step 2: Sync Project

Click "Sync Now" in Android Studio or run:
```bash
./gradlew build
```

### Step 3: Copy PreferencesDataStoreHelper

Copy the `PreferencesDataStoreHelper.kt` file to your project and update the package name.

---

##  PreferencesDataStoreHelper Usage

### Initialize

```kotlin
val dataStore = PreferencesDataStoreHelper(context)
```

### Supported Data Types

| Type | Save | Get (Flow) | Get Once |
|------|------|------------|----------|
| **String** | `saveString(key, value)` | `getString(key, default)` | `getStringOnce(key, default)` |
| **Int** | `saveInt(key, value)` | `getInt(key, default)` | `getIntOnce(key, default)` |
| **Long** | `saveLong(key, value)` | `getLong(key, default)` | `getLongOnce(key, default)` |
| **Float** | `saveFloat(key, value)` | `getFloat(key, default)` | `getFloatOnce(key, default)` |
| **Double** | `saveDouble(key, value)` | `getDouble(key, default)` | `getDoubleOnce(key, default)` |
| **Boolean** | `saveBoolean(key, value)` | `getBoolean(key, default)` | `getBooleanOnce(key, default)` |
| **StringSet** | `saveStringSet(key, value)` | `getStringSet(key, default)` | `getStringSetOnce(key, default)` |

### Save Values

```kotlin
// In a coroutine scope (ViewModel, lifecycleScope, etc.)
viewModelScope.launch {
    dataStore.saveString("user_name", "John Doe")
    dataStore.saveInt("user_id", 12345)
    dataStore.saveBoolean("is_logged_in", true)
    dataStore.saveLong("last_login", System.currentTimeMillis())
    dataStore.saveFloat("rating", 4.5f)
    dataStore.saveDouble("balance", 1234.56)
    dataStore.saveStringSet("tags", setOf("android", "kotlin"))
}
```

### Get Values (Reactive - Flow)

```kotlin
// Collect as StateFlow in ViewModel
val userName: StateFlow<String> = dataStore.getString("user_name", "Guest")
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), "Guest")

// Or collect directly
dataStore.getBoolean("is_logged_in", false).collect { isLoggedIn ->
    // React to changes
}
```

### Get Values (One-time - Suspend)

```kotlin
viewModelScope.launch {
    val name = dataStore.getStringOnce("user_name", "Guest")
    val userId = dataStore.getIntOnce("user_id", 0)
    val isLoggedIn = dataStore.getBooleanOnce("is_logged_in", false)
}
```

### Remove & Clear

```kotlin
viewModelScope.launch {
    // Remove specific key
    dataStore.removeKey("user_name", PreferencesDataStoreHelper.KeyType.STRING)
    
    // Clear all data
    dataStore.clearAll()
}
```

### Check If Key Exists

```kotlin
viewModelScope.launch {
    val exists = dataStore.containsKey("user_name", PreferencesDataStoreHelper.KeyType.STRING)
}
```

### Usage in ViewModel

```kotlin
class UserViewModel(application: Application) : AndroidViewModel(application) {
    
    private val dataStore = PreferencesDataStoreHelper(application)
    
    companion object {
        private const val KEY_NAME = "user_name"
        private const val KEY_EMAIL = "user_email"
    }
    
    fun saveUser(name: String, email: String) {
        viewModelScope.launch {
            dataStore.saveString(KEY_NAME, name)
            dataStore.saveString(KEY_EMAIL, email)
        }
    }
    
    val userName = dataStore.getString(KEY_NAME, "")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")
}
```

### Usage in Jetpack Compose

```kotlin
@Composable
fun ProfileScreen(viewModel: UserViewModel = viewModel()) {
    val userName by viewModel.userName.collectAsState()
    
    Text(text = "Welcome, $userName")
}
```

---

##  Project Structure

```
app/src/main/
├── java/com/madept/datastorepreferenceapp/
│   ├── data/
│   │   ├── datastore/
│   │   │   └── PreferencesDataStoreHelper.kt  ← Reusable helper (copy this!)
│   │   ├── model/
│   │   │   └── UserModel.kt
│   │   └── util/
│   │       └── JsonReader.kt
│   ├── ui/
│   │   ├── screen/
│   │   │   ├── UserProfileScreen.kt
│   │   │   └── EditProfileScreen.kt
│   │   ├── viewmodel/
│   │   │   └── UserViewModel.kt
│   │   └── theme/
│   └── MainActivity.kt
├── res/
│   └── raw/
│       └── user_data.json
└── AndroidManifest.xml
```

##  Key Files

| File | Description |
|------|-------------|
| `PreferencesDataStoreHelper.kt` | **Reusable** DataStore wrapper - copy to any project |
| `UserViewModel.kt` | MVVM ViewModel with DataStore integration |
| `UserProfileScreen.kt` | Material 3 profile display UI |
| `EditProfileScreen.kt` | Edit form with validation |

---

##  Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

##  License

```
MIT License

Copyright (c) 2024 Sanjeev Kumar

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

##  Contact

- **Author:** Sanjeev Kumar
- **Email:** sanjeevkumar11141@gmail.com

---

⭐ **Star this repo if you found it helpful!**
