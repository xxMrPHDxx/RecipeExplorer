# 📱 Android Application (Kotlin)
A modern Android application built with **Kotlin**, following the latest **Android development best practices** — including MVVM architecture, Jetpack components, and Material Design.

---

## 🚀 Features

- ✨ Clean **MVVM architecture**
- 🔄 Reactive UI with **LiveData**
- 💾 Local data caching with **Room**
- 🧭 Navigation using **Jetpack Navigation Component**
- 🎨 Material 3 (Material You) UI
- 🧪 Unit & UI testing with **JUnit** and **Espresso**
- 🔐 Secure storage using **EncryptedSharedPreferences**

---

## 🛠️ Tech Stack

| Category | Libraries / Tools |
|-----------|-------------------|
| **Language** | Kotlin |
| **Architecture** | MVVM, Repository pattern |
| **UI** | Jetpack Compose |
| **Networking** | Retrofit, OkHttp, Gson |
| **Database** | Room |
| **Async** | Coroutines, Flow |
| **Navigation** | Navigation Component |
| **Testing** | JUnit, Mockito, Espresso |
| **Build System** | Gradle (KTS) |

---

## 📂 Project Structure
```
app/
├── data/
│ ├── model/ # Data models
│ ├── network/ # Retrofit interfaces
│ ├── repository/ # Data sources
├── ui/
│ ├── view/ # Activities / Fragments / Composables
│ ├── viewmodel/ # ViewModels
├── di/ # Dependency injection modules
├── utils/ # Helpers, extensions
└── MainApplication.kt # Application class
```

## ⚙️ Setup Instructions

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/your-repo-name.git
cd your-repo-name
```

2. **Open in Android Studio**
- Use the latest stable version of Android Studio (Giraffe or newer)
- Let Gradle sync and install dependencies automatically

3. **Run the app**
- Choose a device/emulator
- Click ▶️ Run

---

## 🧩 Build Variants
| **Variant** | **Description** |
|---|---|
| debug | For development & internal testing |
| release | Optimized for production (minified & signed) |

---

## 🧠 Architecture Overview
The project uses MVVM (Model–View–ViewModel):
- ViewModel: Holds UI state and business logic.
- Repository: Handles data from both network and database.
- Model: Represents app data entities.

---

## 🧪 Testing
Run all tests using Gradle:
```bash
./gradlew test
```

---

## 🧾 License
Copyright (c) 2025 MOHAMAD SUFFIAN BIN ABU BAKAR