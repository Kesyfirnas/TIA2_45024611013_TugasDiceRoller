package com.example.diceroller

import org.junit.Assert.assertTrue
import org.junit.Test

class DiceLogicTest {

    @Test
    fun rollDice_isWithinRange() {
        // Mengocok dadu secara manual untuk tes logika
        val result = (1..6).random()

        // Memastikan hasilnya antara 1 sampai 6
        assertTrue("Angka dadu harus antara 1 dan 6", result in 1..6)
    }
}