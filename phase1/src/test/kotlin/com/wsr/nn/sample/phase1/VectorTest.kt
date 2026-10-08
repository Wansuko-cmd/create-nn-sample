@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.test.Test
import kotlin.test.assertEquals

class VectorTest {
    @Test
    fun `Vectorのget=指定したindexの値を返す`() {
        val vector = Vector(floatArrayOf(1f, 2f, 3f))
        assertEquals(2f, vector[1])
    }

    @Test
    fun `Vectorのset=指定したindexの値を更新する`() {
        val vector = Vector(floatArrayOf(1f, 2f, 3f))
        vector[1] = 10f
        assertEquals(10f, vector[1])
    }

    @Test
    fun `VectorのtoMatrix=指定した行数・列数のMatrixに変換する`() {
        val vector = Vector(floatArrayOf(1f, 2f, 3f, 4f))
        val matrix = vector.toMatrix(rows = 2, cols = 2)
        assertEquals(2, matrix.rows)
        assertEquals(2, matrix.cols)
        assertEquals(3f, matrix[1, 0])
    }
}
