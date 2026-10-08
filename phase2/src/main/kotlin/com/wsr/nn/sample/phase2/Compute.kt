package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Vector

interface Compute {
    val inputSize: Int
    val outputSize: Int

    fun expect(input: Vector): Vector
    fun train(input: Vector, calcDelta: (Vector) -> Vector): Vector
}
