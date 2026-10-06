package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.plus
import com.wsr.nn.sample.phase1.times

class Bias(
    override val inputSize: Int,
    private var weight: IOType.D1 = IOType.D1.random(size = inputSize, from = -1f, until = 1f),
    private val lr: Float,
) : Compute {
    override val outputSize = inputSize

    override fun expect(input: IOType.D1): IOType.D1 = input + weight

    override fun train(
        input: IOType.D1,
        calcDelta: (IOType.D1) -> IOType.D1,
    ): IOType.D1 {
        val output = input + weight
        val delta = calcDelta(output)
        weight -= lr * delta
        return delta
    }
}
