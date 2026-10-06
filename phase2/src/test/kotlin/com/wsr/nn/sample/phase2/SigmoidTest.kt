@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import kotlin.test.Test
import kotlin.test.assertEquals

class SigmoidTest {
    @Test
    fun `expect=inputにシグモイド関数を適用する`() {
        val sigmoid = Sigmoid(inputSize = 2)
        val actual = sigmoid.expect(IOType.D1(floatArrayOf(0f, 0f)))
        assertEquals(listOf(0.5f, 0.5f), actual.value.toList())
    }

    @Test
    fun `train=シグモイドの微分をdeltaに掛けて返す`() {
        val sigmoid = Sigmoid(inputSize = 2)
        val actual = sigmoid.train(IOType.D1(floatArrayOf(0f, 0f))) { IOType.D1(floatArrayOf(1f, 1f)) }
        assertEquals(listOf(0.25f, 0.25f), actual.value.toList())
    }
}
