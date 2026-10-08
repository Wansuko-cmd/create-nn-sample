@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.test.Test
import kotlin.test.assertEquals

class ArithmeticTest {
    @Test
    fun `Floatとの引き算=Floatの各要素からVectorを引く`() {
        val vector = Vector(floatArrayOf(1f, 2f, 3f))
        val actual = 10f - vector
        assertEquals(listOf(9f, 8f, 7f), actual.value.toList())
    }

    @Test
    fun `Floatとの掛け算=Vectorの各要素にスカラーを掛ける`() {
        val vector = Vector(floatArrayOf(1f, 2f, 3f))
        val actual = 2f * vector
        assertEquals(listOf(2f, 4f, 6f), actual.value.toList())
    }

    @Test
    fun `Floatとの掛け算=Matrixの各要素にスカラーを掛ける`() {
        val matrix = Matrix(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f))
        val actual = 2f * matrix
        assertEquals(listOf(2f, 4f, 6f, 8f), actual.value.toList())
    }

    @Test
    fun `Vectorのplus=同じindex同士を足し合わせる`() {
        val vectorA = Vector(floatArrayOf(1f, 2f, 3f))
        val vectorB = Vector(floatArrayOf(10f, 20f, 30f))
        val actual = vectorA + vectorB
        assertEquals(listOf(11f, 22f, 33f), actual.value.toList())
    }

    @Test
    fun `Vectorのminus=同じindex同士を引き合う`() {
        val vectorA = Vector(floatArrayOf(10f, 20f, 30f))
        val vectorB = Vector(floatArrayOf(1f, 2f, 3f))
        val actual = vectorA - vectorB
        assertEquals(listOf(9f, 18f, 27f), actual.value.toList())
    }

    @Test
    fun `Vectorのtimes=同じindex同士を掛け合わせる`() {
        val vectorA = Vector(floatArrayOf(1f, 2f, 3f))
        val vectorB = Vector(floatArrayOf(10f, 20f, 30f))
        val actual = vectorA * vectorB
        assertEquals(listOf(10f, 40f, 90f), actual.value.toList())
    }

    @Test
    fun `Matrixのminus=同じindex同士を引き合う`() {
        val matrixA = Matrix(rows = 2, cols = 2, value = floatArrayOf(10f, 20f, 30f, 40f))
        val matrixB = Matrix(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f))
        val actual = matrixA - matrixB
        assertEquals(listOf(9f, 18f, 27f, 36f), actual.value.toList())
    }
}
