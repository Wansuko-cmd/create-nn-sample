@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.test.Test
import kotlin.test.assertEquals

class MatMulTest {
    @Test
    fun `matMul=行列積を計算する`() {
        val d2a = IOType.D2(i = 2, j = 3, value = floatArrayOf(1f, 2f, 3f, 4f, 5f, 6f))
        val d2b = IOType.D2(i = 3, j = 2, value = floatArrayOf(7f, 8f, 9f, 10f, 11f, 12f))
        val actual = d2a.matMul(d2b)
        assertEquals(2, actual.i)
        assertEquals(2, actual.j)
        assertEquals(listOf(58f, 64f, 139f, 154f), actual.value.toList())
    }

    @Test
    fun `matMul=外積として列ベクトルと行ベクトルの積を計算する`() {
        val x = IOType.D1(floatArrayOf(1f, 2f)).toD2(i = 2, j = 1)
        val delta = IOType.D1(floatArrayOf(3f, 4f, 5f)).toD2(i = 1, j = 3)
        val actual = x.matMul(delta)
        assertEquals(2, actual.i)
        assertEquals(3, actual.j)
        assertEquals(listOf(3f, 4f, 5f, 6f, 8f, 10f), actual.value.toList())
    }
}
