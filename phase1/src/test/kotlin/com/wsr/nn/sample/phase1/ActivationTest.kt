@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ActivationTest {
    @Test
    fun `exp=各要素に自然指数関数を適用する`() {
        val vector = Vector(floatArrayOf(0f, 1f))
        val actual = vector.exp()
        assertEquals(1f, actual[0])
        assertTrue(abs(actual[1] - 2.71828f) < 1e-4f)
    }

    @Test
    fun `sigmoid=各要素にシグモイド関数を適用する`() {
        val vector = Vector(floatArrayOf(0f))
        val actual = vector.sigmoid()
        assertEquals(0.5f, actual[0])
    }

    @Test
    fun `sigmoid=戻り値は0から1の範囲に収まる`() {
        val vector = Vector(floatArrayOf(-100f, 100f))
        val actual = vector.sigmoid()
        assertTrue(actual[0] in 0f..1f)
        assertTrue(actual[1] in 0f..1f)
    }
}
