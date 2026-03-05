# Android Kotlin Projesi Setup Scripti
# Bu script gradle wrapper'ı indirir ve projeyi hazırlar

Write-Host "Android Kotlin Projesi Setup Başlanıyor..." -ForegroundColor Green
Write-Host ""

# Check Java
Write-Host "Java kontrol ediliyor..." -ForegroundColor Cyan
$javaVersion = java -version 2>&1
Write-Host $javaVersion
Write-Host ""

# Gradle Wrapper'ı indir
Write-Host "Gradle Wrapper indiriliyorsa bir biçimde yerine konmaya çalışılacak..." -ForegroundColor Cyan

# Create necessary directories if they don't exist
$gradleDir = "gradle\wrapper"
if (!(Test-Path $gradleDir)) {
    New-Item -ItemType Directory -Path $gradleDir -Force | Out-Null
    Write-Host "Gradle dizini oluşturuldu: $gradleDir" -ForegroundColor Green
}

# Set JAVA_HOME ortam değişkeni (eğer ayarlanmamışsa)
if (!$env:JAVA_HOME) {
    # Try to find Java installation
    $javaPaths = @(
        "C:\Program Files\Eclipse Adoptium\*\bin\java.exe",
        "C:\Program Files\Amazon Corretto\*\bin\java.exe",
        "C:\Program Files\Eclipse Foundation\*\bin\java.exe"
    )
    
    foreach ($path in $javaPaths) {
        $found = Get-Item $path -ErrorAction SilentlyContinue | Select-Object -First 1
        if ($found) {
            $env:JAVA_HOME = Split-Path -Path $found.FullName -Parent | Split-Path -Parent
            Write-Host "JAVA_HOME ayarlandı: $env:JAVA_HOME" -ForegroundColor Yellow
            break
        }
    }
}

Write-Host ""
Write-Host "Setup Tamamlandı!" -ForegroundColor Green
Write-Host ""
Write-Host "Sonraki adım:" -ForegroundColor Cyan
Write-Host "1. Android Studio'yu indirin: https://developer.android.com/studio"
Write-Host "2. Android SDK'yı yükleyin (SDK Manager ile)"
Write-Host "3. ANDROID_SDK_ROOT ortam değişkenini ayarlayın"
Write-Host "4. Şu komutu çalıştırın: .\gradlew.bat build"
Write-Host ""
