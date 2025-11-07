# 🇹🇭 Thai Alphabets AI

<div align="center">

![Thai Alphabets AI Banner](docs/assets/banner.png)

**Learn Thai Language with AI-Powered Intelligence**

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![API](https://img.shields.io/badge/API-26%2B-brightgreen.svg)](https://android-arsenal.com/api?level=26)

[Download on Play Store](https://play.google.com/store/apps/details?id=com.kreggscode.thaialphabets) • [View Documentation](https://kreggscode.github.io/Thai-alphabets-AI/) • [Report Bug](https://github.com/kreggscode/Thai-alphabets-AI/issues)

</div>

---

## ✨ Features

### 🎨 **Premium Glassmorphism UI**
- Stunning frosted glass effects throughout the app
- Smooth animations with spring physics
- Dark/Light mode with persistent theme
- Edge-to-edge immersive design
- Material Design 3 components

### 🔤 **Complete Thai Alphabet Learning**
- **44 Consonants** with pronunciation guides
- **15 Vowels** with tone variations
- **4 Tone Marks** for accurate pronunciation
- Interactive character tracing
- Example words for each character

### 💬 **AI-Powered Learning Assistant**
- Pollinations AI integration (Temperature: 1.0)
- Context-aware explanations
- Real-time chat with Thai language expert
- "Ask AI" button on every learning element
- Conversation history management

### 📸 **Smart Object Scanner**
- Real-time object detection with ML Kit
- Instant Thai translation
- Romanization for pronunciation
- Text-to-Speech for every Thai word
- Visual bounding boxes

### 🗣️ **Text-to-Speech Integration**
- Native Thai pronunciation
- Speak button on all Thai text
- Stop/Play controls
- High-quality voice synthesis

### 📚 **Comprehensive Content**
- **Thai Alphabets**: Complete character set
- **Thai Grammar**: Sentence structure and rules
- **Thai Basics**: Essential vocabulary
- **Thai Phrases**: 50+ common expressions
- **Thai Culture**: Traditions and customs
- **Thai Cuisine**: Food vocabulary
- **Thai Numbers**: Counting system
- **Thai Writing**: Stroke order practice

### 🎯 **Learning Categories**
- Greetings & Politeness
- Basic Conversations
- Food & Dining
- Travel & Directions
- Shopping & Numbers
- Emergency Phrases
- Cultural Etiquette

---

## 📱 Screenshots

<div align="center">

| Home Screen | Alphabets | Scanner | AI Chat |
|------------|-----------|---------|---------|
| ![Home](docs/screenshots/home.png) | ![Alphabets](docs/screenshots/alphabets.png) | ![Scanner](docs/screenshots/scanner.png) | ![Chat](docs/screenshots/chat.png) |

</div>

---

## 🏗️ Architecture

### Tech Stack

```
📦 Thai Alphabets AI
├── 🎨 UI Layer (Jetpack Compose)
│   ├── Material Design 3
│   ├── Glassmorphism Components
│   ├── Navigation Compose
│   └── Edge-to-Edge Display
│
├── 🧠 Domain Layer (MVVM)
│   ├── ViewModels
│   ├── Use Cases
│   └── Business Logic
│
├── 💾 Data Layer
│   ├── Repositories
│   ├── API Services (Ktor)
│   ├── Local Storage (DataStore)
│   └── ML Kit Integration
│
└── 🔧 Core
    ├── Dependency Injection (Hilt)
    ├── Coroutines & Flow
    └── KSP (not KAPT)
```

### Key Technologies

- **Language**: Kotlin 100%
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM + Clean Architecture
- **Dependency Injection**: Hilt/Dagger
- **Networking**: Ktor Client
- **AI Integration**: Pollinations AI API
- **ML/Vision**: Google ML Kit
- **Camera**: CameraX
- **TTS**: Android TextToSpeech
- **Storage**: DataStore Preferences
- **Annotation Processing**: KSP (Java 17+ compatible)

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog or newer
- JDK 17 or higher
- Android SDK 26+
- Gradle 8.2+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/kreggscode/Thai-alphabets-AI.git
   cd Thai-alphabets-AI
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

3. **Sync Gradle**
   - Wait for Gradle sync to complete
   - All dependencies will be downloaded automatically

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click "Run" or press `Shift + F10`

### Configuration

No API keys required! The app uses:
- **Pollinations AI**: Free, no authentication needed
- **ML Kit**: On-device processing
- **TTS**: Built-in Android service

---

## 📖 API Documentation

### Pollinations AI Integration

```kotlin
// Temperature is ALWAYS set to 1.0 (CRITICAL)
val request = AIRequest(
    model = "openai",
    messages = messages,
    temperature = 1.0,  // DO NOT CHANGE
    max_tokens = 1000
)

val response = client.post("https://text.pollinations.ai/openai") {
    contentType(ContentType.Application.Json)
    setBody(request)
}
```

### ML Kit Object Detection

```kotlin
val objectDetector = ObjectDetection.getClient(
    ObjectDetectorOptions.Builder()
        .setDetectorMode(ObjectDetectorOptions.STREAM_MODE)
        .enableMultipleObjects()
        .enableClassification()
        .build()
)
```

---

## 🎨 Design System

### Color Palette

```kotlin
// Primary Gradient
Indigo (#6366F1) → Purple (#8B5CF6) → Pink (#EC4899)

// AI Gradient
Teal (#14B8A6) → Indigo (#6366F1) → Purple (#8B5CF6)

// Thai-Inspired
Thai Gold (#FFD700)
Thai Red (#DC143C)
Thai Blue (#0047AB)
```

### Glassmorphism Components

- **GlassmorphicCard**: Frosted glass effect with blur
- **PremiumCard**: Gradient-bordered elevated cards
- **AnimatedGradientButton**: Spring-animated buttons
- **PulsingIcon**: Breathing animations for AI features
- **FloatingNavigationBar**: Glass effect bottom navigation

---

## 📂 Project Structure

```
app/src/main/java/com/kreggscode/thaialphabets/
├── data/
│   ├── api/
│   │   └── PollinationsApi.kt
│   ├── model/
│   │   ├── ThaiAlphabet.kt
│   │   ├── ThaiPhrase.kt
│   │   ├── AIResponse.kt
│   │   └── ContentCategory.kt
│   └── repository/
│       ├── AIRepository.kt
│       └── ThaiContentRepository.kt
├── di/
│   └── AppModule.kt
├── ui/
│   ├── components/
│   │   └── GlassmorphismComponents.kt
│   ├── screens/
│   │   ├── home/
│   │   ├── scanner/
│   │   ├── chat/
│   │   ├── alphabets/
│   │   └── phrases/
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── utils/
│   ├── TTSManager.kt
│   └── ThemeManager.kt
├── navigation/
│   └── NavGraph.kt
├── MainActivity.kt
└── ThaiAlphabetsApp.kt
```

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Coding Standards

- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Add comments for complex logic
- Write unit tests for new features
- Ensure UI is accessible

---

## 🐛 Known Issues

- ML Kit requires Google Play Services
- TTS may not work on all devices without Thai language pack
- Camera permission required for scanner feature

---

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Kreggscode**

- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)
- Play Store: [Thai Alphabets AI](https://play.google.com/store/apps/details?id=com.kreggscode.thaialphabets)

---

## 🙏 Acknowledgments

- [Pollinations AI](https://pollinations.ai) - Free AI API
- [Google ML Kit](https://developers.google.com/ml-kit) - Object detection
- [Jetpack Compose](https://developer.android.com/jetpack/compose) - Modern UI toolkit
- Thai language community for cultural insights

---

## 📊 Stats

- **Lines of Code**: 10,000+
- **Screens**: 12+
- **Thai Characters**: 63 (44 consonants + 15 vowels + 4 tone marks)
- **Phrases**: 50+
- **Categories**: 8
- **Languages**: Kotlin 100%

---

## 🌟 Star History

[![Star History Chart](https://api.star-history.com/svg?repos=kreggscode/Thai-alphabets-AI&type=Date)](https://star-history.com/#kreggscode/Thai-alphabets-AI&Date)

---

## 📱 Download

<div align="center">

[![Get it on Google Play](https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png)](https://play.google.com/store/apps/details?id=com.kreggscode.thaialphabets)

</div>

---

<div align="center">

**Made with ❤️ and ☕ by Kreggscode**

[⬆ Back to Top](#-thai-alphabets-ai)

</div>
