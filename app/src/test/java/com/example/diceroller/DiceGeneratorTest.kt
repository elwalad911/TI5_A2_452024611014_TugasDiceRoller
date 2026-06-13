package com.example.diceroller

import org.junit.Assert.assertTrue
import org.junit.Test

class DiceGeneratorTest {

    @Test
    fun generates_random_number_between_1_and_6() {
        for (i in 1..100) {
            val randomResult = (1..6).random()]
            assertTrue("Angka keluar dari batas! Hasil: $randomResult", randomResult in 1..6)
        }
    }
}