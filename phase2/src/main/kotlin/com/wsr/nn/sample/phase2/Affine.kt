package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import com.wsr.nn.sample.phase1.matMul
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.times

class Affine(
    override val inputI: Int,
    override val outputI: Int,
    private var weight: IOType.D2 = IOType.D2.random(i = inputI, j = outputI, from = -1f, until = 1f),
    private val lr: Float,
) : Compute {
    init {
        require(weight.i == inputI && weight.j == outputI)
    }

    override fun expect(input: IOType.D1): IOType.D1 {
        // (1, i)・(i, j) = (1, j)
        return input.toD2(i = 1, j = input.i).matMul(other = weight).toD1()
    }

    override fun train(
        input: IOType.D1,
        calcDelta: (IOType.D1) -> IOType.D1,
    ): IOType.D1 {
        // (1, i)・(i, j) = (1, j)
        val output = input.toD2(i = 1, j = input.i).matMul(other = weight).toD1()
        val delta = calcDelta(output)

        // (i, j)・(j, 1) = (i, 1)
        val dx = weight.matMul(other = delta.toD2(i = delta.i, j = 1)).toD1()

        // (i, 1)・(1, j) = (i, j)
        val dw = input.toD2(i = input.i, j = 1).matMul(other = delta.toD2(i = 1, j = delta.i))
        weight -= lr * dw
        return dx
    }
}
