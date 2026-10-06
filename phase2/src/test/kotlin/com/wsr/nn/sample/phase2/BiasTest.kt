@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import kotlin.test.Test
import kotlin.test.assertEquals

class BiasTest {
    @Test
    fun `expect=inputにweightを足した値を返す`() {
        val bias = Bias(inputSize = 3, weight = IOType.D1(floatArrayOf(1f, 2f, 3f)), lr = 0.1f)
        val actual = bias.expect(IOType.D1(floatArrayOf(10f, 20f, 30f)))
        assertEquals(listOf(11f, 22f, 33f), actual.value.toList())
    }

    @Test
    fun `train=deltaを返し、weightをlr倍のdeltaだけ更新する`() {
        val bias = Bias(inputSize = 2, weight = IOType.D1(floatArrayOf(1f, 1f)), lr = 0.1f)
        val delta = bias.train(IOType.D1(floatArrayOf(1f, 1f))) { output -> output }
        assertEquals(listOf(2f, 2f), delta.value.toList())

        val actual = bias.expect(IOType.D1(floatArrayOf(0f, 0f)))
        assertEquals(listOf(0.8f, 0.8f), actual.value.toList())
    }
}
