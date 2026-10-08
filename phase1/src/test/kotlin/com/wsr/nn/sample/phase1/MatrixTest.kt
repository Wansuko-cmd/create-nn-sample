@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class MatrixTest {
    @Test
    fun `Matrixのget=指定した行・列の値を返す`() {
        val matrix = Matrix(rows = 2, cols = 3, value = floatArrayOf(1f, 2f, 3f, 4f, 5f, 6f))
        assertEquals(5f, matrix[1, 1])
    }

    @Test
    fun `Matrixのset=指定した行・列の値を更新する`() {
        val matrix = Matrix(rows = 2, cols = 3, value = floatArrayOf(1f, 2f, 3f, 4f, 5f, 6f))
        matrix[1, 1] = 10f
        assertEquals(10f, matrix[1, 1])
    }

    @Test
    fun `Matrixのinit=rows×colsがvalueのサイズと一致しない場合は例外を投げる`() {
        assertFailsWith<IllegalArgumentException> {
            Matrix(rows = 2, cols = 3, value = floatArrayOf(1f, 2f))
        }
    }

    @Test
    fun `MatrixのtoVector=同じ値を持つVectorに変換する`() {
        val matrix = Matrix(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f))
        val vector = matrix.toVector()
        assertEquals(4, vector.size)
        assertEquals(3f, vector[2])
    }
}
