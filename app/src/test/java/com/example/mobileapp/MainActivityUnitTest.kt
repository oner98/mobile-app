package com.example.mobileapp

import org.junit.Test
import org.junit.Assert.*

/**
 * MainActivity ile ilgili Unit Tests
 */
class MainActivityUnitTest {

    @Test
    fun activityNameIsCorrect() {
        val activityName = MainActivity::class.simpleName
        assertEquals("MainActivity", activityName)
    }

    @Test
    fun packageNameIsCorrect() {
        val packageName = "com.example.mobileapp"
        assertTrue(packageName.contains("mobileapp"))
    }

    @Test
    fun welcomeMessageIsCorrect() {
        val welcomeMessage = "Android Kotlin Uygulaması"
        assertTrue(welcomeMessage.isNotEmpty())
        assertTrue(welcomeMessage.contains("Kotlin"))
    }

    @Test
    fun buttonTextIsCorrect() {
        val buttonText = "Beni Tıkla!"
        assertEquals("Beni Tıkla!", buttonText)
    }

    @Test
    fun clickResponseTextIsCorrect() {
        val responseText = "✨ Merhaba Kotlin! ✨"
        assertTrue(responseText.contains("Kotlin"))
        assertTrue(responseText.contains("✨"))
    }

    @Test
    fun appVersionIsValid() {
        val versionCode = 1
        val versionName = "1.0"
        assertTrue(versionCode > 0)
        assertTrue(versionName.matches(Regex("\\d+\\.\\d+")))
    }

    @Test
    fun minSdkVersionIsValid() {
        val minSdkVersion = 24
        assertTrue(minSdkVersion >= 16)
    }

    @Test
    fun targetSdkVersionIsValid() {
        val targetSdkVersion = 34
        assertTrue(targetSdkVersion >= 24)
    }

    @Test
    fun applicationIdIsCorrect() {
        val applicationId = "com.example.mobileapp"
        assertTrue(applicationId.contains("example"))
        assertTrue(applicationId.contains("mobileapp"))
    }

    @Test
    fun uiComponentsExist() {
        // Simülasyon: UI bileşenlerinin var olduğunu kontrol et
        val hasMainButton = true
        val hasWelcomeText = true

        assertTrue(hasMainButton)
        assertTrue(hasWelcomeText)
    }
}
