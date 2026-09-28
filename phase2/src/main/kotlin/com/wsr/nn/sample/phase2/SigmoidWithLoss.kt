package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.sigmoid

class SigmoidWithLoss {
    fun expect(input: IOType.D1): IOType.D1 = input.sigmoid()

    fun train(
        input: IOType.D1,
        label: IOType.D1,
    ): IOType.D1 {
        val output = input.sigmoid()
        return output - label
    }
}
