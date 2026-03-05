package com.example.mobileapp

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.ActivityTestRule
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test, which will execute on an Android device or emulator.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @get:Rule
    val activityRule = ActivityTestRule(MainActivity::class.java)

    @Before
    fun setUp() {
        // Test başlamadında yapılacak işlemler
    }

    @Test
    fun useAppContext() {
        val context = activityRule.activity
        assert(context != null)
    }

    @Test
    fun activityIsNotNull() {
        val activity = activityRule.activity
        assert(activity != null)
        assert(activity is MainActivity)
    }

    @Test
    fun activityCanStart() {
        val activity = activityRule.activity
        assert(activity != null)
        assert(!activity.isFinishing)
    }
}
