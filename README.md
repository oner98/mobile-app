# Android Kotlin Mobil Uygulaması

Bu proje, Android Studio kullanılarak oluşturulmuş basit bir Kotlin mobile uygulamasıdır.

## 📋 Proje Yapısı

```
mobile app/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/mobileapp/
│   │       │   └── MainActivity.kt (Ana aktivite)
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml (Arayüz tasarımı)
│   │       │   ├── values/
│   │       │   │   ├── strings.xml
│   │       │   │   ├── colors.xml
│   │       │   │   └── styles.xml
│   │       │   └── xml/
│   │       │       ├── backup_rules.xml
│   │       │       └── data_extraction_rules.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/wrapper/
│   └── gradle-wrapper.properties
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## 🚀 Kurulum ve Çalıştırma

### Gereksinimler:
- Java Development Kit (JDK) 8 veya üzeri ✅ (Zaten yüklü)
- Android SDK (Android Studio yoluyla yüklenebilir)
- Gradle (Gradle Wrapper otomatik olarak indirecektir)

### Adım 1: Android Studio Yükleyin

[Android Studio'yu indirin ve yükleyin](https://developer.android.com/studio)

### Adım 2: Android SDK Kurun

Android Studio yükledikten sonra:
1. SDK Manager'ı açın
2. Aşağıdakileri yükleyin:
   - Android SDK Platform 34 (veya daha yeni sürüm)
   - Android SDK Build-Tools 34.0.0
   - Android Emulator (test için)

### Adım 3: Ortam Değişkenlerini Ayarlayın

**Windows'ta:**

1. `ANDROID_SDK_ROOT` ortam değişkenini ayarlayın:
   - Kontrol Paneli → Sistem → Gelişmiş sistem ayarları → Ortam Değişkenleri
   - Yeni bir sistem değişkeni ekleyin:
     - Variable name: `ANDROID_SDK_ROOT`
     - Variable value: `C:\Users\[YourUsername]\AppData\Local\Android\Sdk`

Örnek: `C:\Users\Filibeli\AppData\Local\Android\Sdk`

### Adım 4: Projeyi Derleyin

```bash
# Projeye gidin
cd c:\Users\Filibeli\OneDrive\Desktop\mobile app

# Debug APK oluşturun
.\gradlew.bat assembleDebug

# Veya doğrudan çalıştırın
.\gradlew.bat build
```

### Adım 5: Android Emülatörü Başlatın

```bash
# Android SDK'daki emülatör aracını kullanın
# Android Studio'daki AVD Manager'ı açın veya terminal'den:
# $ANDROID_SDK_ROOT/emulator/emulator -avd [emulator_name]
```

### Adım 6: Uygulamayı Çalıştırın

```bash
# Bağlı cihaza veya emülatöre yükleyin ve çalıştırın
.\gradlew.bat installDebug

# Veya doğrudan Android Studio'dan "Run" tuşuna basın
```

## 📱 Uygulamayı Android Studio ile Çalıştırma (Önerilen)

1. Android Studio'yu açın
2. "Open" → Proje klasörünü seçin
3. Gradle eşlemesini bekleyin
4. Emülatör veya fiziksel cihazı bağlayın
5. "Run" (Yeşil play tuşu) tuşuna basın

## 🎨 Uygulama Özellikleri

- **Ana Sayfa**: "Android Kotlin Uygulaması" başlığı ve interaktif buton
- **Buton Fonksiyonu**: Tıklandığında metin değişir
- **Material Design**: Modern Android tasarım kurallarına uygun

## 📝 Kotlin Kodu

Uygulamanın ana Kotlin aktivitesi [MainActivity.kt](app/src/main/java/com/example/mobileapp/MainActivity.kt):

```kotlin
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Button click listener
        binding.mainButton.setOnClickListener {
            binding.welcomeText.text = "✨ Merhaba Kotlin! ✨"
            binding.mainButton.text = "Tıklandı!"
        }
    }
}
```

## 🔧 Sık Karşılaşılan Sorunlar

### "ANDROID_SDK_ROOT is not set"
- ANDROID_SDK_ROOT ortam değişkenini ayarlayın
- Bilgisayarı yeniden başlatın

### "Gradle build failed"
- Gradle cache'i temizleyin: `.\gradlew.bat clean`
- Tekrar deneyin: `.\gradlew.bat build`

### Emülatör hataları
- Android Studio'daki AVD Manager'dan yeni emülatör oluşturun
- Cihaz yeterli RAM'e sahip olduğundan emin olun

## 📚 Yararlı Kaynaklar

- [Android Developer Documentation](https://developer.android.com/docs)
- [Kotlin Programming Language](https://kotlinlang.org)
- [Android Gradle Plugin Guide](https://developer.android.com/build)

## 🎯 Sonraki Adımlar

Bu temel uygulamayı geliştirmek için:
1. Daha fazla aktivite (ekran) ekleyin
2. Veritabanı entegrasyonu (Room)
3. Network API çağrıları (Retrofit)
4. Local storage (SharedPreferences)
5. Notification sistemi
6. Background services

---

**Version:** 1.0  
**Target SDK:** 34  
**Min SDK:** 24  
**Kotlin Version:** 1.9.0
