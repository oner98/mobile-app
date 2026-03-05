# Proje Yapısı Detaylı Açıklaması

## 📁 Tam Klasör Yapısı

```
mobile app/
│
├── 📄 build.gradle.kts              # Proje seviyesi Gradle dosyası
├── 📄 settings.gradle.kts           # Proje modül ayarları
├── 📄 gradle.properties             # Gradle konfigürasyonu
│
├── 📁 gradle/
│   └── 📁 wrapper/
│       ├── 📄 gradle-wrapper.jar    # Gradle indirici JAR dosyası
│       └── 📄 gradle-wrapper.properties  # Gradle versiyonu
│
├── 📁 app/                          # Ana uygulama modülü
│   ├── 📄 build.gradle.kts          # Uygulamaya ait bağımlılıklar
│   ├── 📄 proguard-rules.pro        # Kod karmaşıklaştırma kuralları
│   │
│   └── 📁 src/
│       └── 📁 main/
│           ├── 📄 AndroidManifest.xml   # Uygulama manifestosu
│           │
│           ├── 📁 java/com/example/mobileapp/
│           │   └── 📄 MainActivity.kt    # Ana Kotlin sınıfı
│           │
│           └── 📁 res/                  # Kaynaklar (Resources)
│               ├── 📁 layout/
│               │   └── 📄 activity_main.xml    # Ana ekran arayüzü
│               │
│               ├── 📁 values/
│               │   ├── 📄 strings.xml   # Metin sabitler
│               │   ├── 📄 colors.xml    # Renk sabitler
│               │   └── 📄 styles.xml    # UI stilleri
│               │
│               └── 📁 xml/
│                   ├── 📄 backup_rules.xml        # Yedek kuralları
│                   └── 📄 data_extraction_rules.xml  # Veri çıkarma kuralları
│
├── 📄 README.md              # Detaylı Türkçe dokumentasyon
├── 📄 QUICKSTART.md          # Hızlı başlangıç rehberi
├── 📄 PROJECT_STRUCTURE.md   # Bu dosya
├── 📄 setup.bat              # Kurulum betik dosyası (Windows)
└── 📄 setup.ps1              # PowerShell kurulum scripti
```

## 📝 Dosya Açıklamaları

### 🔧 Gradle Dosyaları

#### `build.gradle.kts` (Proje Seviyesi)
- Tüm modüller için geçerli ayarları içerir
- Android Gradle Plugin ve Kotlin plugin versiyonlarını tanımlar
- Repo tanımları içerir

#### `app/build.gradle.kts` (Uygulama Seviyesi)
- Uygulamaya özel bağımlılıkları tanımlar
- Android SDK sürümlerini belirtir
- Kotlin derleyici ayarlarını yapılandırır
- Bağımlılıkları (libraries/kütüphaneler):
  - `androidx.core-ktx`: Core Android Kotlin extensions
  - `androidx.appcompat`: Eski Android sürümleri desteği
  - `material`: Material Design bileşenleri
  - `constraintlayout`: Esnek layout sistemi

#### `gradle.properties`
- Gradle daemon ayarları
- Memory heap ayarları
- Android X özellikleri
- Kotlin stil seçenekleri

#### `gradle/wrapper/gradle-wrapper.properties`
- İndirilen Gradle versiyonunu belirtir (8.4)
- Gradle binary konumunu tanımlar

#### `gradle/wrapper/gradle-wrapper.jar`
- Gradle'ı otomatik olarak indiren küçük JAR dosyası
- Birinci çalıştırmada kullanılır

---

### 📱 Kotlin Dosyaları

#### `app/src/main/java/com/example/mobileapp/MainActivity.kt`

```kotlin
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // View Binding kullanarak XML layout'u bağla
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // ActionBar başlığını ayarla
        supportActionBar?.title = "Hoş Geldiniz"
        
        // Button'a tıklama olayı ekle (Lambda)
        binding.mainButton.setOnClickListener {
            binding.welcomeText.text = "✨ Merhaba Kotlin! ✨"
            binding.mainButton.text = "Tıklandı!"
        }
    }
}
```

**Önemli Konseptler:**
- **View Binding**: Type-safe XML erişim
- **AppCompatActivity**: Eski versiyon desteğiyle base activity
- **Lambda Expressions**: Kotlin'in kısa ve temiz syntax'ı
- **onCreate()**: Activity ilk başladığında çağrılan method

---

### 🎨 XML Dosyaları

#### `app/src/main/res/layout/activity_main.xml`
Ana kullanıcı arayüzünü tanımlar:
- **ConstraintLayout**: Modern, esnek layout sistemi
- **TextView**: "Android Kotlin Uygulaması" metni
- **Button**: Tıklanabilir "Beni Tıkla!" butonu

#### `app/src/main/AndroidManifest.xml`
Uygulamanın ana konfigürasyonu:
- Paket adı: `com.example.mobileapp`
- İzinler: İnternet erişimi
- Activities: MainActivity (launcher)
- Theme: Material Design tema

#### `app/src/main/res/values/strings.xml`
Metin sabitlerini tanımlar:
```xml
<string name="app_name">MobileApp</string>
```

#### `app/src/main/res/values/colors.xml`
Renk paletini tanımlar:
- `purple_500`: Birincil renk
- `teal_200`: İkincil renk
- `white`, `black`: Temel renkler

#### `app/src/main/res/values/styles.xml`
UI stilleri ve tema tanımları:
- Material Design Light Dark Action Bar teması
- Renk, font, padding vb. tanımlar

---

## 🔑 Önemli Kavramlar

### 1. **Package Structure** (`com.example.mobileapp`)
- Uygulamayı tanımlar
- Benzersiz olmalıdır (app store'da)
- Klasör yapısı: `java/com/example/mobileapp/`

### 2. **Gradle Build System**
- Dependency management
- Compilation ve packaging
- Multi-flavor support
- Build variants (debug/release)

### 3. **Activities**
- Android uygulamasının ekranı
- User interaction handling
- Lifecycle management

### 4. **View Binding**
- Type-safe XML access
- Runtime null pointer exceptions yok
- Performans artışı

### 5. **Android Manifest**
- App'in meta verisi
- Permissions
- Components (Activities, Services, vb.)

---

## 🎯 Build Process Akışı

```
Kotlin Kodu (.kt)
        ↓
Kotlin Compiler
        ↓
Java Bytecode (.class)
        ↓
D8 Compiler (Dexing)
        ↓
DEX Format (Dalvik Executable)
        ↓
APK Packager
        ↓
Signed APK (.apk)
        ↓
Android Device/Emulator
```

---

## 📦 Bağımlı Kütüphaneler (Dependencies)

| Kütüphane | Sürüm | Amaç |
|-----------|-------|------|
| `androidx.core-ktx` | 1.12.0 | Kotlin extensions |
| `androidx.appcompat` | 1.6.1 | Eski versiyon desteği |
| `material` | 1.10.0 | Material Design |
| `constraintlayout` | 2.1.4 | Layout sistemi |
| `junit` | 4.13.2 | Unit testing |
| `espresso` | 3.5.1 | UI testing |

---

## 🚀 Derleme Hedefleri (Targets)

- **Min SDK**: 24 (Android 7.0) - Uyumluluk
- **Target SDK**: 34 (Android 14) - Son özellikler
- **Compile SDK**: 34 - Derleme versiyonu

---

## 🔒 Güvenlik

### ProGuard Rules (`proguard-rules.pro`)
- Kod karmaşıklaştırma
- Minification (dosya boyutu küçültme)
- Yansıma (reflection) koruması

### Manifest Permissions
```xml
<uses-permission android:name="android.permission.INTERNET" />
```

---

## 💡 İpuçları

1. **Gradle Wrapper Yönetimi:**
   ```bash
   .\gradlew.bat build    # Derleme
   .\gradlew.bat clean    # Cache temizle
   .\gradlew.bat assemble # APK oluştur
   ```

2. **Gradle Properties:**
   - `org.gradle.jvmargs`: JVM belleği
   - `android.useAndroidX`: AndroidX kullanımı

3. **Kotlin Özellikleri:**
   - `lazy initialization` (lateinit)
   - `null safety`
   - `extension functions`

---

## 📖 Referanslar

- [Android Architecture Components](https://developer.android.com/guide/components/activities)
- [Kotlin for Android](https://kotlinlang.org/docs/android-overview.html)
- [Gradle Documentation](https://gradle.org/docs/)
- [Material Design Guidelines](https://material.io/design)

---

**Son Güncellenme:** Mart 2026  
**Kotlin Sürümü:** 1.9.0  
**Android API:** 34
