package com.example.mobileapp

import org.junit.Test
import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun subtraction_isCorrect() {
        assertEquals(2, 4 - 2)
    }

    @Test
    fun multiplication_isCorrect() {
        assertEquals(9, 3 * 3)
    }

    @Test
    fun stringComparison_isCorrect() {
        val expected = "Merhaba"
        val actual = "Merhaba"
        assertEquals(expected, actual)
    }

    @Test
    fun listOperations_isCorrect() {
        val list = listOf(1, 2, 3, 4, 5)
        assertEquals(5, list.size)
        assertTrue(list.contains(3))
        assertFalse(list.contains(10))
    }

    @Test
    fun mapOperations_isCorrect() {
        val map = mapOf(
            "ad" to "Filibeli",
            "sehir" to "Türkiye"
        )
        assertEquals("Filibeli", map["ad"])
        assertEquals("Türkiye", map["sehir"])
    }

    @Test
    fun nullCheck_isCorrect() {
        var value: String? = null
        assertNull(value)

        value = "Test"
        assertNotNull(value)
        assertEquals("Test", value)
    }

    @Test
    fun stringCombination_isCorrect() {
        val firstName = "Kotlin"
        val lastName = "Developer"
        val fullName = "$firstName $lastName"
        assertEquals("Kotlin Developer", fullName)
    }

    @Test
    fun rangeOperations_isCorrect() {
        val range = 1..10
        assertTrue(range.contains(5))
        assertFalse(range.contains(11))
        assertEquals(10, range.last)
    }

    @Test
    fun filterOperations_isCorrect() {
        val numbers = listOf(1, 2, 3, 4, 5, 6)
        val evenNumbers = numbers.filter { it % 2 == 0 }
        assertEquals(listOf(2, 4, 6), evenNumbers)
    }
}
