package com.example.mobileapp

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.ActivityTestRule
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.containsString
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * MainActivity Instrumentation Testleri
 * Bu testler gerçek cihazda veya emülatörde çalışır
 */
@RunWith(AndroidJUnit4::class)
class MainActivityInstrumentedTest {

    @get:Rule
    val activityRule = ActivityTestRule(MainActivity::class.java)

    @Test
    fun buttonIsDisplayed() {
        // Butonun ekranda görüntülendiğini kontrol et
        onView(allOf(
            withId(com.example.mobileapp.R.id.mainButton),
            isDisplayed()
        )).check(matches(isDisplayed()))
    }

    @Test
    fun welcomeTextIsDisplayed() {
        // Karşılama metninin ekranda görüntülendiğini kontrol et
        onView(allOf(
            withId(com.example.mobileapp.R.id.welcomeText),
            isDisplayed()
        )).check(matches(isDisplayed()))
    }

    @Test
    fun initialButtonTextIsCorrect() {
        // Butonun başlangıç metnini kontrol et
        onView(withId(com.example.mobileapp.R.id.mainButton))
            .check(matches(withText(containsString("Beni Tıkla!"))))
    }

    @Test
    fun initialWelcomeTextIsCorrect() {
        // Karşılama metninin başlangıç değerini kontrol et
        onView(withId(com.example.mobileapp.R.id.welcomeText))
            .check(matches(withText(containsString("Android Kotlin Uygulaması"))))
    }

    @Test
    fun buttonClickChangesText() {
        // Butona tıkla
        onView(withId(com.example.mobileapp.R.id.mainButton))
            .perform(click())

        // Butonun metni değiştiğini kontrol et
        onView(withId(com.example.mobileapp.R.id.mainButton))
            .check(matches(withText(containsString("Tıklandı!"))))
    }

    @Test
    fun buttonClickChangesWelcomeText() {
        // Butona tıkla
        onView(withId(com.example.mobileapp.R.id.mainButton))
            .perform(click())

        // Karşılama metninin değiştiğini kontrol et
        onView(withId(com.example.mobileapp.R.id.welcomeText))
            .check(matches(withText(containsString("Merhaba Kotlin"))))
    }

    @Test
    fun multipleButtonClicksWork() {
        val button = onView(withId(com.example.mobileapp.R.id.mainButton))

        // İlk tık
        button.perform(click())
        button.check(matches(withText(containsString("Tıklandı!"))))

        // İkinci tık - eğer reset işlemi varsa
        button.perform(click())
    }

    @Test
    fun welcomeTextStaysVisible() {
        // Karşılama metni her zaman görülebilir olmalı
        onView(withId(com.example.mobileapp.R.id.welcomeText))
            .check(matches(isDisplayed()))

        // Butona tıkla
        onView(withId(com.example.mobileapp.R.id.mainButton))
            .perform(click())

        // Hâlâ görülebilir olmalı
        onView(withId(com.example.mobileapp.R.id.welcomeText))
            .check(matches(isDisplayed()))
    }

    @Test
    fun buttonRemainsClickable() {
        val button = onView(withId(com.example.mobileapp.R.id.mainButton))

        // Başlangıçta tıklanabilir olmalı
        button.check(matches(isEnabled()))
        button.perform(click())

        // Hâlâ tıklanabilir olmalı
        button.check(matches(isEnabled()))
    }
}
