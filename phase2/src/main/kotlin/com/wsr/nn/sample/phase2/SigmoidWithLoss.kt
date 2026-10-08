package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Vector
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.sigmoid

class SigmoidWithLoss {
    fun expect(input: Vector): Vector = input.sigmoid()

    fun train(
        input: Vector,
        label: Vector,
    ): Vector {
        val output = input.sigmoid()
        return output - label
    }
}
