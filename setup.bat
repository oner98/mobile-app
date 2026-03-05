@echo off
REM Android Kotlin Projesi Setup Scripti

echo[
echo ========================================
echo Android Kotlin Projesi - SETUP BASLATILIYOR
echo ========================================
echo[

REM Java kontrol et
echo Java kontrol ediliyor...
java -version
echo[

REM JAVA_HOME'ı güncelle (eğer ayarlanmamışsa)
if "%JAVA_HOME%"=="" (
    echo JAVA_HOME ortam degiskeni bulunamadi.
    echo Lutfen Android Studio'yu yukleyin ve yay install tools'i calistirin.
    echo https://developer.android.com/studio
    pause
    exit /b 1
)

echo Java bulundu: %JAVA_HOME%
echo[

REM Gradle dizinleri oluştur
if not exist "gradle\wrapper" (
    mkdir gradle\wrapper
    echo Gradle dizini olusturuldu.
)

echo[
echo ========================================
echo UYARILER VE GEREKLI KURULUMLAR:
echo ========================================
echo[
echo 1. Android Studio'yu indirin:
echo    https://developer.android.com/studio
echo[
echo 2. Android SDK'yi yükleyin:
echo    - Android SDK Platform 34
echo    - Android SDK Build-Tools 34.0.0
echo    - Android Emulator (isteğe bağlı)
echo[
echo 3. ANDROID_SDK_ROOT ortam degiskenini ayarlayin:
echo    - Ornek: C:\Users\%USERNAME%\AppData\Local\Android\Sdk
echo[
echo 4. Bilgisayari yeniden baslatarak degisiklikleri uygulayın
echo[
echo 5. Ardından bu komutu çalıştırın:
echo    .\gradlew.bat build
echo[
echo ========================================
pause
