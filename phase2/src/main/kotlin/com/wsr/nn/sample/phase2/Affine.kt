package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import com.wsr.nn.sample.phase1.matMul
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.times

class Affine(
    override val inputSize: Int,
    override val outputSize: Int,
    private var weight: IOType.D2 = IOType.D2.random(rows = inputSize, cols = outputSize, from = -1f, until = 1f),
    private val lr: Float,
) : Compute {
    init {
        require(weight.rows == inputSize && weight.cols == outputSize)
    }

    override fun expect(input: IOType.D1): IOType.D1 {
        // (1, 入力数)・(入力数, 出力数) = (1, 出力数)
        return input.toD2(rows = 1, cols = input.size).matMul(other = weight).toD1()
    }

    override fun train(
        input: IOType.D1,
        calcDelta: (IOType.D1) -> IOType.D1,
    ): IOType.D1 {
        // (1, 入力数)・(入力数, 出力数) = (1, 出力数)
        val output = input.toD2(rows = 1, cols = input.size).matMul(other = weight).toD1()
        val delta = calcDelta(output)

        // (入力数, 出力数)・(出力数, 1) = (入力数, 1)
        val dx = weight.matMul(other = delta.toD2(rows = delta.size, cols = 1)).toD1()

        // (入力数, 1)・(1, 出力数) = (入力数, 出力数)
        val dw = input.toD2(rows = input.size, cols = 1).matMul(other = delta.toD2(rows = 1, cols = delta.size))
        weight -= lr * dw
        return dx
    }
}
