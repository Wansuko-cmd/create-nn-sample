package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Vector
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.plus
import com.wsr.nn.sample.phase1.times

class Bias(
    override val inputSize: Int,
    private var weight: Vector = Vector.random(size = inputSize, from = -1f, until = 1f),
    private val lr: Float,
) : Compute {
    override val outputSize = inputSize

    override fun expect(input: Vector): Vector = input + weight

    override fun train(
        input: Vector,
        calcDelta: (Vector) -> Vector,
    ): Vector {
        val output = input + weight
        val delta = calcDelta(output)
        weight -= lr * delta
        return delta
    }
}
