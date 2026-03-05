# Android Kotlin Mobil Uygulaması - Hızlı Başlangıç Rehberi

## 📋 Özet

Bu klasör, Android Studio ile oluşturulmuş hazır bir Kotlin mobil uygulama projesidir.

**Uygulama Özellikleri:**
- ✅ Basit ve temiz arayüz
- ✅ Tıklanabilir buton
- ✅ Material Design
- ✅ Kotlin ile yazılmış
- ✅ Modern Android teknolojileri

---

## 🚀 İlk Adımlar (5 Dakika)

### Adım 1: Gerekli Yazılımları Yükleyin

#### A) Android Studio (Zorunlu)
1. [Android Studio'yu indirin](https://developer.android.com/studio)
2. Kurulum sihirbazını takip edin
3. Kurulum tamamlanırsa, SDK Manager otomatik açılacak

#### B) Android SDK Komponentleri
1. Android Studio açılırsa, SDK Manager başlar
2. Aşağıdakileri yükleyin:
   ```
   ✓ Android SDK Platform 34
   ✓ Android SDK Build-Tools 34.0.0
   ✓ Android Emulator (tercih edilir)
   ✓ Google Play Services (isteğe bağlı)
   ```
3. İndirme tamamlanmasını bekleyin

---

### Adım 2: Ortam Değişkenlerini Ayarlayın

**Windows 10/11 için:**

1. **Başlat** → "Ortam değişkenlerini düzenle" yazın
2. **Sistem özellikleri** → **Ortam Değişkenleri** butonuna tıklayın
3. **Yeni** butonuna tıklayın

4. Aşağıdaki değişkeni ekleyin:
   ```
   Değişken adı:  ANDROID_SDK_ROOT
   Değişken değeri: C:\Users\[KULLANICI_ADI]\AppData\Local\Android\Sdk
   ```
   
   Örneğin (sizin için):
   ```
   Değişken değeri: C:\Users\Filibeli\AppData\Local\Android\Sdk
   ```

5. **Tamam** → **Tamam** → **Tamam** tuşlarına sırasıyla basın

6. **Bilgisayarı yeniden başlatın** (Önemli!)

---

## 📱 Uygulamayı Çalıştırın

### Seçenek 1: Android Studio ile (En Kolay - ⭐ ÖNERİLİ)

1. Android Studio'yu açın
2. **File → Open**
3. Bu klasörü seçin: `c:\Users\Filibeli\OneDrive\Desktop\mobile app`
4. Android Studio'nun Gradle eşleştirmesini tamamlamasını bekleyin
5. Üst menüde **Run** tuşuna (Yeşil Play ▶) basın
6. Emülatörü seçin veya cihazı bağlayın

### Seçenek 2: Terminal ile (İleri Seviye)

```bash
# Bu klasöre gidin
cd c:\Users\Filibeli\OneDrive\Desktop\mobile app

# Projeyi derleyin
.\gradlew.bat build

# Emülatör/cihaza yükleyin ve çalıştırın
.\gradlew.bat installDebug
```

---

## 🎮 Emülatör Kurma

Fiziksel cihazınız yoksa Android Emülatörünü kullanın:

1. Android Studio'yu açın
2. **Tools → Device Manager**
3. **Create Device** butonuna tıklayın
4. İstediğiniz cihaz modelini seçin (Pixel 6 gibi)
5. İstediğiniz Android versiyonunu seçin (API 34 gibi)
6. **Finish** tuşuna basın

Emülatörü başlatmak için:
- **Device Manager**'dan ▶ Play tuşuna basın
- Veya Android Studio ana menüsünde emülatörü seçip Run tuşuna basın

---

## 🔍 Sorun Giderme

### ❌ "ANDROID_SDK_ROOT is not set" hatası

**Çözüm:**
1. Ortam değişkenlerini tekrar kontrol edin (yukarıda yazılanlar)
2. Bilgisayarı yeniden başlatın
3. Terminal penceresini kapatıp yeniden açın

### ❌ "Gradle build failed" hatası

**Çözüm:**
```bash
# Gradle cache'i temizleyin
.\gradlew.bat clean

# Tekrar deneyin
.\gradlew.bat build
```

### ❌ Emülatör başlamıyor

**Çözüm:**
1. Bilgisayarın yeterli RAM'i olduğundan emin olun (minimum 2GB)
2. Hyper-V veya Virtual Machine özelliğinin etkin olduğundan emin olun
3. Device Manager'dan emülatörü silen ve yeniden oluşturunuz

### ❌ "Java not found" hatası

**Çözüm:**
1. Java yüklü olduğunu kontrol edin:
   ```bash
   java -version
   ```
2. Yüklü değilse, [JDK 11+ indirin](https://adoptium.net/)
3. Bilgisayarı yeniden başlatın

---

## 📝 Proje Dosyaları

```
mobile app/
├── app/                         # Ana uygulama kodu
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/mobileapp/
│   │       │   └── MainActivity.kt         # Kotlin ana ekranı
│   │       ├── res/
│   │       │   ├── layout/activity_main.xml
│   │       │   ├── values/strings.xml    # Metinler
│   │       │   ├── values/colors.xml     # Renkler
│   │       │   └── values/styles.xml     # Sabit Tasarımlar
│   │       └── AndroidManifest.xml       # Uygulama Konfigurasyonu
│   └── build.gradle.kts                  # Uygulamaya Bağımlılıklar
├── build.gradle.kts                      # Proje yapılandırması
├── settings.gradle.kts                   # Modül ayarları
├── gradle/wrapper/                       # Gradle indirici
├── README.md                             # Detaylı rehber (İngilizcе)
├── QUICKSTART.md                         # Bu dosya
├── setup.bat                             # Setup script'i
└── gradle.properties                     # Gradle özellikleri
```

---

## 💻 Kod Örneği (MainActivity.kt)

```kotlin
package com.example.mobileapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // XML layout'u Kotlin kodu ile bağla
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Başlık ayarla
        supportActionBar?.title = "Hoş Geldiniz"
        
        // Butona tıkla olayı ekle
        binding.mainButton.setOnClickListener {
            binding.welcomeText.text = "✨ Merhaba Kotlin! ✨"
            binding.mainButton.text = "Tıklandı!"
        }
    }
}
```

---

## 🎓 Sonraki Adımlar (İleri Seviye)

Uyglamayı geliştirmek istiyorsanız:

1. **Daha Fazla Aktivite Ekleyin**
   - Yeni ekranlar oluşturun
   - Navigation grafikleri kullanın

2. **Veritabanı Ekleyin**
   - Room Database kullanın
   - Veri kalıcılığı sağlayın

3. **Internet Bağlantısı**
   - Retrofit kütüphanesini kullanın
   - API çağrıları yapın

4. **SharedPreferences**
   - Basit ayarları kaydedin
   - Kullanıcı tercihlerini saklayın

5. **Bildirimler**
   - Push notifications
   - Local notifications

---

## 📚 Yararlı Kaynaklar

- [Android Developer Docs](https://developer.android.com/docs)
- [Kotlin Official Website](https://kotlinlang.org)
- [Android Architecture Components](https://developer.android.com/arch)

---

## 🆘 Yardım İhtiyacınız Var mı?

1. **Android Official Docs:** https://developer.android.com
2. **Stack Overflow:** https://stackoverflow.com/questions/tagged/android
3. **Kotlin Forums:** https://kotlinlang.slack.com

---

**Başarılar! 🎉**

İyi haber: Artık Android geliştirmeye başlamaya hazırsınız! Bilgisayarınızı yeniden başlattığınız ve Android Studio'yu açtığınız an, uygulamanız çalışmaya hazır olacak.
