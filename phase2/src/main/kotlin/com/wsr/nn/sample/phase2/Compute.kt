package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType

interface Compute {
    val inputSize: Int
    val outputSize: Int

    fun expect(input: IOType.D1): IOType.D1
    fun train(input: IOType.D1, calcDelta: (IOType.D1) -> IOType.D1): IOType.D1
}
