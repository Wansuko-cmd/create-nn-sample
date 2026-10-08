@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.test.Test
import kotlin.test.assertEquals

class MatMulTest {
    @Test
    fun `matMul=行列積を計算する`() {
        val matrixA = Matrix(rows = 2, cols = 3, value = floatArrayOf(1f, 2f, 3f, 4f, 5f, 6f))
        val matrixB = Matrix(rows = 3, cols = 2, value = floatArrayOf(7f, 8f, 9f, 10f, 11f, 12f))
        val actual = matrixA.matMul(matrixB)
        assertEquals(2, actual.rows)
        assertEquals(2, actual.cols)
        assertEquals(listOf(58f, 64f, 139f, 154f), actual.value.toList())
    }

    @Test
    fun `matMul=外積として列ベクトルと行ベクトルの積を計算する`() {
        val x = Vector(floatArrayOf(1f, 2f)).toMatrix(rows = 2, cols = 1)
        val delta = Vector(floatArrayOf(3f, 4f, 5f)).toMatrix(rows = 1, cols = 3)
        val actual = x.matMul(delta)
        assertEquals(2, actual.rows)
        assertEquals(3, actual.cols)
        assertEquals(listOf(3f, 4f, 5f, 6f, 8f, 10f), actual.value.toList())
    }
}
