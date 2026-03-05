# 🧪 Test Dosyaları - Android Kotlin Uygulaması

## 📋 Özet

Bu proje kapsamlı test dosyaları içermektedir:
- ✅ **Unit Tests** (JUnit)
- ✅ **Instrumentation Tests** (Android Test Framework)
- ✅ **UI Tests** (Espresso)

---

## 📁 Test Dosya Yapısı

```
app/
├── src/
│   ├── test/
│   │   └── java/com/example/mobileapp/
│   │       ├── ExampleUnitTest.kt           # Temel birim testleri
│   │       └── MainActivityUnitTest.kt      # MainActivity birim testleri
│   │
│   ├── androidTest/
│   │   └── java/com/example/mobileapp/
│   │       ├── ExampleInstrumentedTest.kt           # Temel enstrümantasyon
│   │       └── MainActivityInstrumentedTest.kt      # MainActivity UI testleri
│   │
│   └── main/
│       └── ... (uygulama kodu)
```

---

## 🧪 Test Türleri

### 1. Unit Tests (Yerel Testler)

**Dosyalar:**
- [app/src/test/java/com/example/mobileapp/ExampleUnitTest.kt](../app/src/test/java/com/example/mobileapp/ExampleUnitTest.kt)
- [app/src/test/java/com/example/mobileapp/MainActivityUnitTest.kt](../app/src/test/java/com/example/mobileapp/MainActivityUnitTest.kt)

**Çalışma Ortamı:** Geliştirme makinesi (hızlı)

**Test Kapsamı:**
- ✅ Basit matematik işlemleri
- ✅ String işlemleri
- ✅ List ve Map operasyonları
- ✅ Null kontrolleri
- ✅ Aralık işlemleri
- ✅ Filtreleme işlemleri
- ✅ MainActivity konfigürasyonu
- ✅ Uygulama ayarları

**Çalıştırma:**
```bash
# Tümünü çalıştır
.\gradlew.bat test

# Belirli test sınıfını çalıştır
.\gradlew.bat test --tests ExampleUnitTest

# Belirli test metodunu çalıştır
.\gradlew.bat test --tests ExampleUnitTest.addition_isCorrect

# Verbose çıktı ile
.\gradlew.bat test --info
```

---

### 2. Instrumentation Tests (Cihaz/Emülatör Testleri)

**Dosyalar:**
- [app/src/androidTest/java/com/example/mobileapp/ExampleInstrumentedTest.kt](../app/src/androidTest/java/com/example/mobileapp/ExampleInstrumentedTest.kt)
- [app/src/androidTest/java/com/example/mobileapp/MainActivityInstrumentedTest.kt](../app/src/androidTest/java/com/example/mobileapp/MainActivityInstrumentedTest.kt)

**Çalışma Ortamı:** Android cihazı veya emülatör

**Test Kapsamı:**
- ✅ Aktivite başlatılması
- ✅ UI bileşenleri görünürlüğü
- ✅ Button tıklama işlevselliği
- ✅ Metin değişimlerinin kontrolü
- ✅ Espresso Matcher'ları
- ✅ Kullanıcı etkileşimleri

**Çalıştırma:**
```bash
# Tümünü çalıştır (emülatör/cihaz gerekli)
.\gradlew.bat connectedAndroidTest

# Belirli test sınıfını çalıştır
.\gradlew.bat connectedAndroidTest --tests MainActivityInstrumentedTest

# Verbose çıktı ile
.\gradlew.bat connectedAndroidTest --info

# Belirli cihazda çalıştır
.\gradlew.bat connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.example.mobileapp.MainActivityInstrumentedTest
```

---

## 🚀 Test Çalıştırma Adımları

### Adım 1: Emülatörü Başlatın
```bash
# Android Studio'dan Device Manager kullanarak veya:
$ANDROID_SDK_ROOT/emulator/emulator -avd [emulator_name]
```

### Adım 2: Cihaza/Emülatöre Uygulamayı Yükleyin
```bash
cd c:\Users\Filibeli\OneDrive\Desktop\mobile app

# Debug APK'yı oluştur ve yükle
.\gradlew.bat installDebug
```

### Adım 3: Unit Tests'i Çalıştırın
```bash
# Hızlı yerel testler
.\gradlew.bat test
```

### Adım 4: Instrumentation Tests'i Çalıştırın
```bash
# Cihazda/emülatörde testler (biraz daha yavaş)
.\gradlew.bat connectedAndroidTest
```

---

## 📊 Test Sonuçları

Testler tamamlandıktan sonra sonuçları görüntülemek için:

```bash
# HTML raporu aç
start app/build/reports/androidTests/connected/index.html

# Unit test raporu
start app/build/reports/tests/testDebugUnitTest/index.html
```

---

## 📝 Test Örnekleri

### Example 1: Basit Unit Test
```kotlin
@Test
fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
}
```

### Example 2: UI Test (Espresso)
```kotlin
@Test
fun buttonClickChangesText() {
    // Butona tıkla
    onView(withId(R.id.mainButton))
        .perform(click())

    // Metni kontrol et
    onView(withId(R.id.welcomeText))
        .check(matches(withText(containsString("Merhaba Kotlin"))))
}
```

### Example 3: Activity Test
```kotlin
@Test
fun activityCanStart() {
    val activity = activityRule.activity
    assert(activity != null)
    assert(!activity.isFinishing)
}
```

---

## 🔧 Bağımlılıklar

Test bağımlılıkları [app/build.gradle.kts](../app/build.gradle.kts) içinde tanımlanmıştır:

```gradle
// Unit Testing
testImplementation("junit:junit:4.13.2")
testImplementation("org.hamcrest:hamcrest:2.2")

// Instrumented Testing
androidTestImplementation("androidx.test.ext:junit:1.1.5")
androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
androidTestImplementation("androidx.test:rules:1.5.0")
androidTestImplementation("org.hamcrest:hamcrest:2.2")
```

---

## ✅ Test Coverage

Proje aşağıdaki test kapsamına sahiptir:

| Kategori | Test Sayısı | Tarif |
|----------|-------------|-------|
| Unit Tests | 20+ | Matematiksel işlemler, String işlemleri |
| Activity Tests | 8+ | MainActivity başlatılması |
| UI Tests | 9+ | Button, Metin, Tıklama olayları |
| **TOPLAM** | **37+** | **Kapsamlı test suitesi** |

---

## 🐛 Sık Karşılaşılan Sorunlar

### ❌ "No connected devices found" hatası

**Çözüm:**
```bash
# Emülatörü kontrol et
adb devices

# Emülatörü başlat
$ANDROID_SDK_ROOT/emulator/emulator -avd [emulator_name]
```

### ❌ "Test sınıfı bulunamadı" hatası

**Çözüm:**
```bash
# Projeyi temizle ve yeniden derle
.\gradlew.bat clean
.\gradlew.bat build
```

### ❌ "Gradle build failed"

**Çözüm:**
```bash
# Gradle cache'i temizle
.\gradlew.bat clean

# Tekrar derle
.\gradlew.bat build

# Test çalıştırma hakkında hata varsa:
.\gradlew.bat test --info
```

### ❌ "Test instrumentation runner not found"

**Çözüm:**
```bash
# APK'yı derle ve yükle
.\gradlew.bat installDebug

# Sonra tekrar test et
.\gradlew.bat connectedAndroidTest
```

---

## 📚 İleri Test Teknikleri

### Mock Nesneler Kullanma
```kotlin
val mockActivity = mock(MainActivity::class.java)
```

### Test Listener'ları
```kotlin
@Rule
val activityRule = ActivityTestRule(MainActivity::class.java)
```

### Custom Matcher'ları
```kotlin
onView(withId(R.id.mainButton)).check(matches(isDisplayed()))
```

---

## 🎯 En İyi Uygulamalar

1. **Testleri Düzenli Çalıştırın**
   - Her kodlama oturumunda testleri çalıştırın
   - CI/CD sistemine entegre edin

2. **Anlamlı Test Adları**
   - `buttonClickChangesText()` ✅
   - `test1()` ❌

3. **Bir Test - Bir İş**
   - Testte sadece bir şeyi test edin
   - Karışık testleri bölün

4. **Setup ve Teardown**
   - `@Before` metodu ile test öncesi işlemler
   - `@After` metodu ile temizlik

5. **Test Bağımsızlığı**
   - Testler birbirinden bağımsız olmalı
   - Sıra değişse de aynı sonuç verilmeli

---

## 🔗 Yararlı Kaynaklar

- [Android Testing Documentation](https://developer.android.com/training/testing)
- [Espresso Testing Guide](https://developer.android.com/training/testing/espresso)
- [JUnit 4 Documentation](https://junit.org/junit4/)
- [Hamcrest Matchers](http://hamcrest.org/JavaHamcrest/)

---

## 💡 İpuçları

| Tip | Komut | Açıklama |
|-----|-------|----------|
| Hızlı test | `.\gradlew.bat test` | Yerel testler (saniyeler) |
| Tam test | `.\gradlew.bat connectedAndroidTest` | Cihazda testler |
| Spesifik test | `.\gradlew.bat test --tests ExampleUnitTest` | Bir test sınıfını çalıştır |
| Rapor | `./app/build/reports/tests/` | Test sonuçları |

---

**Version:** 1.0  
**Son Güncelleme:** Mart 2026  
**Kotlin Versiyonu:** 1.9.0  
**JUnit Versiyonu:** 4.13.2  
**Espresso Versiyonu:** 3.5.1
