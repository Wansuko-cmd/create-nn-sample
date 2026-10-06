@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.test.Test
import kotlin.test.assertEquals

class ArithmeticTest {
    @Test
    fun `Floatとの引き算=Floatの各要素からD1を引く`() {
        val d1 = IOType.D1(floatArrayOf(1f, 2f, 3f))
        val actual = 10f - d1
        assertEquals(listOf(9f, 8f, 7f), actual.value.toList())
    }

    @Test
    fun `Floatとの掛け算=D1の各要素にスカラーを掛ける`() {
        val d1 = IOType.D1(floatArrayOf(1f, 2f, 3f))
        val actual = 2f * d1
        assertEquals(listOf(2f, 4f, 6f), actual.value.toList())
    }

    @Test
    fun `Floatとの掛け算=D2の各要素にスカラーを掛ける`() {
        val d2 = IOType.D2(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f))
        val actual = 2f * d2
        assertEquals(listOf(2f, 4f, 6f, 8f), actual.value.toList())
    }

    @Test
    fun `D1のplus=同じindex同士を足し合わせる`() {
        val d1a = IOType.D1(floatArrayOf(1f, 2f, 3f))
        val d1b = IOType.D1(floatArrayOf(10f, 20f, 30f))
        val actual = d1a + d1b
        assertEquals(listOf(11f, 22f, 33f), actual.value.toList())
    }

    @Test
    fun `D1のminus=同じindex同士を引き合う`() {
        val d1a = IOType.D1(floatArrayOf(10f, 20f, 30f))
        val d1b = IOType.D1(floatArrayOf(1f, 2f, 3f))
        val actual = d1a - d1b
        assertEquals(listOf(9f, 18f, 27f), actual.value.toList())
    }

    @Test
    fun `D1のtimes=同じindex同士を掛け合わせる`() {
        val d1a = IOType.D1(floatArrayOf(1f, 2f, 3f))
        val d1b = IOType.D1(floatArrayOf(10f, 20f, 30f))
        val actual = d1a * d1b
        assertEquals(listOf(10f, 40f, 90f), actual.value.toList())
    }

    @Test
    fun `D2のminus=同じindex同士を引き合う`() {
        val d2a = IOType.D2(rows = 2, cols = 2, value = floatArrayOf(10f, 20f, 30f, 40f))
        val d2b = IOType.D2(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f))
        val actual = d2a - d2b
        assertEquals(listOf(9f, 18f, 27f, 36f), actual.value.toList())
    }
}
