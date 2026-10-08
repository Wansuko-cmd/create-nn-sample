@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Vector
import com.wsr.nn.sample.phase1.Matrix
import kotlin.test.Test
import kotlin.test.assertEquals

class AffineTest {
    @Test
    fun `expect=inputとweightの行列積を返す`() {
        val affine = Affine(
            inputSize = 2,
            outputSize = 2,
            weight = Matrix(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f)),
            lr = 0.1f,
        )
        val actual = affine.expect(Vector(floatArrayOf(1f, 1f)))
        assertEquals(listOf(4f, 6f), actual.value.toList())
    }

    @Test
    fun `train=dxを返し、weightをlr倍のdwだけ更新する`() {
        val affine = Affine(
            inputSize = 2,
            outputSize = 2,
            weight = Matrix(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f)),
            lr = 0.1f,
        )
        val dx = affine.train(Vector(floatArrayOf(1f, 1f))) { output -> output }
        assertEquals(listOf(16f, 36f), dx.value.toList())

        val actual = affine.expect(Vector(floatArrayOf(1f, 0f)))
        assertEquals(listOf(0.6f, 1.4f), actual.value.toList())
    }
}
