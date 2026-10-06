package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.plus
import com.wsr.nn.sample.phase1.sigmoid
import com.wsr.nn.sample.phase1.times

class Sigmoid(override val inputSize: Int) : Compute {
    override val outputSize = inputSize

    override fun expect(input: IOType.D1): IOType.D1 = input.sigmoid()

    override fun train(
        input: IOType.D1,
        calcDelta: (IOType.D1) -> IOType.D1,
    ): IOType.D1 {
        val output = input.sigmoid()
        val delta = calcDelta(output)
        return delta * output * (1f - output)
    }
}
