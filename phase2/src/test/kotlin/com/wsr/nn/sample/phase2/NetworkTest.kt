@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Vector
import kotlin.math.exp
import kotlin.test.Test
import kotlin.test.assertEquals

class NetworkTest {
    @Test
    fun `expect=各層のexpectを順に適用しoutputのexpectで締める`() {
        val bias = Bias(inputSize = 2, weight = Vector(floatArrayOf(1f, 2f)), lr = 0.1f)
        val network = Network(computes = listOf(bias), output = SigmoidWithLoss())

        val actual = network.expect(Vector(floatArrayOf(0f, 0f)))

        assertEquals(1f / (1f + exp(-1f)), actual[0])
        assertEquals(1f / (1f + exp(-2f)), actual[1])
    }

    @Test
    fun `train=各層をbackpropで連鎖させ、重みを更新する`() {
        val bias = Bias(inputSize = 2, weight = Vector(floatArrayOf(0f, 0f)), lr = 0.1f)
        val network = Network(computes = listOf(bias), output = SigmoidWithLoss())

        network.train(Vector(floatArrayOf(0f, 0f)), Vector(floatArrayOf(1f, 1f)))
        val actual = network.expect(Vector(floatArrayOf(0f, 0f)))

        val expected = 1f / (1f + exp(-0.05f))
        assertEquals(expected, actual[0])
        assertEquals(expected, actual[1])
    }
}
