package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Vector
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.plus
import com.wsr.nn.sample.phase1.sigmoid
import com.wsr.nn.sample.phase1.times

class Sigmoid(override val inputSize: Int) : Compute {
    override val outputSize = inputSize

    override fun expect(input: Vector): Vector = input.sigmoid()

    override fun train(
        input: Vector,
        calcDelta: (Vector) -> Vector,
    ): Vector {
        val output = input.sigmoid()
        val delta = calcDelta(output)
        return delta * output * (1f - output)
    }
}
