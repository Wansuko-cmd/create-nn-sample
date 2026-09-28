@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import kotlin.test.Test
import kotlin.test.assertEquals

class SigmoidWithLossTest {
    @Test
    fun `expect=inputにシグモイド関数を適用する`() {
        val sigmoidWithLoss = SigmoidWithLoss()
        val actual = sigmoidWithLoss.expect(IOType.D1(floatArrayOf(0f, 0f)))
        assertEquals(listOf(0.5f, 0.5f), actual.value.toList())
    }

    @Test
    fun `train=シグモイド適用後の出力とlabelの差をdeltaとして返す`() {
        val sigmoidWithLoss = SigmoidWithLoss()
        val actual = sigmoidWithLoss.train(
            input = IOType.D1(floatArrayOf(0f, 0f)),
            label = IOType.D1(floatArrayOf(0.2f, 0.8f)),
        )
        assertEquals(listOf(0.3f, -0.3f), actual.value.toList())
    }
}
